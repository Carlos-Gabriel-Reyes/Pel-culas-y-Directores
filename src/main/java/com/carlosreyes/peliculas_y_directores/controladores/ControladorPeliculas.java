package com.carlosreyes.peliculas_y_directores.controladores;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ControladorPeliculas {

    private static final HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    static {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzan", "Kevin Lima");
        listaPeliculas.put("Mulan", "Tony Bancroft");
        listaPeliculas.put("Hercules", "Ron Clements");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }


    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas() {
        StringBuilder resultado = new StringBuilder("Películas disponibles:\n");
        listaPeliculas.forEach((titulo, director) ->
            resultado.append("- ").append(titulo).append(" (").append(director).append(")\n")
        );
        return resultado.toString();
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        if (listaPeliculas.containsKey(nombre)) {
            return "Película: " + nombre + "\nDirector: " + listaPeliculas.get(nombre);
        } else {
            return "La película no se encuentra en nuestra lista";
        }
    }


    @GetMapping("/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        List<String> peliculasDelDirector = new ArrayList<>();

        listaPeliculas.forEach((titulo, director) -> {
            if (director.equalsIgnoreCase(nombre)) {
                peliculasDelDirector.add(titulo);
            }
        });

        if (peliculasDelDirector.isEmpty()) {
            return "No contamos con películas con ese director en nuestra lista";
        } else {
            StringBuilder resultado = new StringBuilder("Películas dirigidas por " + nombre + ":\n");
            peliculasDelDirector.forEach(titulo -> resultado.append("- ").append(titulo).append("\n"));
            return resultado.toString();
        }
    }
}
