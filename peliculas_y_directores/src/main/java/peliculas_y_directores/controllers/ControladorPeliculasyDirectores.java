package peliculas_y_directores.controllers;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControladorPeliculasyDirectores {
    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();
    
    public ControladorPeliculasyDirectores() {
	listaPeliculas.put("Winnie the Pooh", "Don Hall");	
	listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
	listaPeliculas.put("Tarzán", "Kevin Lima");		
	listaPeliculas.put("Mulán", "Barry Cook");
	listaPeliculas.put("Oliver", "Kevin Lima");	
	listaPeliculas.put("Big Hero 6", "Don Hall");	
}

//Metodo para obtener todas las peliculas con sus directores
    @GetMapping("/peliculas")
    public HashMap<String, String> obtenerPeliculasYDirectores() {
    return listaPeliculas;
    }

//Metodo para obtener todas las peliculas
    @GetMapping("/peliculas/{nombre}")
public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
    String director = listaPeliculas.get(nombre);
    if (director == null) {
        return "La película no se encuentra en nuestra lista.";
    }
    return "Película: " + nombre + " - Director: " + director;
}


//Metodo para obtener el director de una pelicula
    @GetMapping("/peliculas/director/{nombre}")
public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
    java.util.List<String> peliculas = new java.util.ArrayList<>();
    for (java.util.Map.Entry<String, String> entry : listaPeliculas.entrySet()) {
        if (entry.getValue().equalsIgnoreCase(nombre)) {
            peliculas.add(entry.getKey());
        }
    } if (peliculas.isEmpty()) {
        return "No contamos con películas con ese director en nuestra lista.";
    }
    return "Películas dirigidas por " + nombre + ": " + peliculas.toString();
}

}
