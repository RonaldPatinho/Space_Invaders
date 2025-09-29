package entidad;

import elementos.Audio;
import elementos.Dimensiones;
import java.awt.Color;
import java.awt.Graphics;

/**Subclase Escudo para para formar los tanques que protegen al jugador**/
public class Escudo extends Entidad {

    /**Variables que indican las filas y columnas segun las dimensiones de los escudos**/
    private final int numFilas = Dimensiones.alturaEscudo / Dimensiones.dimensionLadrillo;
    private final int numColumnas = Dimensiones.anchoEscudo / Dimensiones.dimensionLadrillo;

    /**Matriz que representa la formacion de ladrillos en el escudo**/
    boolean formacionEscudos[][] = new boolean[numFilas][numColumnas];

    /**Constructor que inicializa la posicion X y Y para la formacion de ladrillos en los escudos**/
    public Escudo(int posicionX) {
        super.posicionX = posicionX;
        super.posicionY = Dimensiones.posicionYEscudo;
        this.iniciarFormacionEscudos();
    }

    /**Metodo que inicializa los Escudos**/
    public void iniciarFormacionEscudos() {
        for (int fila = 0; fila < numFilas; fila++) {
            for (int columna = 0; columna < numColumnas; columna++) {
                formacionEscudos[fila][columna] = true;
            }
        }
        for (int columna = 0; columna < 6; columna++) {
            for (int fila = 0; fila < 2; fila++) {
                formacionEscudos[fila][columna] = false;
                formacionEscudos[fila][numColumnas - columna - 1] = false;
            }
        }
        for (int columna = 0; columna < 4; columna++) {
            for (int fila = 2; fila < 4; fila++) {
                formacionEscudos[fila][columna] = false;
                formacionEscudos[fila][numColumnas - columna - 1] = false;
            }
        }
        for (int columna = 0; columna < 2; columna++) {
            for (int fila = 4; fila < 6; fila++) {
                formacionEscudos[fila][columna] = false;
                formacionEscudos[fila][numColumnas - columna - 1] = false;
            }
        }
        for (int fila = 18; fila < numFilas; fila++) {
            for (int columna = 10; columna < numColumnas - 10; columna++) {
                formacionEscudos[fila][columna] = false;
            }
        }
        for (int columna = 12; columna < numColumnas - 12; columna++) {
            for (int fila = 16; fila < 18; fila++) {
                formacionEscudos[fila][columna] = false;
                formacionEscudos[fila][numColumnas - columna - 1] = false;
            }
        }
        for (int columna = 14; columna < numColumnas - 14; columna++) {
            for (int fila = 14; fila < 16; fila++) {
                formacionEscudos[fila][columna] = false;
                formacionEscudos[fila][numColumnas - columna - 1] = false;
            }
        }
        for (int columna = 0; columna < 2; columna++) {
            for (int fila = 4; fila < 6; fila++) {
                formacionEscudos[fila][columna] = false;
                formacionEscudos[fila][numColumnas - columna - 1] = false;
            }
        }
    }

    /**Metodo que dibuja el escudo en pantalla**/
    public void drawEscudo(Graphics g2) {
        for (int fila = 0; fila < numFilas; fila++) {
            for (int columna = 0; columna < numColumnas; columna++) {
                if (formacionEscudos[fila][columna] == true) {
                    g2.setColor(Color.GREEN);
                } else {
                    g2.setColor(Color.BLACK);
                }
                g2.fillRect(this.posicionX + Dimensiones.dimensionLadrillo * columna, this.posicionY
                        + Dimensiones.dimensionLadrillo * fila, Dimensiones.dimensionLadrillo, Dimensiones.dimensionLadrillo);
            }
        }
    }
    
    /**Metodo que encuentra la columna que fue impactada por un misil (Bala Alien)
     * parametro para misilAlien
     * retorna -1 si la columna es invalida
     */
    public int encontrarColumEscudo(int misilAlien) {
    int columna = (misilAlien - this.posicionX) / Dimensiones.dimensionLadrillo;
    if (columna < 0 || columna >= numColumnas) {
        return -1;
    }
    return columna;
}

    /**Metodo que encuentra la fila en donde este un ladrillo
     * parametro columna
     * retorna -1 si la columna es invalida
     */
    public int encontrarLadrillo(int columna) {
    if (columna < 0 || columna >= numColumnas) {
        return -1;
    }
    int fila = numFilas - 1;
    while (fila >= 0 && formacionEscudos[fila][columna] == false) {
        fila--;
    }
    return fila;
}

    
    /**Metodo que elimina los ladrillos en la columna impactada por una bala**/
    private void borrarLadrillo(int fila, int columna) {
        for (int cont = 0; cont < 6; cont++) {
            if (fila - cont >= 0) {
                formacionEscudos[fila - cont][columna] = false;
                //Tambien destruye el ladrillo adyacente por la derecha si existe
                if (columna < numColumnas - 1) {
                    formacionEscudos[fila - cont][columna + 1] = false;
                }
            }
        }
    }
    
    /**Metodo que destruye un ladrillo cuando una bala lo impacta**/
    public void rompeLadrillo(int xBala) {
    Audio.playSound("/pistaAudios/EscudoRoto.wav");
    int columna = this.encontrarColumEscudo(xBala);
    if (columna != -1) {
        this.borrarLadrillo(encontrarLadrillo(columna), columna);
    }
}

    /**Metodo que encuentra la altura del primer ladrillo desde la parte superior de la columna**/
    public int encontrarAlturaLadrillo(int columna) {
        int fila = 0;
        if (columna != -1) {
            while (fila < numFilas && formacionEscudos[fila][columna] == false) {
                fila++;
            }
        }
        return fila;
    }
    
    /**Metodo que elimina los ladrillos desde la parte superior en impacto de la bala**/
    private void borrarAlturaLadrillo(int fila, int columna) {
        for (int cont = 0; cont < 6; cont++) {
            if (fila + cont < numFilas && columna != -1) {
                formacionEscudos[fila + cont][columna] = false;
                if (columna < numColumnas - 1) {
                    formacionEscudos[fila + cont][columna + 1] = false;
                }
            }
        }
    }
    
    /**Metodo que destruye un ladrillo cuando una bala lo impacta**/
    public void rompeAlturaLadrillo(int xBala) {
        // R�capitule les 3 m�thodes qui pr�c�dent
        Audio.playSound("/pistaAudios/EscudoRoto.wav");
        int columna = this.encontrarColumEscudo(xBala);
        this.borrarAlturaLadrillo(encontrarAlturaLadrillo(columna), columna);
    }
}
