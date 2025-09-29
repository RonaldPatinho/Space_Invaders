package implementacion;

import elementos.Audio;
import elementos.Dimensiones;
import elementos.Movil;
import elementos.Tiempo;
import entidad.BalaAlien;
import entidad.BalaNave;
import entidad.Escudo;
import entidad.NaveEspacial;
import entidad.PlatilloVolador;
import entidad.TropaAliens;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

/**Clase Entorno que representa el JPanel para el inicio del juego**/
public class Entorno extends JPanel {

    /**Variable de la Nave Espacial que el jugador controla**/
    public NaveEspacial nave = new NaveEspacial();
    /**Instancia de las tropas de aliens que atacan**/
    public TropaAliens tropas = new TropaAliens();
    /**Variable que instancia el disparo de la Nave Espacial**/
    public BalaNave balaNave = new BalaNave();
    /**Variable que para el nombre del jugador**/
    private String nombreJugador;

    /**Matriz de los cuatro escudos que protegen la Nave Espacial**/
    public Escudo formaEscudos[] = new Escudo[4];
    
    /**Variable que instancia los tres posibles disparos de los Aliens**/
    public BalaAlien balaAlien1, balaAlien2, balaAlien3;

    /**Varible que instancia la aparicion del Platillo**/
    public PlatilloVolador platillo;
    
    /**Texto para el puntaje y mensajes mostrados en pantalla**/
    public int puntaje = 0;
    private Font textoPuntos = new Font("Arial", Font.PLAIN, 20);
    private Font textoPantalla = new Font("Arial", Font.PLAIN, 70);
    /**Texto para las vidas restantes**/
    private Font textoVidas = new Font("Arial", Font.PLAIN, 20);

    /**Contructor de la clase Entorno**/
    public Entorno() {
        super();
        this.nombreJugador = Menu.nombreJugador;
        
        /**Ciclo for que instancia los 4 escudos que protegeran la Nave**/
        for (int columna = 0; columna < 4; columna++) {
            this.formaEscudos[columna] = new Escudo(Dimensiones.margenVentana
                    + Dimensiones.posicionXEscudo + columna * (Dimensiones.anchoEscudo + Dimensiones.espaciadoEscudo));
        }
        this.setFocusable(true);
        this.requestFocusInWindow();
        /**Llama la clase Movil para poder controlar la Nave**/
        this.addKeyListener(new Movil());

        /**Hilo que llama la clase Tiempo para poder controlar el tiempo de juego**/
        Thread tiempoControl = new Thread(new Tiempo());
        tiempoControl.start();
    }

    /**Método que dibuja todos los componentes del juego en la pantalla. **/
    public void paintComponent(Graphics g) {
        /**Sobreescribe el metodo paintComponent para dibujar los elementos en la ventana**/
        super.paintComponent(g);
        Graphics g2 = (Graphics2D) g;
        /**Dibuja un rectangulo en color negro que sirve como el fondo**/
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, Dimensiones.anchoVentana, Dimensiones.alturaVentana);
        /**Linea verde que sirve para visualizar el margen de movilidad de la Nave**/
        g2.setColor(Color.GREEN);
        g2.fillRect(30, 530, 535, 5);

        /**Muestra los difentes textos en la pantalla de juego. **/
        g.setFont(textoPuntos);
        g.drawString("PUNTOS : " + puntaje, 430, 25);
        g.setFont(textoVidas);
        g.drawString("VIDAS: " + nave.getVidas(), 30, 25);
        g.drawString("JUGADOR: " + nombreJugador, 210, 25);

        /**Dibuja las distintas Entidades**/
        this.nave.drawNaveEspacial(g2);
        this.tropas.drawAlien(g2);
        this.balaNave.drawBalaNave(g2);
        this.tropas.balaNaveImpactaAlien(this.balaNave);
        for (int columna = 0; columna < 4; columna++) {
            this.formaEscudos[columna].drawEscudo(g2);
        }

        /**Dibuja los textos en pantalla**/
        if (Tiempo.contador < 500) {
            g.setFont(textoPantalla);
            g.setColor(Color.CYAN);
            g.drawString("¡ALIENS!", 150, 100);
        }
        if (this.nave.getVidas() == 0) {
            //Detiene el juego cuando las vidas de la nave llegan a 0
            Audio.playSound("/pistaAudios/Derrota.wav");            
            g.setFont(textoPantalla);
            g.setColor(Color.RED);
            g.drawString("¡GAME OVER!", 65, 120);
            Principal.juego = false;
        }
        if (this.tropas.getNumero_Aliens() == 0) {
            //Detiene el juego cuando todos los aliens han sido eliminados
            Audio.playSound("/pistaAudios/Victoria.wav");
            g.setFont(textoPantalla);
            g.setColor(Color.GREEN);
            g.drawString("¡GANASTE!", 100, 250);
            Principal.juego = false;
        }

        this.balaNave.balaNaveDestruyeEscudo(formaEscudos);

        /**Condicion if, cada 500 unidades de tiempo dispara una bala
        * verifica si esta activa, la dibuja, verifica el impacto con escudo**/
        if (Tiempo.contador % 500 == 0) {
            balaAlien1 = new BalaAlien(this.tropas.escogeAlienDisparador());
        }
        if (this.balaAlien1 != null) {
            this.balaAlien1.drawBalaAlien(g2);
            this.balaAlien1.balaAlienDestruyeEscudo(formaEscudos);
            /**Si toca la nave, la nave es destruida (jugador pierde una vida)**/
            if (this.balaAlien1.tocaNaveEspacial(nave)) {
                this.nave.setVivo(false);
            }
        }
        if (Tiempo.contador % 1000 == 0) {
            balaAlien2 = new BalaAlien(this.tropas.escogeAlienDisparador());
        }
        if (this.balaAlien2 != null) {
            this.balaAlien2.drawBalaAlien(g2);
            this.balaAlien2.balaAlienDestruyeEscudo(formaEscudos);
            // Destruye la nave al ser alcanzada por la bala
            if (this.balaAlien2.tocaNaveEspacial(nave)) {
                this.nave.setVivo(false);
            }
        }
        if (Tiempo.contador % 1000 == 0) {
            balaAlien3 = new BalaAlien(this.tropas.escogeAlienDisparador());
        }
        if (this.balaAlien3 != null) {
            this.balaAlien3.drawBalaAlien(g2);
            this.balaAlien3.balaAlienDestruyeEscudo(formaEscudos);
            // Destruye la nave al ser alcanzada por la bala
            if (this.balaAlien3.tocaNaveEspacial(nave)) {
                this.nave.setVivo(false);
            }
        }

    /**Condicion if que muestra el Platillo Volador si aparece en el tiempo establecido**/
    if (Tiempo.contador % 2500 == 0) {
        platillo = new PlatilloVolador();
    }
    if (this.platillo != null) {
        if (this.platillo.getPosicionX() > 0) {
            if (this.balaNave.destruirPlatilloVolador(this.platillo)) {
                if (this.platillo.getDx() != 0) {
                    /**Incrementa el puntaje del jugador al destruir el Platillo Volador
                     * dicho puntaje es aleatorio. **/
                    this.puntaje += Dimensiones.obtenerPuntosPlatilloVolador();
                }
                this.platillo.setDx(0);
                //Elimina el platillo al ser impactado por la bala
                this.platillo.setVivo(false);
                this.platillo.musicaPlatillo.stop();
                this.platillo.musicaDestruccionPlatillo.play();
            }
            this.platillo.drawPlatilloVolador(g2);
        } else {
            this.platillo = null;
        }
    }
    
    /**Condicion if que reinicia las tropas si han sido eliminadas para reiniciar el juego**/
    /**if (this.tropas.getNumero_Aliens() == 0) {        
        tropas = new TropaAliens(); }**/

    /**Condicion if que verifica si algun alien ha llegado a la posicion mas baja de la pantalla**/
    if (this.tropas.posicionAlienMasBaja() > Dimensiones.posicionInicialY) {
        this.nave.destruccionNaveEspacial();
    }
    }
}

