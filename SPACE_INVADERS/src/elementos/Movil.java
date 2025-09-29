package elementos;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import implementacion.Principal;

/**Clase Movil para la interfaz KeyListener, maneja la entrada de teclado del jugador**/
public class Movil implements KeyListener {

    @Override
    public void keyTyped(KeyEvent e) {
    }

    /**Metodo keyPressed para el control de movimiento del la Nave Espacial**/
    @Override
    public void keyPressed(KeyEvent e) {
        if (Principal.entorno.nave.isVivo() == true) {
            if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
                Principal.entorno.nave.setDx(Dimensiones.movimientoNaveEspacial);
            } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
                Principal.entorno.nave.setDx(-Dimensiones.movimientoNaveEspacial);
            } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (Principal.entorno.balaNave.isDisparoNave() == false) {
                    Audio.playSound("/pistaAudios/BalaNave.wav");
                    Principal.entorno.balaNave.setPosicionY(Dimensiones.posicionInicialY - Dimensiones.alturaBalaNaveEspacial);
                    Principal.entorno.balaNave.setPosicionX(Principal.entorno.nave.getPosicionX() + Dimensiones.anchoNaveEspacial / 2 - 1);
                    Principal.entorno.balaNave.setDisparoNave(true);
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        Principal.entorno.nave.setDx(0);
    }
    
    

}
