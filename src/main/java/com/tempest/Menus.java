package com.tempest;

import java.util.List;
import java.util.Scanner;

import com.tempest.modelos.Ejercicio;
import com.tempest.modelos.ParteCuerpo;
import com.tempest.repositorios.EjercicioRepositorio;
import com.tempest.servicios.Inicializador;

public class Menus {
    private Scanner lector = new Scanner(System.in);
    //Intente ponerlo en clases pero aun soy inexperto
    private FuncionesEspecificas func = new FuncionesEspecificas();
    private EjercicioRepositorio repo = new EjercicioRepositorio(); 

    public Menus() {
        // Aqui se inicializan algunos ejercicios
        Inicializador.inicializar(repo);
    }

    public void MainMenu() {
        int numero = 0;
        System.out.println("---Bienvenido a tu aplicación de ejercicios---");

        //Este do while es para repetir la pregunta cuanto sea necesario
        do {
            System.out.println("\n¿Qué desea hacer el día de hoy?");
            System.out.println("1. Consultar ejercicios");
            System.out.println("2. Crear un nuevo ejercicio");
            System.out.println("3. Salir");

            //Esta funcion leer numero la cree para que esten un poco mas seguras las lecturas de usuario
            numero = func.leerNumero(3);

            switch (numero) {
                case 1:
                    menuConsultas();
                    break;
                case 2:
                    menuCreacion();
                    break;
                case 3:
                    System.out.println("----Hasta luego----");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (numero != 3);
    }

    public void menuConsultas() {
        //Tenemos una lista de ejercicios en el repo (esta en la clase EjerciciosRepositorio)
        List<Ejercicio> ejercicios = repo.obtenerTodos();
        //Primero checa que no este vacio pq sino que vas a consultar
        if (ejercicios.isEmpty()) {
            System.out.println("No hay ejercicios disponibles.");
            return;
        }
        System.out.println("----Consulta de ejercicios----");
        //Va imprimiendo los ejercicios con un for
        for (int i = 0; i < ejercicios.size(); i++) {
            System.out.println((i + 1) + ". " + ejercicios.get(i).getNombre());
        }
        System.out.println((ejercicios.size() + 1) + ". Atrás");

        int numero = func.leerNumero(ejercicios.size() + 1);

        if (numero == ejercicios.size() + 1) {
            return; 
        }
        //Pq mandamos -1, simplemente porque no quiero mandar por ejemplo un 1 cuando es el 0
        menuEjercicio(numero - 1); 
    }

    public void menuEjercicio(int index) {
        //Ya sabes, clase repo donde hay una funcion para obtener los ejercicios que te pide un numero
        Ejercicio ejercicio = repo.obtenerEjercicio(index);
        if (ejercicio == null) {
            System.out.println("Ejercicio no encontrado.");
            return;
        }

        int numero = 0;
        do {
            System.out.println("\n----Menú de " + ejercicio.getNombre() + "----");
            System.out.println("Series: " + ejercicio.getSeries());
            System.out.println("Repeticiones: " + ejercicio.getRepeticiones());
            System.out.println("Partes del cuerpo: " + ejercicio.getPartesCuerpo());
            System.out.println("Descripción: " + ejercicio.getDescripcion());
            System.out.println("1. Modificar");
            System.out.println("2. Eliminar");
            System.out.println("3. Atrás");

            numero = func.leerNumero(3);

            switch (numero) {
                case 1:
                    menuModificarEjercicio(ejercicio);
                    break;

                case 2:
                    repo.eliminarEjercicio(index);
                    System.out.println("Ejercicio eliminado.");
                    numero = 3; 
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (numero != 3);
    }

    public void menuCreacion() {
        //Las nextLines son para borrar el buffer, me lo dijeron en la uni no se si es canon
        System.out.println("----Creación de nuevo ejercicio----");
        System.out.print("Nombre del ejercicio: ");
        String nombre = lector.nextLine();

        System.out.print("Número de series: ");
        int series = lector.nextInt();
        lector.nextLine(); 

        System.out.print("Número de repeticiones: ");
        int repeticiones = lector.nextInt();
        lector.nextLine();

        System.out.print("Descripción: ");
        String descripcion = lector.nextLine();

        //En vez de pedirle al usuario un string le pido mas algo estandarizado para evitar errores
        System.out.println("Parte del cuerpo (1. Pecho, 2. Espalda, 3. Piernas, 4. Hombros, 5. Tríceps, 6. Bíceps, 7. Abdomen):");
        int parte = func.leerNumero(7);

        Ejercicio nuevo = new Ejercicio(
            nombre,
            series,
            repeticiones,
            List.of(ParteCuerpo.values()[parte - 1]), 
            descripcion
        );
        //Agregamos el ejercicio al repo
        repo.agregarEjercicio(nuevo);
        System.out.println("Ejercicio agregado correctamente.");
    }
    //Esta es la funcion para modifica, esta muy relacionada con la clase ejercicio (Ejercicio.java)
    private void menuModificarEjercicio(Ejercicio ejercicio) {
        int opcionMod = 0;
        do {
            //Opte por preguntar directamente que quieres modificar
            System.out.println("\n--- ¿Qué quieres modificar de " + ejercicio.getNombre() + "? ---");
            System.out.println("1. Nombre");
            System.out.println("2. Series");
            System.out.println("3. Repeticiones");
            System.out.println("4. Descripción");
            System.out.println("5. Parte del cuerpo");
            System.out.println("6. Cancelar");

            opcionMod = func.leerNumero(6);
            //Utilizamos en practicamente cada uno los setters de ejercicios
            switch (opcionMod) {
                case 1:
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = lector.nextLine();
                    ejercicio.setNombre(nuevoNombre);
                    System.out.println("Nombre actualizado.");
                    break;
                case 2:
                    System.out.print("Nuevas series: ");
                    int nuevasSeries = lector.nextInt();
                    lector.nextLine(); 
                    ejercicio.setSeries(nuevasSeries);
                    System.out.println("Series actualizadas.");
                    break;
                case 3:
                    System.out.print("Nuevas repeticiones: ");
                    int nuevasReps = lector.nextInt();
                    lector.nextLine();
                    ejercicio.setRepeticiones(nuevasReps);
                    System.out.println("Repeticiones actualizadas.");
                    break;
                case 4:
                    System.out.print("Nueva descripción: ");
                    String nuevaDesc = lector.nextLine();
                    ejercicio.setDescripcion(nuevaDesc);
                    System.out.println("Descripción actualizada.");
                    break;
                case 5:
                //Decimos los numeros de las partes del cuerpo porque ya estan estandarizados
                    System.out.println("Nueva parte del cuerpo (1. Pecho, 2. Espalda, 3. Piernas, 4. Hombros, 5. Tríceps, 6. Bíceps, 7. Abdomen):");
                    int parte = func.leerNumero(7);
                    ejercicio.setPartesCuerpo(List.of(ParteCuerpo.values()[parte - 1]));
                    System.out.println("Parte del cuerpo actualizada.");
                    break;
                case 6:
                    System.out.println("Modificación cancelada.");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcionMod != 6);
    }

}
