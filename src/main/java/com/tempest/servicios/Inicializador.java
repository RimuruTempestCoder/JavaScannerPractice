package com.tempest.servicios;

import com.tempest.modelos.Ejercicio;
import com.tempest.modelos.ParteCuerpo;
import com.tempest.repositorios.EjercicioRepositorio;
import java.util.Arrays;

public class Inicializador {
    //Inicializamos 3 ejercicios para que la simulacion de crud no este tan vacia lol
    public static void inicializar(EjercicioRepositorio repo) {
        repo.agregarEjercicio(new Ejercicio(
            "Press de banca", 3, 10,
            Arrays.asList(ParteCuerpo.PECHO, ParteCuerpo.TRICEPS, ParteCuerpo.HOMBROS),
            "Ejercicio de empuje para pectorales"
        ));

        repo.agregarEjercicio(new Ejercicio(
            "Sentadillas", 4, 12,
            Arrays.asList(ParteCuerpo.PIERNAS, ParteCuerpo.ABDOMEN),
            "Ejercicio básico de piernas y core"
        ));

        repo.agregarEjercicio(new Ejercicio(
            "Dominadas", 3, 8,
            Arrays.asList(ParteCuerpo.ESPALDA, ParteCuerpo.BICEPS),
            "Ejercicio de tracción con peso corporal"
        ));
    }
}
