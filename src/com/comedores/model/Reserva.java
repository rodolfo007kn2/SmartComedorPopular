package com.comedores.model;

public class Reserva {
    private String dniBeneficiario;
    private String fecha; // simple yyyy-mm-dd
    private String comedor;
    private int raciones;

    public Reserva(String dniBeneficiario, String fecha, String comedor, int raciones){
        this.dniBeneficiario=dniBeneficiario;
        this.fecha=fecha;
        this.comedor=comedor;
        this.raciones=raciones;
    }
    public String getDniBeneficiario(){ return dniBeneficiario; }
    public String getFecha(){ return fecha; }
    public String getComedor(){ return comedor; }
    public int getRaciones(){ return raciones; }

    public String toCsv(){ return dniBeneficiario + "," + fecha + "," + comedor + "," + raciones; }
    public static Reserva fromCsv(String line){
        String[] p=line.split(",",4);
        if(p.length<4) return null;
        try{
            return new Reserva(p[0], p[1], p[2], Integer.parseInt(p[3]));
        }catch(Exception e){ return null; }
    }
}
