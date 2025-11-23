package com.comedores.ui;

import com.comedores.model.Beneficiario;
import com.comedores.model.Insumo;
import com.comedores.model.Reserva;
import com.comedores.service.ComedorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private ComedorService service = new ComedorService();

    // components
    private DefaultTableModel modelBenef;
    private DefaultTableModel modelInsumo;
    private DefaultTableModel modelReserva;

    public MainFrame(){
        super("SmartComedor - Gestión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000,640);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        // Beneficiarios tab
        JPanel pBenef = new JPanel(new BorderLayout());
        modelBenef = new DefaultTableModel(new String[]{"DNI","Nombre"},0);
        JTable tBenef = new JTable(modelBenef);
        pBenef.add(new JScrollPane(tBenef), BorderLayout.CENTER);
        pBenef.add(buildBenefForm(), BorderLayout.NORTH);
        tabs.addTab("Beneficiarios", pBenef);

        // Insumos tab
        JPanel pIns = new JPanel(new BorderLayout());
        modelInsumo = new DefaultTableModel(new String[]{"Nombre","Stock"},0);
        JTable tIns = new JTable(modelInsumo);
        pIns.add(new JScrollPane(tIns), BorderLayout.CENTER);
        pIns.add(buildInsumoForm(), BorderLayout.NORTH);
        tabs.addTab("Insumos", pIns);

        // Reservas tab
        JPanel pRes = new JPanel(new BorderLayout());
        modelReserva = new DefaultTableModel(new String[]{"DNI","Fecha","Comedor","Raciones"},0);
        JTable tRes = new JTable(modelReserva);
        pRes.add(new JScrollPane(tRes), BorderLayout.CENTER);
        pRes.add(buildReservaForm(), BorderLayout.NORTH);
        tabs.addTab("Reservas", pRes);

        MenuPanel menuPanel = new MenuPanel();
        tabs.addTab("Menús", menuPanel);

        add(tabs, BorderLayout.CENTER);

        refreshAll();
    }

    private JPanel buildBenefForm(){
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtDni = new JTextField(10);
        JTextField txtNombre = new JTextField(20);
        JButton btn = new JButton("Agregar Beneficiario");
        btn.addActionListener(e->{
            try{
                service.agregarBeneficiario(new Beneficiario(txtDni.getText().trim(), txtNombre.getText().trim()));
                refreshBenef();
                JOptionPane.showMessageDialog(this, "Beneficiario agregado");
                txtDni.setText(""); txtNombre.setText("");
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
            }
        });
        p.add(new JLabel("DNI:")); p.add(txtDni);
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(btn);
        return p;
    }

    private JPanel buildInsumoForm(){
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtNombre = new JTextField(15);
        JTextField txtStock = new JTextField(5);
        JButton btn = new JButton("Agregar Insumo");
        btn.addActionListener(e->{
            try{
                String n=txtNombre.getText().trim();
                int s=Integer.parseInt(txtStock.getText().trim());
                service.agregarInsumo(new Insumo(n,s));
                refreshInsumo();
                JOptionPane.showMessageDialog(this, "Insumo agregado/actualizado");
                txtNombre.setText(""); txtStock.setText("");
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
            }
        });
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(new JLabel("Stock:")); p.add(txtStock);
        p.add(btn);
        return p;
    }

    private JPanel buildReservaForm(){
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtDni = new JTextField(10);
        JTextField txtFecha = new JTextField(10);
        JTextField txtComedor = new JTextField(10);
        JTextField txtRaciones = new JTextField(4);
        JButton btn = new JButton("Reservar ración");
        btn.addActionListener(e->{
            try{
                Reserva r = new Reserva(txtDni.getText().trim(), txtFecha.getText().trim(), txtComedor.getText().trim(), Integer.parseInt(txtRaciones.getText().trim()));
                service.agregarReserva(r);
                refreshReserva();
                JOptionPane.showMessageDialog(this, "Reserva registrada");
                txtDni.setText(""); txtFecha.setText(""); txtComedor.setText(""); txtRaciones.setText("");
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage());
            }
        });
        p.add(new JLabel("DNI:")); p.add(txtDni);
        p.add(new JLabel("Fecha (YYYY-MM-DD):")); p.add(txtFecha);
        p.add(new JLabel("Comedor:")); p.add(txtComedor);
        p.add(new JLabel("Raciones:")); p.add(txtRaciones);
        p.add(btn);
        return p;
    }

    private void refreshBenef(){
        modelBenef.setRowCount(0);
        List<Beneficiario> list = service.listarBeneficiarios();
        for(Beneficiario b: list) modelBenef.addRow(new Object[]{b.getDni(), b.getNombre()});
    }
    private void refreshInsumo(){
        modelInsumo.setRowCount(0);
        List<Insumo> list = service.listarInsumos();
        for(Insumo i: list) modelInsumo.addRow(new Object[]{i.getNombre(), i.getStock()});
    }
    private void refreshReserva(){
        modelReserva.setRowCount(0);
        List<Reserva> list = service.listarReservas();
        for(Reserva r: list) modelReserva.addRow(new Object[]{r.getDniBeneficiario(), r.getFecha(), r.getComedor(), r.getRaciones()});
    }
    private void refreshAll(){
        refreshBenef(); refreshInsumo(); refreshReserva();
    }

    public static void showGUI(){
        SwingUtilities.invokeLater(()->{
            MainFrame f = new MainFrame();
            f.setVisible(true);
        });
    }
}
