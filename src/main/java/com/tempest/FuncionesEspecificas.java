package com.tempest;
import java.util.Scanner;
public class FuncionesEspecificas {
    Scanner lector = new Scanner(System.in);
    //Funcion de lectura de numeros que intenta evitar que el usuario se pase de listo
    public int leerNumero(int opciones){
        int numero = 0;
        try {
            System.out.print("--> ");
            numero = lector.nextInt();
        } catch (Exception e) {
            System.out.println("Hubo un error con el numero ingresado intente denuevo");
        }
        if (numero > opciones) {
            System.out.println("No existen tantas opciones en este menu");
            numero = 0;
        }
        
        return numero;
    }
}
