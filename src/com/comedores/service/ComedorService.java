package com.comedores.service;

import com.comedores.model.Beneficiario;
import com.comedores.model.Insumo;
import com.comedores.model.Reserva;
import com.comedores.storage.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ComedorService {

    private Path base = Paths.get(System.getProperty("user.home"), "comedores_data");
    private Path beneficiariosFile = base.resolve("beneficiarios.csv");
    private Path insumosFile = base.resolve("insumos.csv");
    private Path reservasFile = base.resolve("reservas.csv");

    public ComedorService(){ 
        // ensure dir
        try{ java.nio.file.Files.createDirectories(base); }catch(Exception e){}
    }

    // Beneficiarios
    public List<Beneficiario> listarBeneficiarios(){
        List<String> lines = FileUtil.readAllLines(beneficiariosFile);
        List<Beneficiario> out = new ArrayList<>();
        for(String l: lines){
            Beneficiario b = Beneficiario.fromCsv(l);
            if(b!=null) out.add(b);
        }
        return out;
    }

    public void agregarBeneficiario(Beneficiario b){
        List<Beneficiario> existing = listarBeneficiarios();
        for(Beneficiario ex: existing){
            if(ex.getDni().equals(b.getDni())) throw new RuntimeException("Beneficiario ya existe");
        }
        FileUtil.appendLine(beneficiariosFile, b.toCsv());
    }

    // Insumos
    public List<Insumo> listarInsumos(){
        List<String> lines = FileUtil.readAllLines(insumosFile);
        List<Insumo> out = new ArrayList<>();
        for(String l: lines){
            Insumo i = Insumo.fromCsv(l);
            if(i!=null) out.add(i);
        }
        return out;
    }

    public void agregarInsumo(Insumo i){
        List<Insumo> existing = listarInsumos();
        for(Insumo ex: existing){
            if(ex.getNombre().equalsIgnoreCase(i.getNombre())){
                ex.setStock(ex.getStock() + i.getStock());
                // rewrite all
                saveInsumos(existing);
                return;
            }
        }
        FileUtil.appendLine(insumosFile, i.toCsv());
    }

    private void saveInsumos(List<Insumo> list){
        List<String> lines = new ArrayList<>();
        for(Insumo i: list) lines.add(i.toCsv());
        FileUtil.writeAllLines(insumosFile, lines);
    }

    public List<Reserva> listarReservas(){
        List<String> lines = FileUtil.readAllLines(reservasFile);
        List<Reserva> out = new ArrayList<>();
        for(String l: lines){
            Reserva r = Reserva.fromCsv(l);
            if(r!=null) out.add(r);
        }
        return out;
    }

    public void agregarReserva(Reserva r){
        // verificar cruce: no permitir misma persona misma fecha
        List<Reserva> existing = listarReservas();
        int totalRaciones = 0;
        for(Reserva ex: existing){
            if(ex.getFecha().equals(r.getFecha()) && ex.getComedor().equals(r.getComedor())){
                totalRaciones += ex.getRaciones();
            }
            if(ex.getDniBeneficiario().equals(r.getDniBeneficiario()) && ex.getFecha().equals(r.getFecha())){
                throw new RuntimeException("Ya existe una reserva para ese beneficiario en esa fecha");
            }
        }
        // capacidad simple: 100 raciones por comedor
        if(totalRaciones + r.getRaciones() > 100) throw new RuntimeException("Capacidad del comedor excedida para esa fecha");
        FileUtil.appendLine(reservasFile, r.toCsv());
    }
}
