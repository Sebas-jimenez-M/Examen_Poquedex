package sjjm.pokedexexamen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InterfasBusqueda extends JFrame {

    private CPokeApi api = new CPokeApi();
    private JTextField txtBusqueda;
    private JButton btnBuscarID;
    private JButton btnBuscarNombre;
    private JButton btnVerHistorial;

    public InterfasBusqueda() {
        initComponents();
        this.setLocationRelativeTo(null); // Centrar ventana
        this.setTitle("Buscador de Pokémon");
    }

    private void realizarBusqueda() {
        String texto = txtBusqueda.getText();
        Pokemon p = api.buscarPokemon(texto);

        if (p != null) {
            JavaPokeApi.listaPokemonesGuardados.add(p);
            new Resultado(p).setVisible(true);
            this.dispose();
        }
    }

    private void initComponents() {
        JPanel panelFondo = new JPanel();
        panelFondo.setBackground(new Color(255, 51, 51)); // Rojo Pokédex
        panelFondo.setLayout(null);

        // Panel decorativo azul superior
        JPanel panelAzul = new JPanel();
        panelAzul.setBackground(new Color(153, 153, 255));
        panelAzul.setBounds(70, 30, 350, 40);
        panelFondo.add(panelAzul);

        // Etiqueta
        JLabel label = new JLabel("Introduce Nombre o ID:");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setBounds(70, 80, 200, 20);
        panelFondo.add(label);

        // Campo de Texto
        txtBusqueda = new JTextField();
        txtBusqueda.setBounds(70, 110, 350, 35);
        panelFondo.add(txtBusqueda);

        // Botón Buscar ID
        btnBuscarID = new JButton("Buscar ID");
        btnBuscarID.setBackground(new Color(204, 204, 255));
        btnBuscarID.setBounds(70, 160, 120, 35);
        btnBuscarID.addActionListener(e -> realizarBusqueda());
        panelFondo.add(btnBuscarID);

        // Botón Buscar Nombre
        btnBuscarNombre = new JButton("Buscar Nombre");
        btnBuscarNombre.setBackground(new Color(204, 204, 255));
        btnBuscarNombre.setBounds(300, 160, 120, 35);
        btnBuscarNombre.addActionListener(e -> realizarBusqueda());
        panelFondo.add(btnBuscarNombre);

        // Botón Historial
        btnVerHistorial = new JButton("Ver Historial");
        btnVerHistorial.setBackground(new Color(204, 204, 255));
        btnVerHistorial.setBounds(170, 250, 150, 40);
        btnVerHistorial.addActionListener(e -> {
            new NewJFrame().setVisible(true);
            this.dispose();
        });
        panelFondo.add(btnVerHistorial);

        // Configuración de la ventana
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(panelFondo);
        this.setSize(500, 400);
    }
}