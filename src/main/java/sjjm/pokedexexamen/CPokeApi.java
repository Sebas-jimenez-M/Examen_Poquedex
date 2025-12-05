package sjjm.pokedexexamen;

import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.JOptionPane;

public class CPokeApi {
    
    public Pokemon buscarPokemon(String termino) {
        if (termino == null || termino.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Escriba un nombre o ID");
            return null;
        }

        try {
            // La API acepta tanto ID como Nombre en la misma URL
            String query = termino.toLowerCase().trim();
            URL url = new URL("https://pokeapi.co/api/v2/pokemon/" + query);
            
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.addRequestProperty("User-Agent", "Mozilla/5.0");

            if (conn.getResponseCode() != 200) {
                JOptionPane.showMessageDialog(null, "Pokémon no encontrado (Error 404)");
                return null;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Convertir JSON a Objeto Pokemon usando Gson
            Gson gson = new Gson();
            Pokemon pokemon = gson.fromJson(response.toString(), Pokemon.class);
            
            return pokemon;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
            return null;
        }
    }
}