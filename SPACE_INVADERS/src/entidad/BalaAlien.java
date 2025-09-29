package entidad;

import elementos.Audio;
import java.awt.Graphics;
import java.util.Random;
import elementos.Dimensiones;
import elementos.Tiempo;
import implementacion.Principal;
import javax.swing.ImageIcon;

/**Subclase BalaAlien para el manejo de las balas en pantalla**/
public class BalaAlien extends Entidad {

    /**Variable random para ejecutar el disparo aleatorio de las balas de los Aliens**/
    Random random = new Random();

    /**Constructor de BalaAlien para el manejo del disparo teniendo en cuenta
     los parametros de la ubicacion del Alien.
     * parametros X, posicionY, dx, dy, para 
     * su posicion, movimiento en dx y dy y cargador de imagenes**/
    public BalaAlien(int[] formaPosicionAlien) {
        /**Variables de la clase padre que toman en cuenta la posicion del Alien**/
        super.posicionX = formaPosicionAlien[0] + Dimensiones.anchoAlien / 2 - 1;
        super.posicionY = formaPosicionAlien[1] + Dimensiones.alturaAlien;
        /**Inicializacion de variables de la clase padre
         * para la posicion y movimiento de las balas de los Aliens. **/
        super.ancho = Dimensiones.anchoBalaAlien;
        super.altura = Dimensiones.alturaBalaAlien;
        super.dx = 0;
        super.dy = Dimensiones.movVerticalBalaAlien;
        /**Inicializacion de variables de la clase padre
         * para cargar las imagenes de las balas de los Aliens. **/
        super.imagen1 = "/imagenes/BalaAlien1.png";
        super.imagen2 = "/imagenes/BalaAlien2.png";
        super.imagen3 = "";
        /**Condicion if para disparar cualquiera de las dos balas aleatoriamente**/
        if (random.nextInt(2) == 0) {
            super.icono = new ImageIcon(getClass().getResource(super.imagen1));
        } else {
            super.icono = new ImageIcon(getClass().getResource(super.imagen2));
        }
        super.imagen = this.icono.getImage();
    }

    /**Metodo que actualiza el desplazamiento de la bala disparada por un Alien
     * retorna la posicion de la bala en Y
     */
    public int desplazamientoBalaAlien() {
        /**Cada 4 ciclos, actualiza la posición vertical de la bala**/
        if (Tiempo.contador % 4 == 0) {
            if (this.posicionY < 600) {
                this.posicionY = this.posicionY + Dimensiones.movVerticalBalaAlien;
            }
        }
        return posicionY;
    }
    
    /**Metodo que dibuja la bala del Alien**/
    public void drawBalaAlien(Graphics g) {
        g.drawImage(this.imagen, this.posicionX, this.desplazamientoBalaAlien(), null);
    }

    /**Metodo que verifica la superficie del escudo**/
    private boolean disparaAlienAlturaDeEscudo() {
        if (this.posicionY < Dimensiones.posicionYEscudo + Dimensiones.alturaEscudo && this.posicionY + this.altura > Dimensiones.posicionYEscudo) {
            return true;
        } else {
            return false;
        }
    }
    
    /**Metodo que verifica la la cercania de la bala con el escudo**/
    private int escudoCerca() {
        //La bala encuentra el valor del escudo
        int numeroEscudo = -1;
        int columna = -1;
        while (numeroEscudo == -1 && columna < 4) {
            columna++;
            if (this.posicionX + this.ancho - 1 > Dimensiones.margenVentana + Dimensiones.posicionXEscudo + columna * (Dimensiones.anchoEscudo
                    + Dimensiones.espaciadoEscudo)
                    && this.posicionX + 1 < Dimensiones.margenVentana + Dimensiones.posicionXEscudo + Dimensiones.anchoEscudo
                    + columna * (Dimensiones.anchoEscudo + Dimensiones.espaciadoEscudo)) {
                numeroEscudo = columna;
            }
        }
        return numeroEscudo;
    }

    /**Metodo que calcula la abscisa X donde la bala toca al escudo**/
    private int abscisaContactaBalaAlienEscudo(Escudo escudo) {
        int posXBalaAlien = -1;
        if (this.posicionX + this.ancho > escudo.getPosicionX() && this.posicionX < escudo.getPosicionX() + Dimensiones.anchoEscudo) {
            posXBalaAlien = this.posicionX;
        }
        return posXBalaAlien;
    }

    /**Metodo que verifica y retorna el valor en X impactado por la bala**/
    public int[] balaAlienTocaEscudo() {
        int[] regresaToque = {-1, -1};
        if (this.disparaAlienAlturaDeEscudo() == true) {
            regresaToque[0] = this.escudoCerca();
            if (regresaToque[0] != -1) {
                /**Calcula la posición X exacta de impacto con el escudo. **/
                regresaToque[1] = this.abscisaContactaBalaAlienEscudo(
                        Principal.entorno.formaEscudos[regresaToque[0]]);
            }
        }
        return regresaToque;
    }

    /**Metodo que destruye las partes impactadas por la bala del alien**/
    public void balaAlienDestruyeEscudo(Escudo formaEscudos[]) {
        int[] tab = this.balaAlienTocaEscudo();
        if (tab[0] != -1) {
            if (formaEscudos[tab[0]].encontrarAlturaLadrillo(formaEscudos[tab[0]].encontrarColumEscudo(tab[1])) != -1
                    && formaEscudos[tab[0]].encontrarAlturaLadrillo(formaEscudos[tab[0]].encontrarColumEscudo(tab[1])) != 27) {
                /**Destruye el ladrillo en la posición exacta de impacto**/
                formaEscudos[tab[0]].rompeAlturaLadrillo(tab[1]);									
                this.posicionY = 700;
            }
        }
    }

    /**Metodo que verifica si la bala del alien toca la nave espacial**/
    public boolean tocaNaveEspacial(NaveEspacial nave) {
        if (this.posicionY < nave.getPosicionY() + nave.getAltura() && this.posicionY + this.altura > nave.getPosicionY()
                && this.posicionX + this.ancho > nave.getPosicionX() && this.posicionX < nave.getPosicionX() + nave.getAncho()) {
            this.posicionY = 700;
            Audio.playSound("/pistaAudios/DestruccionNave.wav");
            //Retorna que la bala toco la Nave
            return true;
        } else {
            return false;
        }
    }
}
