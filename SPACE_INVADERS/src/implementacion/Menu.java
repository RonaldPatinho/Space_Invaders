package implementacion;

import elementos.Dimensiones;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**Clase Menu que representa la primera ventana del juego**/
public class Menu extends JFrame {
    /**JPanel con todos los elementos del Menu**/
    private JPanel panelMenu;
    private JButton btnIniciarJuego, btnInstrucciones, btnCreditos, btnSalir;
    /**Variable que indica si el juego debe iniciar**/
    public static boolean iniciarJuego = false;
    /**Variable que sirve para almacenar el nombre del jugador**/
    public static String nombreJugador; 

    /**Constructor para la clase Menu, configura la ventana principal**/
    public Menu() {
        setTitle("Menu Space Invaders");
        setSize(Dimensiones.anchoVentana, Dimensiones.alturaVentana);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        iniciarComponentes();
    }
    
    /**Inicializa y configura los componentes del Menu**/
    private void iniciarComponentes() {
        panelMenu = new JPanel();
        panelMenu.setLayout(null); 
        panelMenu.setBackground(Color.BLACK);
        
        /**Carga y redimensiona la imagen de la portada**/
        ImageIcon portada = new ImageIcon(getClass().getResource("/imagenes/PortadaMenu.png"));
        //ScaledInstance para hacerlo mas pequeno, 300x136
        Image img = portada.getImage().getScaledInstance(300, 136, Image.SCALE_SMOOTH);
        ImageIcon portadaEscalada = new ImageIcon(img);
        JLabel lblPortada = new JLabel(portadaEscalada);

        /**Variables para el posicionado de la portada**/
        int xPortada = (Dimensiones.anchoVentana - 300) / 2;
        int yPortada = 70;
        lblPortada.setBounds(xPortada, yPortada, 300, 136);
        panelMenu.add(lblPortada);

        /**Inicializacion de los Botones para el Menu**/
        btnIniciarJuego = new JButton("INICIAR JUEGO");
        btnInstrucciones = new JButton("INSTRUCCIONES");
        btnCreditos = new JButton("CREDITOS");
        btnSalir = new JButton("SALIR");
        //Acciones de los botones al hacer clic
        btnIniciarJuego.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego();
            }
        });
        btnInstrucciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarInstrucciones();
            }
        });
        btnCreditos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarCreditos();
            }
        });
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Termina la aplicación
            }
        });
        
        /**Configuracion para el posicionamiento de todos los botones**/
        int anchoBoton = 200;
        int alturaBoton = 40;
        int espacioEntreBotones = 20;
        int x = (Dimensiones.anchoVentana - anchoBoton) / 2;
        int y = 240;
 
        btnIniciarJuego.setBounds(x, y, anchoBoton, alturaBoton);
        btnInstrucciones.setBounds(x, y + alturaBoton + espacioEntreBotones, anchoBoton, alturaBoton);
        btnCreditos.setBounds(x, y + 2 * (alturaBoton + espacioEntreBotones), anchoBoton, alturaBoton);
        btnSalir.setBounds(x, y + 3 * (alturaBoton + espacioEntreBotones), anchoBoton, alturaBoton);
        //Colores
        btnIniciarJuego.setBackground(Color.ORANGE);
        btnInstrucciones.setBackground(Color.MAGENTA);
        btnCreditos.setBackground(Color.CYAN);
        btnSalir.setBackground(Color.RED);

        /**Se anaden los botones al panel**/
        panelMenu.add(btnIniciarJuego);
        panelMenu.add(btnInstrucciones);
        panelMenu.add(btnCreditos);
        panelMenu.add(btnSalir);
        /**Se anade el panel a la ventana**/
        this.add(panelMenu);
    }
    
    /**Metodo que un dialogo para ingresar el nombre del jugador,
     * si es aceptado, arranca el juego y cierra el Menu**/
    private void iniciarJuego() {
        nombreJugador = JOptionPane.showInputDialog(this, "Ingresa tu nombre:", "Nombre del jugador", JOptionPane.PLAIN_MESSAGE);
        if (nombreJugador != null && !nombreJugador.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Bienvenido, " + nombreJugador + ". El juego comenzará pronto.");
            iniciarJuego = true;
            dispose(); //Cierra el menú
        }
    }
    
    /**Metodo para mostrar las instrucciones del juego**/
    private void mostrarInstrucciones() {
        JOptionPane.showMessageDialog(this, "OBJETIVO: \n"
                + "Destruir todos los Aliens antes de que te alcancen.\n"
                + "\n"
                + "TECLAS:\n"
                + " -Izquierda[<]: La Nave se mueve hacia la izquierda.\n"
                + " -Derecha[>]: La Nave se mueve hacia la derecha. \n"
                + " -Espacio[_]: La Nave dispara.\n",
                "Instrucciones del Juego", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**Metodo para mostrar los creditos del juego**/
    private void mostrarCreditos() {
        JOptionPane.showMessageDialog(this, "Imagenes originales. \n"
                + "\n"
                + "Efectos de sonido extraidos de:\n"
                + " -https://pixabay.com/sound-effects/ \n"
                + " -https://www.freesoundeffects.com/ \n"
                + "\n"
                + "Idea original detras de Space Invaders:\n"
                + " -Tomohiro Nishikado\n"
                + " -Taito Corporation©", "Creditos", JOptionPane.INFORMATION_MESSAGE);
    }
}
