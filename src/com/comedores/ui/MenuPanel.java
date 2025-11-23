package com.comedores.ui;

import com.comedores.model.MenuSemanal;
import com.comedores.service.MenuService;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class MenuPanel extends JPanel {

    private MenuService service = new MenuService();
    private DefaultListModel<String> listModel = new DefaultListModel<>();
    private JList<String> list = new JList<>(listModel);

    public MenuPanel(){
        setLayout(new BorderLayout());
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtComedor = new JTextField(12);
        JButton btnNuevo = new JButton("Nuevo menú");
        JButton btnGuardar = new JButton("Guardar menú actual");
        top.add(new JLabel("Comedor:")); top.add(txtComedor); top.add(btnNuevo); top.add(btnGuardar);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(8,2,6,6));
        JTextField[] dias = new JTextField[7];
        String[] diasN = {"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
        for(int i=0;i<7;i++){
            center.add(new JLabel(diasN[i] + ":"));
            dias[i] = new JTextField(24);
            center.add(dias[i]);
        }
        add(center, BorderLayout.CENTER);

        add(new JScrollPane(list), BorderLayout.EAST);

        btnNuevo.addActionListener(e->{
            txtComedor.setText("Comedor-A");
            for(int i=0;i<7;i++) dias[i].setText("");
        });

        btnGuardar.addActionListener(e->{
            try{
                MenuSemanal m = new MenuSemanal(txtComedor.getText().trim());
                for(int i=0;i<7;i++) m.setPlato(diasN[i], dias[i].getText().trim());
                service.guardarMenu(m);
                refreshList();
                JOptionPane.showMessageDialog(this, "Menú guardado (JSON) en carpeta de datos");
            }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()); }
        });

        refreshList();
    }

    private void refreshList(){
        listModel.clear();
        List<MenuSemanal> menus = service.listarMenus();
        for(MenuSemanal m: menus){
            StringBuilder sb = new StringBuilder();
            sb.append(m.getComedor()).append(" - ");
            for(Map.Entry<String,String> e: m.getPlatos().entrySet()){
                sb.append(e.getKey().substring(0,3)).append(":").append(e.getValue()).append(" | ");
            }
            listModel.addElement(sb.toString());
        }
    }
}
