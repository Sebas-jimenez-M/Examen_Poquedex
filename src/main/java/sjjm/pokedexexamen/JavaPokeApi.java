package sjjm.pokedexexamen;

import java.util.ArrayList;
import java.util.List;

public class JavaPokeApi {
    // ESTA ES LA LISTA GLOBAL: Static para que no se borre al cambiar de ventana
    public static List<Pokemon> listaPokemonesGuardados = new ArrayList<>();

    public static void main(String[] args) {
        // Iniciamos con la interfaz de búsqueda
        InterfasBusqueda inicio = new InterfasBusqueda();
        inicio.setVisible(true);
        
    }
}
