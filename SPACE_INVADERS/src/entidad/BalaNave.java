package entidad;

import elementos.Audio;
import elementos.Dimensiones;
import implementacion.Principal;
import java.awt.Graphics;
import javax.swing.ImageIcon;

/**Subclase BalaNave para los difentes funcionamientos de la Bala del jugador**/
public class BalaNave extends Entidad {

    /** Variable que indica si la nave ha disparado**/
    private boolean disparoNave = false;

    /**Constructor que inicializa las propiedades de la clase padre Entidad
     * parametros para posicionX, posicionY, dx, dy, para 
     * su posicion, movimiento en dx y dy y cargador de imagenes
     */
    public BalaNave() {
        super.posicionX = 0;
        super.posicionY = Dimensiones.posicionInicialY - Dimensiones.alturaBalaNaveEspacial;
        super.ancho = Dimensiones.anchoBalaNaveEspacial;
        super.altura = Dimensiones.alturaBalaNaveEspacial;
        super.dx = 0;
        super.dy = Dimensiones.movVerticalBalaNaveEsp;
        /**Inicializacion de variables para carga la imagen de disparo**/
        super.imagen1 = "/imagenes/BalaNaveEspacial.png";
        super.imagen2 = "";
        super.imagen3 = "";
        super.icono = new ImageIcon(getClass().getResource(super.imagen1));
        super.imagen = this.icono.getImage();
    }

    /**Metodo que retorna y establece el disparo de la Nave
     * 
     * retorna disparoNave
     */
    public boolean isDisparoNave() {
        return disparoNave;
    }

    public void setDisparoNave(boolean disparoNave) {
        this.disparoNave = disparoNave;
    }

    /**Metodo que actualiza el desplazamiento de la bala disparada por la Nave**/
    public int desplazamientoBalaNave() {
        if (this.disparoNave == true) {
            if (this.posicionY > 0) {
                this.posicionY = this.posicionY - Dimensiones.movVerticalBalaNaveEsp;
            } else {
                this.disparoNave = false;
            }
        }
        return posicionY;
    }

    /**Metodo que dibuja la bala de la Nave**/
    public void drawBalaNave(Graphics g) {
        if (this.disparoNave == true) {
            g.drawImage(this.imagen, this.posicionX, this.desplazamientoBalaNave(), null);
        }
    }

    /**Metodo que detecta si la bala ha matado el Alien**/
    public boolean muereAlien(Alien alien) {
        //Determina la posicion de impacto con el Alien
        if (this.posicionY < alien.getPosicionY() + alien.getAltura()
                && this.posicionY + this.altura > alien.getPosicionY()
                && this.posicionX + this.ancho > alien.getPosicionX()
                && this.posicionX < alien.getPosicionX() + alien.getAncho()) {
            Audio.playSound("/pistaAudios/MuereAlien.wav");
            return true;
        } else {
            return false;
        }
    }

    /**Metodo que verifica la parte inferior del escudo**/
    private boolean balaNaveALaAlturaEscudo() {
        if (this.posicionY < Dimensiones.posicionYEscudo + Dimensiones.alturaEscudo && this.posicionY + this.altura > Dimensiones.posicionYEscudo) {
            return true;
        } else {
            return false;
        }
    }

    /**Metodo que verifica la la cercania de la bala con el escudo**/
    private int escudoCerca() {
        int numEscudo = -1;
        int columna = -1;
        while (numEscudo == -1 && columna < 4) {
            columna++;
            if (this.posicionX + this.ancho > Dimensiones.margenVentana + Dimensiones.posicionXEscudo + columna
                    * (Dimensiones.anchoEscudo + Dimensiones.espaciadoEscudo)
                    && this.posicionX < Dimensiones.margenVentana + Dimensiones.posicionXEscudo + Dimensiones.anchoEscudo + columna
                    * (Dimensiones.anchoEscudo + Dimensiones.espaciadoEscudo)) {
                numEscudo = columna;
            }
        }
        return numEscudo;
    }

    /**Metodo que calcula la abscisa X donde la bala de la nave toca al escudo**/
    private int abscisaContactaBalaEscudo(Escudo escudo) {
        int posiXBalaNave = -1;
        if (this.posicionX + this.ancho > escudo.getPosicionX() && this.posicionX < escudo.getPosicionX() + Dimensiones.anchoEscudo) {
            posiXBalaNave = this.posicionX;
        }
        return posiXBalaNave;
    }

    /**Metodo que verifica y retorna el valor en X impactado por la bala de la Nave con el escudo**/
    public int[] balaNaveTocaEscudo() {
        int[] regresaToque = {-1, -1};
        if (this.balaNaveALaAlturaEscudo() == true) {	
            regresaToque[0] = this.escudoCerca();
            if (regresaToque[0] != -1) {
                regresaToque[1] = this.abscisaContactaBalaEscudo(Principal.entorno.formaEscudos[regresaToque[0]]);
            }
        }
        return regresaToque;
    }

    /**Metodo que destruye las partes impactadas por la bala de la Nave**/
    public void balaNaveDestruyeEscudo(Escudo formaEscudos[]) {
        int[] tab = this.balaNaveTocaEscudo();
        if (tab[0] != -1) {
            /**Destruye el ladrillo en la posición exacta de impacto**/
            if (formaEscudos[tab[0]].encontrarLadrillo(formaEscudos[tab[0]].encontrarColumEscudo(tab[1])) != -1) {
                formaEscudos[tab[0]].rompeLadrillo(tab[1]);									
                this.posicionY = -1;
            }
        }
    }

    /**Metodo que verifica si la bala destruye el Platillo Volador**/
    public boolean destruirPlatilloVolador(PlatilloVolador platillo) {
        if (this.posicionY < platillo.getPosicionY() + platillo.getAltura() && this.posicionY + this.altura > platillo.getPosicionY()
                && this.posicionX + this.ancho > platillo.getPosicionX() && this.posicionX < platillo.getPosicionX() + platillo.getAncho()) {
            this.disparoNave = false;
            return true;
        } else {
            return false;
        }
    }
}
