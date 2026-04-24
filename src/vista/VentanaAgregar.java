package vista;

import dao.materialdao;
import dao.librodao;
import modelo.libro;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.awt.*;

public class VentanaAgregar extends JFrame {

    private static final Logger log = LogManager.getLogger(VentanaAgregar.class);
    private JTextField txtCodigo, txtTitulo, txtUnidades, txtAutor;

    public VentanaAgregar() {

        setTitle("Agregar Libro");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(30, 30, 30));

        JLabel titulo = new JLabel("Agregar Libro");
        titulo.setBounds(120, 10, 200, 30);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(titulo);

        JLabel lblCodigo = crearLabel("Código:", 20, 60);
        add(lblCodigo);

        txtCodigo = crearCampo(140, 60);
        add(txtCodigo);

        JLabel lblTitulo = crearLabel("Título:", 20, 100);
        add(lblTitulo);

        txtTitulo = crearCampo(140, 100);
        add(txtTitulo);

        JLabel lblUnidades = crearLabel("Unidades:", 20, 140);
        add(lblUnidades);

        txtUnidades = crearCampo(140, 140);
        add(txtUnidades);

        JLabel lblAutor = crearLabel("Autor:", 20, 180);
        add(lblAutor);

        txtAutor = crearCampo(140, 180);
        add(txtAutor);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(120, 230, 140, 35);
        estiloBoton(btnGuardar, new Color(0, 123, 255));
        add(btnGuardar);

        btnGuardar.addActionListener(e -> guardarLibro());

        setVisible(true);
    }

    private void guardarLibro() {
        try {
            String codigo = txtCodigo.getText();
            String titulo = txtTitulo.getText();
            int unidades = Integer.parseInt(txtUnidades.getText());
            String autor = txtAutor.getText();

            libro libro = new libro(
                    codigo, titulo, unidades,
                    "Editorial X",
                    autor,
                    100,
                    "0000",
                    2024
            );

            materialdao materialDAO = new materialdao();
            librodao libroDAO = new librodao();

            int id = materialDAO.insertarMaterial(libro, "LIBRO");

            if (id != -1) {
                libroDAO.insertarLibro(id, libro);
                JOptionPane.showMessageDialog(this, "Guardado correctamente");

                limpiarCampos(); // 🔥 limpia campos
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtUnidades.setText("");
        txtAutor.setText("");
    }

    private JLabel crearLabel(String texto, int x, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(x, y, 120, 25);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return lbl;
    }

    private JTextField crearCampo(int x, int y) {
        JTextField txt = new JTextField();
        txt.setBounds(x, y, 200, 25);
        txt.setBackground(new Color(45, 45, 45));
        txt.setForeground(Color.WHITE);
        txt.setCaretColor(Color.WHITE);
        txt.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        return txt;
    }

    private void estiloBoton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}