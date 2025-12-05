package sjjm.pokedexexamen;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class Resultado extends JFrame {

    private JPanel panelImagen;
    private JList<String> listaDatos;
    private DefaultListModel<String> modeloLista;

    public Resultado(Pokemon p) {
        initComponents();
        this.setLocationRelativeTo(null);
        mostrarDatos(p);
    }

    private void mostrarDatos(Pokemon p) {
        // Llenar lista
        modeloLista.clear();
        modeloLista.addElement("Nombre: " + p.getNombre());
        modeloLista.addElement("ID: " + p.getId());
        modeloLista.addElement("Peso: " + p.getPeso() + " hg");
        modeloLista.addElement("Altura: " + p.getAltura() + " dm");

        // Cargar imagen
        try {
            String urlStr = p.getImageUrl();
            if (urlStr != null) {
                ImageIcon icon = new ImageIcon(new URL(urlStr));
                Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                JLabel lbl = new JLabel(new ImageIcon(img));
                
                panelImagen.removeAll();
                panelImagen.add(lbl);
                panelImagen.revalidate();
                panelImagen.repaint();
            }
        } catch (Exception e) {
            System.out.println("Error img: " + e.getMessage());
        }
    }

    private void initComponents() {
        JPanel panelFondo = new JPanel();
        panelFondo.setBackground(new Color(255, 51, 51));
        panelFondo.setLayout(null);

        // Panel para la imagen
        panelImagen = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelImagen.setBackground(new Color(153, 153, 255));
        panelImagen.setBounds(90, 30, 300, 130);
        panelFondo.add(panelImagen);

        // Lista de datos
        modeloLista = new DefaultListModel<>();
        listaDatos = new JList<>(modeloLista);
        JScrollPane scroll = new JScrollPane(listaDatos);
        scroll.setBounds(90, 180, 300, 100);
        panelFondo.add(scroll);

        // Botón Historial
        JButton btnHistorial = new JButton("Ver Historial");
        btnHistorial.setBounds(50, 300, 150, 30);
        btnHistorial.addActionListener(e -> {
            new NewJFrame().setVisible(true);
            this.dispose();
        });
        panelFondo.add(btnHistorial);

        // Botón Volver
        JButton btnVolver = new JButton("Volver a Buscar");
        btnVolver.setBounds(280, 300, 150, 30);
        btnVolver.addActionListener(e -> {
            new InterfasBusqueda().setVisible(true);
            this.dispose();
        });
        panelFondo.add(btnVolver);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setContentPane(panelFondo);
        this.setSize(500, 450);
    }
}
