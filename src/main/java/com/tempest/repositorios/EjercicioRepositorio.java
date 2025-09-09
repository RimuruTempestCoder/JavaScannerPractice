package com.tempest.repositorios;

import com.tempest.modelos.Ejercicio;
import java.util.ArrayList;
import java.util.List;

public class EjercicioRepositorio {
    //Aqui tenemos la lista de ejercicios creada
    private List<Ejercicio> ejercicios = new ArrayList<>();

    //Clase para crear ejercicios, te pide un objeto tipo ejercicio (Esta en la clase Ejercicio.java)
    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
    }

    //Clase para eliminar ejercicios, te pide u numero que es el index en el arraylist para removerlo directamente
    public void eliminarEjercicio(int index) {
        if (index >= 0 && index < ejercicios.size()) {
            ejercicios.remove(index);
        }
    }

    //Similar al de eliminacion solo que te devuelve un ejercicio y pues no lo elimina como tal (evidentemente)
    public Ejercicio obtenerEjercicio(int index) {
        if (index >= 0 && index < ejercicios.size()) {
            return ejercicios.get(index);
        }
        return null;
    }
    //Pues te manda la lista en vez de solo un ejercicio
    public List<Ejercicio> obtenerTodos() {
        return ejercicios;
    }
}
