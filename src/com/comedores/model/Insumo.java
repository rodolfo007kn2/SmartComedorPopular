package com.comedores.model;

public class Insumo {
    private String nombre;
    private int stock;

    public Insumo(String nombre, int stock){
        this.nombre = nombre;
        this.stock = stock;
    }
    public String getNombre(){ return nombre; }
    public int getStock(){ return stock; }
    public void setStock(int stock){ this.stock = stock; }

    @Override
    public String toString(){
        return nombre + " (stock: "+stock+")";
    }

    public String toCsv(){ return nombre + "," + stock; }

    public static Insumo fromCsv(String line){
        String[] p=line.split(",",2);
        if(p.length<2) return null;
        try{
            return new Insumo(p[0], Integer.parseInt(p[1]));
        }catch(Exception e){ return null;}
    }
}
