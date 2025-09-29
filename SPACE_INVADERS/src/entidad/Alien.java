package entidad;

import javax.swing.ImageIcon;
import elementos.Dimensiones;

/**Subclase Alien para el manejo de los enemigos en pantalla y su posicion**/
public class Alien extends Entidad {

    /**Constructor Alien
     * parametros para posicionX, posicionY, imagen1, imagen2, para 
     * su posicion, movimiento en dx y dy**/
    public Alien(int posicionX, int posicionY, String imagen1, String imagen2) {
        /**Inicializacion de variables de la clase padre
         * para la posicion y dimensiones de los Aliens. **/
        super.posicionX = posicionX;
        super.posicionY = posicionY;
        super.ancho = Dimensiones.anchoAlien;
        super.altura = Dimensiones.alturaAlien;
        super.dx = 0;
        super.dy = 0;
        super.vivo = true;
        
        /**Inicializacion de variables de la clase padre
         * para cargar las imagenes de los Aliens. **/
        super.imagen1 = imagen1;
        super.imagen2 = imagen2;
        super.imagen3 = "/imagenes/DestruccionAlien.png";
        super.icono = new ImageIcon(getClass().getResource(super.imagen1));
        super.imagen = this.icono.getImage();
    }

    /**Metodo que carga la imagen segun su posicion 1 o 2**/
    public void seleccionarImagen(boolean pos1) {
        
        if (this.vivo == true) {
            if (pos1 == true) {
                super.icono = new ImageIcon(getClass().getResource(imagen1));
            } else {
                super.icono = new ImageIcon(getClass().getResource(imagen2));
            }
        } else {
            super.icono = new ImageIcon(getClass().getResource(imagen3));
        }
        super.imagen = this.icono.getImage();
    }

}
