package sjjm.pokedexexamen;

import javax.swing.*;
import java.awt.*;

public class NewJFrame extends JFrame {

    private JList<Object> listaHistorial;

    public NewJFrame() {
        initComponents();
        this.setLocationRelativeTo(null);
        cargarHistorial();
    }

    private void cargarHistorial() {
        DefaultListModel<Object> model = new DefaultListModel<>();
        for (Pokemon p : JavaPokeApi.listaPokemonesGuardados) {
            model.addElement(p);
        }
        listaHistorial.setModel(model);
        // Asignar el renderizador personalizado (PokemonRenderer)
        listaHistorial.setCellRenderer(new PokemonRenderer());
    }

    private void initComponents() {
        JPanel panelFondo = new JPanel();
        panelFondo.setBackground(new Color(255, 51, 51));
        panelFondo.setLayout(null);

        // Título
        JLabel titulo = new JLabel("Historial de Búsquedas");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setBounds(30, 20, 300, 30);
        panelFondo.add(titulo);

        // Botón Volver
        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(400, 20, 80, 30);
        btnVolver.addActionListener(e -> {
            new InterfasBusqueda().setVisible(true);
            this.dispose();
        });
        panelFondo.add(btnVolver);

        // Lista
        listaHistorial = new JList<>();
        JScrollPane scroll = new JScrollPane(listaHistorial);
        scroll.setBounds(30, 70, 450, 350);
        panelFondo.add(scroll);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(panelFondo);
        this.setSize(530, 500);
    }
}