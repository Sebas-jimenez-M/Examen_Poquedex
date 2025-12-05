package sjjm.pokedexexamen;

import com.google.gson.annotations.SerializedName;

public class Pokemon {
    private int id;
    private String name;
    private int weight;
    private int height;
    
    // Mapeo del JSON anidado para la imagen
    private Sprites sprites;

    public class Sprites {
        public String front_default;
    }

    // Getters
    public String getNombre() { 
        if(name == null) return "Desconocido";
        return name.substring(0, 1).toUpperCase() + name.substring(1); 
    }
    
    public int getId() { return id; }
    public int getPeso() { return weight; }
    public int getAltura() { return height; }
    
    public String getImageUrl() {
        return (sprites != null) ? sprites.front_default : null;
    }
    
    // Para mostrar en el historial (si falla el renderizador visual)
    @Override
    public String toString() {
        return "ID: " + id + " - " + getNombre();
    }
}