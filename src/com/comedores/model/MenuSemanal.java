package com.comedores.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * MenuSemanal simple: mapping day -> plato principal (string)
 */
public class MenuSemanal {
    private String comedor;
    private Map<String, String> platos = new LinkedHashMap<>();

    public MenuSemanal(){}

    public MenuSemanal(String comedor){
        this.comedor = comedor;
        platos.put("Lunes", "");
        platos.put("Martes", "");
        platos.put("Miercoles", "");
        platos.put("Jueves", "");
        platos.put("Viernes", "");
        platos.put("Sabado", "");
        platos.put("Domingo", "");
    }

    public String getComedor(){ return comedor; }
    public void setComedor(String c){ this.comedor = c; }

    public Map<String,String> getPlatos(){ return platos; }

    public void setPlato(String dia, String plato){ platos.put(dia, plato); }

    public String toJson(){
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"comedor\":\"").append(escape(comedor)).append("\",");
        sb.append("\"platos\":{");
        boolean first=true;
        for(Map.Entry<String,String> e: platos.entrySet()){
            if(!first) sb.append(",");
            sb.append("\"").append(escape(e.getKey())).append("\":\"").append(escape(e.getValue())).append("\"");
            first=false;
        }
        sb.append("}");
        sb.append("}");
        return sb.toString();
    }

    public static MenuSemanal fromJson(String json){
        if(json == null) return null;
        try{
            String c = getBetween(json, "\"comedor\":\"", "\"");
            MenuSemanal m = new MenuSemanal();
            if(c != null) m.setComedor(unescape(c));
            // Extraer cada día (si no existe, se deja vacío)
            String[] dias = new String[]{"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
            for(String dia : dias){
                String key = "\"" + dia + "\":\"";
                String val = getBetween(json, key, "\"");
                if(val != null){
                    m.setPlato(dia, unescape(val));
                } else {
                    // si no existe, asegurar que la clave esté presente con cadena vacía
                    if(m.getPlatos().containsKey(dia) == false) m.getPlatos().put(dia, "");
                }
            }
            return m;
        }catch(Exception e){
            // en caso de error de parseo, retornar null para ignorar la línea
            return null;
        }
    }

    private static String getBetween(String s, String a, String b){
        int i = s.indexOf(a); if(i<0) return null;
        int j = s.indexOf(b, i + a.length()); if(j<0) return null;
        return s.substring(i + a.length(), j);
    }
    private static String escape(String s){
        if(s == null) return "";
        // Importante: primero escapamos la barra, luego comillas
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String unescape(String s){
        if(s == null) return "";
        // Revertimos comillas escapadas y barras
        return s.replace("\\\"", "\"").replace("\\\\", "\\");
    }
}
