package entidad;

import elementos.Audio;
import elementos.Dimensiones;
import elementos.Tiempo;
import java.awt.Graphics;
import javax.swing.ImageIcon;

/**Subclase PlatilloVolador**/
public class PlatilloVolador extends Entidad {

    /**Variables para el audio del Platillo Volador**/
    
    /**Varible para platillo en movimiento**/
    public Audio musicaPlatillo = new Audio("/pistaAudios/AparicionPlatillo.wav");
    /**Varible para la destruccion del platillo**/
    public Audio musicaDestruccionPlatillo = new Audio("/pistaAudios/DestruccionPlatillo.wav");

    /**Variable que controla la duracion de animacion de la destruccion del platillo**/
    private int contadorPlatillo = 0;

    /**Constructor utilizado para heredar las variables de la clase padre Entidad**/
    public PlatilloVolador() {
        super.posicionX = Dimensiones.posicionXPlatilloVolador;
        super.posicionY = Dimensiones.posicionYPlatilloVolador;
        super.ancho = Dimensiones.anchoPlatilloVolador;
        super.altura = Dimensiones.alturaPlatilloVolador;
        super.dx = Dimensiones.movHorizontalPlatilloVolador;
        super.dy = 0;
        
        /**Inicializacion de variables de la clase padre
         * para cargar las imagenes del Platillo Volador. **/
        this.imagen1 = "/imagenes/PlatilloVolador.png";
        this.imagen2 = "/imagenes/DestruccionPlatilloVolador.png";
        this.imagen3 = "";
        super.icono = new ImageIcon(getClass().getResource(imagen1));
        super.imagen = this.icono.getImage();
        super.vivo = true;
        
        /**Inicializacion de variables para cargar el sonido**/
        this.musicaPlatillo.play();
        this.musicaDestruccionPlatillo.stop();
        this.contadorPlatillo = 0;
    }

    /**Metodo que actualiza el desplazamiento de la nave en el eje horizontal X**/
    public int desplazamientoPlatillo() {
        if (this.vivo && Tiempo.contador % 2 == 0) {
            if (this.posicionX > 0) {
                this.posicionX = this.posicionX - this.dx;
            } else {
                //Al llegar al borde izq de la pantalla, reaparece en su posición inicial
                this.posicionX = Dimensiones.posicionXPlatilloVolador;
            }
        }
        return this.posicionX;
    }
    
    /**Metodo que dibuja el Platillo Volador**/
    public void drawPlatilloVolador(Graphics g) {
        if (this.vivo == false) {
            this.destruccionPlatillo();
        }
        g.drawImage(this.imagen, this.desplazamientoPlatillo(), this.posicionY, null);
    }
    
    /**Metodo que gestiona la animacion y destrucción del Platillo Volador**/
    public void destruccionPlatillo() {
        if (contadorPlatillo < 300) {
            super.icono = new ImageIcon(getClass().getResource(super.imagen2));
            super.imagen = this.icono.getImage();
            contadorPlatillo++;
        } else {
            this.posicionX = Dimensiones.posicionXPlatilloVolador;
        }

    }
}
