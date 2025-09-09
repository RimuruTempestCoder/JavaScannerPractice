package com.tempest.modelos;

import java.util.ArrayList;
import java.util.List;

public class Ejercicio {
    private String nombre;
    private int series;
    private int repeticiones;
    private List<ParteCuerpo> partesCuerpo = new ArrayList<>();
    private String descripcion;

    //Constructor de la clase
    public Ejercicio(String nombre, int series, int repeticiones, List<ParteCuerpo> partesCuerpo, String descripcion){
        this.nombre = nombre;
        this.series = series;
        this.repeticiones = repeticiones;
        this.partesCuerpo = (partesCuerpo != null) ? partesCuerpo : new ArrayList<>();
        this.descripcion = descripcion;
    }

    //Setters de los distintos valores
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setSeries(int series){
        this.series = series;
    }
    public void setRepeticiones(int repeticiones){
        this.repeticiones = repeticiones;
    }
    public void setPartesCuerpo(List<ParteCuerpo> partesCuerpo){
        this.partesCuerpo = partesCuerpo;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    //Getters de los distintos valores
    public String getNombre(){
        return nombre;
    }
    public int getSeries(){
        return series;
    }
    public int getRepeticiones(){
        return repeticiones;
    }
    public List<ParteCuerpo>  getPartesCuerpo(){
        return partesCuerpo;
    }
    public String getDescripcion(){
        return descripcion;
    }

    //Funcion para sobreescribir el to string para que lo imprima como quiero
    @Override
    public String toString() {
        return "Ejercicio{" +
                "nombre='" + nombre + '\'' +
                ", series=" + series +
                ", repeticiones=" + repeticiones +
                ", partesCuerpo=" + partesCuerpo +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}

