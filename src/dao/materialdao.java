package dao;

import util.conexion;
import modelo.material;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;

public class materialdao {

    public int insertarMaterial(material m, String tipo) {

        String sql = "INSERT INTO material (codigo, titulo, tipo, unidades_disponibles) VALUES (?, ?, ?, ?)";

        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getTitulo());
            ps.setString(3, tipo); // LIBRO, CD, etc.
            ps.setInt(4, m.getUnidades());

            ps.executeUpdate();

            // Se busca el autoID
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                logger.info("Material insertado con ID: " + id);
                return id;
            }

        } catch (Exception e) {
            logger.info("Error al insertar: " + e.getMessage());
        }

        return -1;
    }

    public List<String> listarMateriales() {

        List<String> lista = new ArrayList<>();

        String sql = "SELECT * FROM material";

        try (Connection con = conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String data = rs.getString("codigo") + " - " +
                        rs.getString("titulo") + " - " +
                        rs.getString("tipo");

                lista.add(data);
            }

        } catch (Exception e) {
            logger.info("Error al listar: " + e.getMessage());
        }

        return lista;
    }

    private static final Logger logger = LogManager.getLogger(materialdao.class);
}