package elementos;

import implementacion.Principal;

/**Clase Tiempo para el manejo del contador y redibujado del juego**/
public class Tiempo implements Runnable {

        /**Variable para el tiempo de espera para ejecutar el bucle**/
	private final int pararTiempo = 5;
	/**Variable contador de revoluciones**/
        public static int contador = 0;

	/**Metodo run para la ejecucion del contador al iniciarse el juego, a su vez,
         * redibuja las imagenes del entorno. **/
	@Override
	public void run() {	
		while(Principal.juego == true){ 
			contador++;
			Principal.entorno.repaint();
			try {Thread.sleep(pararTiempo);}
			catch (InterruptedException e) {}
		}
	}	
		
}