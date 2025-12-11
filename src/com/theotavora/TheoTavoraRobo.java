package com.theotavora;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.util.Random;

public class TheoTavoraRobo extends AdvancedRobot {
    private final Random aleatorio = new Random();
    
    @Override
    public void run() {
        // Configura cores
        setColors(Color.green, Color.black, Color.gray);
        
        // Gira radar continuamente
        setTurnRadarRight(Double.POSITIVE_INFINITY);
        
        // Loop principal
        while (true) {
            setAhead(200);
            execute();
        }
    }
    
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Calcula força do tiro baseado na distância
        double distancia = e.getDistance();
        double forcaTiro;
        
        if (distancia < 100) {
            forcaTiro = 3.0;
        } else if (distancia < 300) {
            forcaTiro = 2.0;
        } else {
            forcaTiro = 1.0;
        }
        
        // Mira no inimigo
        double anguloAbsoluto = getHeading() + e.getBearing();
        double ajusteArma = Utils.normalRelativeAngleDegrees(anguloAbsoluto - getGunHeading());
        setTurnGunRight(ajusteArma);
        
        // Atira
        fire(forcaTiro);
        
        // Ajusta radar
        double ajusteRadar = Utils.normalRelativeAngleDegrees(anguloAbsoluto - getRadarHeading());
        setTurnRadarRight(ajusteRadar + (ajusteRadar < 0 ? -20 : 20));
        
        // Se muito perto, recua
        if (distancia < 300) {
            setTurnRight(90);
            setBack(100);
        }
        
        execute();
    }
    
    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        // Movimento aleatório quando atingido
        setTurnRight(aleatorio.nextInt(360));
        setBack(aleatorio.nextInt(200) + 20);
        execute();
    }
    
    @Override
    public void onHitWall(HitWallEvent e) {
        // Recua da parede
        setTurnLeft(90);
        setAhead(100);
        setTurnRadarRight(360);
        execute();
    }
}