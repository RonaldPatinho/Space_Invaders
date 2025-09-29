package entidad;

import elementos.Audio;
import java.awt.Graphics;

import elementos.Dimensiones;
import elementos.Tiempo;
import implementacion.Principal;
import java.util.Random;

/**Clase TropaAliens para la gestion de los Aliens y su funcionamiento,
* como el movimiento, la cantidad, la aparicion y eliminacion**/
public class TropaAliens {

    /**Matriz con la cantidad de Aliens por fila y columna**/
    private Alien formacionAliens[][] = new Alien[5][10];
    /**Variable que controla el movimiento hacia la derecha e izquierda**/
    private boolean recorridoDerecha, pos1;
    
    private int velocidad;

    /**Arreglo que almacena la posicion del alien muerto en la matriz**/
    private int[] ubiAlienMuerto = {-1, -1};

    Random random = new Random();

    /**Numero total de aliens tomado de la clase Dimensiones**/
    private int numero_Aliens = Dimensiones.numeroAliens;
    /**Contador para el sonido de los Aliens**/
    private int contadorSonidoAlien = 0;

    /**Constructor para el el orden de formacion de los Aliens,
     * asi como su movimiento y velocidad. **/
    public TropaAliens() {
        this.inicioFormacionAliens();
        this.recorridoDerecha = true;
        this.pos1 = true;
        this.velocidad = Dimensiones.velocidadAlien;

    }
    
    /**Metodo que crea dicha formacion inicial de los Aliens**/
    private void inicioFormacionAliens() {
        /**Bucle for para recorrer las columnas y filas,
         * para llenar la Matriz con las instancias de Alien. **/
        for (int columna = 0; columna<10; columna++) {
            /**Primera fila para los calamares(superiores)**/
            this.formacionAliens[0][columna] = new Alien(Dimensiones.posInicialXAlien + (Dimensiones.anchoAlien + Dimensiones.columnaAlien) * columna,
                Dimensiones.posInicialYAlien, "/imagenes/AlienCalamar1.png", "/imagenes/AlienCalamar2.png");
            for (int fila = 1; fila<3; fila++) {
                /**Segunda y tercera fila para los cangrejos(medio)**/
                this.formacionAliens[fila][columna] = new Alien(Dimensiones.posInicialXAlien + (Dimensiones.anchoAlien + Dimensiones.columnaAlien)
                * columna, Dimensiones.posInicialYAlien + Dimensiones.filaAlien * fila, "/imagenes/AlienCangrejo1.png", "/imagenes/AlienCangrejo2.png");
            }
            for (int fila = 3; fila<5; fila++) {
                /**Cuarta y quinta fila para los pulpos(inferiores)**/
                this.formacionAliens[fila][columna] = new Alien(Dimensiones.posInicialXAlien + (Dimensiones.anchoAlien + Dimensiones.columnaAlien)
                * columna, Dimensiones.posInicialYAlien + Dimensiones.filaAlien * fila, "/imagenes/AlienPulpo1.png", "/imagenes/AlienPulpo2.png");
            }
        }
    }

    /**Metodo que dibuja los Aliens**/
    public void drawAlien(Graphics g) {
        /**Condicion if para el control del desplazamiento segun el contador**/
        if (Tiempo.contador % (100 - 10 * this.velocidad) == 0) {
            this.desplazamientoAliens();
        }
        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 5; fila++) {
                if (this.formacionAliens[fila][columna] != null) {
                    this.formacionAliens[fila][columna].seleccionarImagen(pos1);
                    g.drawImage(this.formacionAliens[fila][columna].getImagen(), this.formacionAliens[fila][columna].getPosicionX(), this.formacionAliens[fila][columna].getPosicionY(), null);
                }
            }
        }

    }
    
    /**Metodo para detectar si los Aliens han alcanzado el margenIzquierdo de la pantalla**/
    private boolean margenIzquierdo() {
        boolean respuesta = false;
        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 5; fila++) {
                if (this.formacionAliens[fila][columna] != null) {
                    if (this.formacionAliens[fila][columna].getPosicionX() < Dimensiones.margenVentana) {
                        respuesta = true;
                        break;
                    }
                }
            }
        }
        return respuesta;
    }

    /**Metodo para detectar si los Aliens han alcanzado el margenDerecho de la pantalla**/
    private boolean margenDerecho() {
        boolean respuesta = false;
        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 5; fila++) {
                if (this.formacionAliens[fila][columna] != null) {
                    if (this.formacionAliens[fila][columna].getPosicionX()
                            > Dimensiones.anchoVentana - Dimensiones.anchoAlien - Dimensiones.movimientoAlienX - Dimensiones.margenVentana) {
                        respuesta = true;
                        break;
                    }
                }
            }
        }
        return respuesta;
    }

    /**Al tocar un margen, caen y cabian su direccion**/
    public void caidaYGiroAlien() {
        if (this.margenDerecho() == true) {
            for (int columna = 0; columna < 10; columna++) {
                for (int fila = 0; fila < 5; fila++) {
                    if (this.formacionAliens[fila][columna] != null) {
                        this.formacionAliens[fila][columna].setPosicionY(this.formacionAliens[fila][columna].getPosicionY() + Dimensiones.movimientoAlienY);
                    }
                }
            }
            this.recorridoDerecha = false;
            if (this.velocidad < 9) {
                this.velocidad++;
            }
        } else {
            if (this.margenIzquierdo() == true) {
                for (int columna = 0; columna < 10; columna++) {
                    for (int fila = 0; fila < 5; fila++) {
                        if (this.formacionAliens[fila][columna] != null) {
                            this.formacionAliens[fila][columna].setPosicionY(
                                    this.formacionAliens[fila][columna].getPosicionY() + Dimensiones.movimientoAlienY);
                        }
                    }
                }
                this.recorridoDerecha = true;
                if (this.velocidad < 9) {
                    this.velocidad++;
                }
            }
        }
    }
    
    /**Metodo que actualiza (tanto der e izq) el desplazamiento de los Aliens en pantalla**/
    public void desplazamientoAliens() {
        /**Si un Alien muere, lo borra**/
        if (this.ubiAlienMuerto[0] != -1) {
            borrarAlienMuerto(ubiAlienMuerto);
            ubiAlienMuerto[0] = -1;
        }
        /**Condicion if para moverlos a la derecha**/
        if (this.recorridoDerecha == true) {
            for (int columna = 0; columna < 10; columna++) {
                for (int fila = 0; fila < 5; fila++) {
                    if (this.formacionAliens[fila][columna] != null) {
                        this.formacionAliens[fila][columna].setPosicionX(this.formacionAliens[fila][columna].getPosicionX() + Dimensiones.movimientoAlienX);

                    }
                }
            }
        /**Condicion if para moverlos a la izquierda**/
        } else {
            for (int columna = 0; columna < 10; columna++) {
                for (int fila = 0; fila < 5; fila++) {
                    if (this.formacionAliens[fila][columna] != null) {
                        this.formacionAliens[fila][columna].setPosicionX(this.formacionAliens[fila][columna].getPosicionX() - Dimensiones.movimientoAlienX);

                    }
                }
            }
        }

        /**Se reproduce el sonido por el movimiento de los Aliens**/
        this.movAlienSonidos();
        /**Animacion de los Aliens**/
        this.contadorSonidoAlien++;
        
        /**Condicion if para verificar que los Aliens deben cambiar de direccion**/
        if (this.pos1 == true) {
            this.pos1 = false;
        } else {
            this.pos1 = true;
        }
        this.caidaYGiroAlien();
    }

    /**Metodo que detecta el impacto de la bala con un Alien**/
    public void balaNaveImpactaAlien(BalaNave balaNave) {
        for (int columna = 0; columna < 10; columna++) {
            for (int fila = 0; fila < 5; fila++) {
                if (this.formacionAliens[fila][columna] != null) {
                    if (balaNave.muereAlien(this.formacionAliens[fila][columna]) == true) {
                        this.formacionAliens[fila][columna].vivo = false;
                        //Desaparece la bala
                        balaNave.posicionY = -1;
                        this.ubiAlienMuerto[0] = fila;
                        this.ubiAlienMuerto[1] = columna;
                        /**Condicion if que actualiza el puntaje segun el tipo de Alien**/
                        if (fila == 0) {
                            Principal.entorno.puntaje = Principal.entorno.puntaje + Dimensiones.puntosCalamar;
                        } else if (fila > 0 && fila < 3) {
                            Principal.entorno.puntaje = Principal.entorno.puntaje + Dimensiones.puntosCangrejo;
                        } else {
                            Principal.entorno.puntaje = Principal.entorno.puntaje + Dimensiones.puntosPulpo;
                        }
                        break;
                    }
                }
            }
        }
    }

    /**Metodo que elimina un alien muerto de la formacion**/
    private void borrarAlienMuerto(int[] ubiAlienMuerto) {
        this.formacionAliens[ubiAlienMuerto[0]][ubiAlienMuerto[1]] = null;
        this.numero_Aliens--;
    }

    /**Metodo que selecciona un alien aleatorio para disparar
     * retorna posicionAlien
     */
    public int[] escogeAlienDisparador() {
        int posicionAlien[] = {-1, -1};
        if (this.numero_Aliens != 0) {
            do {
                int columna = random.nextInt(10); 		
                for (int fila = 4; fila >= 0; fila--) {
                    if (formacionAliens[fila][columna] != null) {
                        posicionAlien[0] = this.formacionAliens[fila][columna].getPosicionX();
                        posicionAlien[1] = this.formacionAliens[fila][columna].getPosicionY();
                        break;
                    }
                }
            } while (posicionAlien[0] == -1);
        }
        return posicionAlien;
    }
    
    /**Metodo que gestiona los sonidos de los Aliens**/
    private void movAlienSonidos() {
        int cont = this.contadorSonidoAlien % 4;
        if (cont == 0) {
            Audio.playSound("/pistaAudios/NotaMovimiento1.wav");
        } else if (cont == 1) {
            Audio.playSound("/pistaAudios/NotaMovimiento2.wav");
        } else if (cont == 2) {
            Audio.playSound("/pistaAudios/NotaMovimiento3.wav");
        } else {
            Audio.playSound("/pistaAudios/NotaMovimiento4.wav");
        }
    }

    /**Metodo que retorna el numero de Aliens vivos**/
    public int getNumero_Aliens() {
        return numero_Aliens;
    }
    
    /**Metodo que obtiene la posicion del Alien mas baja en la pantalla**/
    public int posicionAlienMasBaja() {
        int posicionBaja = 0, posicionBajaFinal = 0;
        for (int columna = 1; columna < 10; columna++) {
            for (int fila = 4; fila >= 0; fila--) {
                if (this.formacionAliens[fila][columna] != null) {
                    posicionBaja = this.formacionAliens[fila][columna].posicionY + this.formacionAliens[fila][columna].altura;
                    break;
                }
            }
            if (posicionBaja > posicionBajaFinal) {
                posicionBajaFinal = posicionBaja;
            }
        }
        return posicionBajaFinal;
    }

}
