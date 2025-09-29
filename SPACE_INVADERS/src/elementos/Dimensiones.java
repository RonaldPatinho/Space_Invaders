package elementos;

public abstract class Dimensiones {
        
	public static final int margenVentana = 50;
        public static final int anchoVentana = 600;
	public static final int alturaVentana = 600;
        
        /**PARAMETROS NAVE ESPACIAL. **/	
	/**Dimensiones constantes para el ancho y altura de la Nave Espacial**/
	public static final int anchoNaveEspacial = 39;
	public static final int alturaNaveEspacial = 24;
	
	/**Coordenadas en pantalla en donde empieza la Nave Espacial**/
	public final static int posicionInicialX = (anchoVentana - anchoNaveEspacial)/ 2;
	public final static int posicionInicialY = 490;	
	
	/**Movimiento estatico horizontal para la Nave Espacial**/
	public final static int movimientoNaveEspacial = 1;
        
        //Limites de la Nave para la ventana
	public final static int limiteIzquierdoNave = 60;
	public final static int limiteDerechoNave = 500;
        
        /**Dimensiones constantes para el ancho y altura de la Bala de la Nave Espacial**/
	public static final int anchoBalaNaveEspacial = 3;
	public static final int alturaBalaNaveEspacial = 13;	
	
	/**Movimiento estatico vertical para la bala de la Nave Espacial**/
	public final static int movVerticalBalaNaveEsp = 2;
       
        /**PARAMETROS ALIENS. **/
        /**Dimensiones constantes para el ancho y altura de los Aliens**/
	public static final int anchoAlien = 33;
	public static final int alturaAlien= 25;	
	
	/**Coordenadas en pantalla en donde inician los Aliens**/
	public final static int posInicialYAlien = 120;
	public final static int posInicialXAlien = 29 + margenVentana;
	public final static int filaAlien = 40;
	public final static int columnaAlien = 10;
        
        /**Movimiento estatico horizontal y vertical para los Aliens**/
	public final static int movimientoAlienX = 2;
	public final static int movimientoAlienY = 20;
        //Velocidad Alien
        public final static int velocidadAlien = 1;
        
        /*Numero total de Aliens*/
	public final static int numeroAliens = 50;
        
        /**Dimensiones constantes para el ancho y altura de la Bala de los Aliens**/
	public static final int anchoBalaAlien = 5;
	public static final int alturaBalaAlien = 15;	
	
	/**Movimiento estatico vertical para la bala de los Aliens**/
	public final static int movVerticalBalaAlien = 3;
        
        /**PARAMETROS ESCUDOS. **/
	/**Dimension estatica para cada ladrillo del Escudo**/
	public static final int dimensionLadrillo = 2;
	
	/**Dimensiones constantes para el ancho y altura del Escudo**/
	public static final int anchoEscudo = 72;
	public static final int alturaEscudo = 54;
        
        /**Coordenadas en pantalla para la posicion de los escudos**/
	public final static int posicionYEscudo = 400;
	public final static int posicionXEscudo = 39;
	
        //Espaciado entre cada escudo
        public final static int espaciadoEscudo = 42;
        
        /**PARAMETROS PLATILLO. **/	
	/**Dimensiones constantes para el ancho y altura del Platillo Volador**/
	public static final int anchoPlatilloVolador = 42;
	public static final int alturaPlatilloVolador = 22;

	/**Coordenadas en pantalla en donde inicia el Platillo Volador**/
	public final static int posicionXPlatilloVolador = alturaVentana;
	public final static int posicionYPlatilloVolador = 50;	

	/**Movimiento estatico horizontal para el Platillo Volador*/
	public final static int movHorizontalPlatilloVolador = 1;
        
	/**PARAMETROS DE LA PUNTUACION. **/
        /**Puntaje de cada Alien al eliminarlo**/
	public static final int puntosCalamar = 30;
	public static final int puntosCangrejo = 20;
	public static final int puntosPulpo = 10;
	
        /**Puntaje Aleatorio para el Platillo Volador. **/
        public static int obtenerPuntosPlatilloVolador() {
        return PuntuacionPlatillo.obtenerPuntosPlatilloVolador();
        
        }
        
}
