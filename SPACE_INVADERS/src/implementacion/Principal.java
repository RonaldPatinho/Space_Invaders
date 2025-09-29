package implementacion;

import elementos.Dimensiones;
import elementos.Tiempo;
import javax.swing.JFrame;


/**Clase Main para la ejecucion del codigo**/
public class Principal {

    public static Entorno entorno;
    public static boolean juego = true;

    public static void main(String[] args) {

        /**Muestra el JFrame Menu antes de iniciar el juego**/
        Menu menu = new Menu();
        menu.setVisible(true);

        /**Inicia el juego solo cuando el jugador elige Jugar**/
        menu.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                /**Condicion if que verifica si la opcion Jugar fue seleccionada**/
                if (Menu.iniciarJuego) {
                    /**Instancia la nueva ventana para el juego y su configuracion**/
                    JFrame ventanaJuego = new JFrame("Space Invaders");
                    ventanaJuego.setSize(Dimensiones.anchoVentana, Dimensiones.alturaVentana);
                    ventanaJuego.setResizable(false);
                    ventanaJuego.setLocationRelativeTo(null);
                    ventanaJuego.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    ventanaJuego.setAlwaysOnTop(true);

                    entorno = new Entorno();
                    ventanaJuego.setContentPane(entorno);
                    ventanaJuego.setVisible(true);

                }
            }
        });
    }
}
