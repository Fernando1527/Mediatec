import dao.materialdao;
import dao.librodao;
import modelo.libro;

public class TestDAO {

    public static void main(String[] args) {

        materialdao materialDAO = new materialdao();
        librodao libroDAO = new librodao();

        libro libro = new libro(
                "LIB00002",
                "POO en Java",
                10,
                "McGraw Hill",
                "Autor Y",
                300,
                "987654",
                2022
        );

        // 1. Insertar en material
        int id = materialDAO.insertarMaterial(libro, "LIBRO");

        // 2. Insertar en libro
        if (id != -1) {
            libroDAO.insertarLibro(id, libro);
        }
        System.out.println("\n--- LISTA DE MATERIALES ---");

        for (String m : materialDAO.listarMateriales()) {
            System.out.println(m);
        }
    }
}