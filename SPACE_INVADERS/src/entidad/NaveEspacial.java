package entidad;

import elementos.Dimensiones;
import elementos.Tiempo;
import implementacion.Principal;
import java.awt.Graphics;
import javax.swing.ImageIcon;

/**Subclase NaveEspacial para gestionar la entidad que controla el jugador**/
public class NaveEspacial extends Entidad {

    /**Variable que controla el contador de destruccion de la Nave**/
    private int contadorNave = 0;
    /**Contador de vidas de la nave espacial**/
    private int vidas = 3;

    /**Constructor utilizado para heredar las variables de la clase padre Entidad**/
    public NaveEspacial() {
        super.posicionX = Dimensiones.posicionInicialX;
        super.posicionY = Dimensiones.posicionInicialY;
        super.ancho = Dimensiones.anchoNaveEspacial;
        super.altura = Dimensiones.alturaNaveEspacial;
        super.dx = 0;
        super.dy = 0;
        
        /**Inicialización de variables de la clase padre
         * para cargar las imágenes de la Nave y Nave Destruida**/
        super.imagen1 = "/imagenes/NaveEspacial.png";
        super.imagen2 = "/imagenes/DestruccionNaveEspacial1.png";
        super.imagen3 = "/imagenes/DestruccionNaveEspacial2.png";
        super.icono = new ImageIcon(getClass().getResource(super.imagen1));
        super.imagen = this.icono.getImage();
        super.vivo = true;
    }

    /**Metodo que actualiza el desplazamiento de la nave en el eje horizontal X**/
    public int desplazamientoNaveEspacial() {
        if (this.dx < 0) {
            if (this.posicionX > Dimensiones.limiteIzquierdoNave) {
                this.posicionX = this.posicionX + this.dx;
            }
        } else if (dx > 0) {
            if (this.posicionX + this.dx < Dimensiones.limiteDerechoNave) {
                this.posicionX = this.posicionX + this.dx;
            }
        }
        return this.posicionX;
    }

    /**Metodo que dibuja la Nave Espacial**/
    public void drawNaveEspacial(Graphics g) {
        if (this.vivo == false) {
            this.destruccionNaveEspacial();
        }
        g.drawImage(this.imagen, this.desplazamientoNaveEspacial(), this.posicionY, null);
    }

    /**Metodo que maneja la destruccion de la Nave Espacial**/
    public void destruccionNaveEspacial() {
    if (vidas > 0) {
        vidas--;
        if (vidas > 0) {
            this.vivo = true;
            contadorNave = 0;
            super.icono = new ImageIcon(getClass().getResource(super.imagen1));
            super.imagen = this.icono.getImage();
        } else {
            if (contadorNave < 300) {
                if (Tiempo.contador % 2 == 0) {    
                    super.icono = new ImageIcon(getClass().getResource(super.imagen2));
                } else {
                    super.icono = new ImageIcon(getClass().getResource(super.imagen3));
                }
                contadorNave++;
            } else {
                /**El juego acaba después de mostrar la animacion final**/
                Principal.juego = false;
            }
            super.imagen = this.icono.getImage();
        }
    }
}

    /**Metodo para obtener el numero de vidas restantes
     * retorna vidas
     */
    public int getVidas() {
        return vidas;
    }

    /**Metodo para establecer si la Nave esta viva o no
     * parametro vivo
     */
    public void setVivo(boolean vivo) {
        this.vivo = vivo;
        if (!vivo) {
            this.destruccionNaveEspacial();
        }
    }
}



