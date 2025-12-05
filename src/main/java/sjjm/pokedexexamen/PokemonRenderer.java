package sjjm.pokedexexamen;

import java.awt.Component;
import java.awt.Image;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;

public class PokemonRenderer extends DefaultListCellRenderer {
    // Cache simple para no descargar la imagen cada vez que mueves el scroll
    private Map<String, ImageIcon> imageCache = new HashMap<>();

    @Override
    public Component getListCellRendererComponent(
            JList<?> list, Object value, int index, 
            boolean isSelected, boolean cellHasFocus) {
        
        // Obtenemos la etiqueta base (texto + fondo)
        JLabel label = (JLabel) super.getListCellRendererComponent(
                list, value, index, isSelected, cellHasFocus);
        
        if (value instanceof Pokemon) {
            Pokemon p = (Pokemon) value;
            // Texto personalizado con HTML para formato
            String info = "<html><b>" + p.getNombre() + "</b> (ID: " + p.getId() + ")<br>"
                        + "Peso: " + p.getPeso() + " | Altura: " + p.getAltura() + "</html>";
            label.setText(info);
            
            // Manejo de Imagen
            String urlStr = p.getImageUrl();
            if (urlStr != null) {
                if (imageCache.containsKey(urlStr)) {
                    label.setIcon(imageCache.get(urlStr));
                } else {
                    try {
                        // Descargar y redimensionar imagen pequeña para la lista (50x50)
                        URL url = new URL(urlStr);
                        ImageIcon icon = new ImageIcon(url);
                        Image img = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                        ImageIcon finalIcon = new ImageIcon(img);
                        
                        imageCache.put(urlStr, finalIcon);
                        label.setIcon(finalIcon);
                    } catch (Exception e) {
                        // Si falla la imagen, no ponemos icono
                    }
                }
            }
        }
        return label;
    }
}
