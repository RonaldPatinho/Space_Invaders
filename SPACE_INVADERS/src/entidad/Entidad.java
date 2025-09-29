package entidad;

import java.awt.Image;
import javax.swing.ImageIcon;

/**Clase Entidad para todos los prametros generales
 * que involucra una entidad mostrada en pantalla
 * parametros para posicionX, posicionY, dx, dy, para 
 * su posicion, movimiento en dx y dy y cargador de imagenes
 */
public abstract class Entidad {

    /**Variables que controlan las dimensiones y las imagenes de todas las Entidades**/
    protected int ancho, altura, posicionX, posicionY, dx, dy;
    protected boolean vivo;
    protected String imagen1, imagen2, imagen3;
    protected ImageIcon icono;
    protected Image imagen;

    
    /**Metodos setter y getter para el ancho y la altura**/
    public void setAncho(int ancho) {
        this.ancho = ancho;
    }
    public void setAltura(int alto) {
        this.altura = alto;
    }
    public int getAncho() {
        return ancho;
    }
    public int getAltura() {
        return altura;
    }
    
    /**Metodos setter y getter para la posicion X y Y**/
    public void setPosicionX(int posicionX) {
        this.posicionX = posicionX;
    }
    public void setPosicionY(int posicionY) {
        this.posicionY = posicionY;
    }
    public int getPosicionX() {
        return posicionX;
    }
    public int getPosicionY() {
        return posicionY;
    }
    
    /**Metodos setter y getter para el movimiento de posicion X y Y**/
    public void setDx(int dx) {
        this.dx = dx;
    }
    public void setDy(int dy) {
        this.dy = dy;
    }
    public int getDx() {
        return dx;
    }
    public int getDy() {
        return dy;
    }

    /**Metodo is y setter para para saber si la entidad esta viva. **/
    public boolean isVivo() {
        return vivo;
    }
    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }
    
    /**Metodos setter y getter que acceden y modifican las propiedades de las imagenes**/
    public void setImagen1(String imagen1) {
        this.imagen1 = imagen1;
    }
    public void setImagen2(String imagen2) {
        this.imagen2 = imagen2;
    }
    public void setImagen3(String imagen3) {
        this.imagen3 = imagen3;
    }
    public String getImagen1() {
        return imagen1;
    }
    public String getImagen2() {
        return imagen2;
    }
    public String getImagen3() {
        return imagen3;
    }
    public void setIcono(ImageIcon icono) {
        this.icono = icono;
    }
    public ImageIcon getIcono() {
        return icono;
    }
    public void setImagen(Image imagen) {
        this.imagen = imagen;
    }
    public Image getImagen() {
        return imagen;
    }

}
