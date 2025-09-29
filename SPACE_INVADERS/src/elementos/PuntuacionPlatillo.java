package elementos;

import java.util.Random;

/**Clase para gestionar la puntuacion aleatoria al destruir un Platillo**/
public class PuntuacionPlatillo {
    /**Instancia para generar los numeros aleatorios**/
    private static final Random RANDOM = new Random();
    
    /**Metodo para obtener el valor aleatorio en un rango de 10 a 100**/
    public static int obtenerPuntosPlatilloVolador() {
        return 10 + RANDOM.nextInt(91);
    }
}
