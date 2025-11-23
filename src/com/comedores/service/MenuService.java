package com.comedores.service;

import com.comedores.model.MenuSemanal;
import com.comedores.storage.FileUtil;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private Path base = Paths.get(System.getProperty("user.home"), "comedores_data");
    private Path menusFile = base.resolve("menus.json");

    public MenuService(){ try{ java.nio.file.Files.createDirectories(base);}catch(Exception e){} }

    public void guardarMenu(MenuSemanal m){
        // simple: one menu per file (append)
        FileUtil.appendLine(menusFile, m.toJson());
    }

    public List<MenuSemanal> listarMenus(){
        List<String> lines = FileUtil.readAllLines(menusFile);
        List<MenuSemanal> out = new ArrayList<>();
        for(String l: lines){
            MenuSemanal m = MenuSemanal.fromJson(l);
            if(m!=null) out.add(m);
        }
        return out;
    }
}
