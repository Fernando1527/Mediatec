package vista;

import dao.materialdao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaLista extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    public VentanaLista() {

        setTitle("Mediateca");
        setSize(650, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Dark
        getContentPane().setBackground(new Color(30, 30, 30));

        // title
        JLabel titulo = new JLabel("Sistema de Mediateca");
        titulo.setBounds(20, 10, 300, 30);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(titulo);

        // add button
        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(20, 50, 120, 35);
        estiloBoton(btnAgregar, new Color(0, 123, 255));
        add(btnAgregar);

        btnAgregar.addActionListener(e -> new VentanaAgregar());

        // updt butt
        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(160, 50, 140, 35);
        estiloBoton(btnActualizar, new Color(40, 167, 69));
        add(btnActualizar);

        btnActualizar.addActionListener(e -> {
            modelo.setRowCount(0);
            cargarDatos();
        });

        // table
        modelo = new DefaultTableModel();
        modelo.addColumn("Código");
        modelo.addColumn("Título");
        modelo.addColumn("Tipo");

        tabla = new JTable(modelo);

        // tale stle
        tabla.setBackground(new Color(45, 45, 45));
        tabla.setForeground(Color.WHITE);
        tabla.setGridColor(Color.GRAY);
        tabla.setRowHeight(25);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        tabla.getTableHeader().setBackground(new Color(60, 60, 60));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 100, 600, 280);
        add(scroll);

        cargarDatos();

        setVisible(true);
    }

    private void cargarDatos() {
        materialdao dao = new materialdao();
        List<String> lista = dao.listarMateriales();

        for (String m : lista) {
            String[] datos = m.split(" - ");
            modelo.addRow(datos);
        }
    }

    // new bttn
    private void estiloBoton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}