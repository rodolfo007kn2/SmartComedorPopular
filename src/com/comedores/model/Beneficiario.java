package com.comedores.model;

public class Beneficiario {
    private String dni;
    private String nombre;

    public Beneficiario(String dni, String nombre){
        this.dni = dni;
        this.nombre = nombre;
    }
    public String getDni(){ return dni; }
    public String getNombre(){ return nombre; }

    @Override
    public String toString(){
        return nombre + " (" + dni + ")";
    }

    public String toCsv(){
        return dni + "," + nombre;
    }

    public static Beneficiario fromCsv(String line){
        String[] parts = line.split(",",2);
        if(parts.length<2) return null;
        return new Beneficiario(parts[0], parts[1]);
    }
}
