package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class AguaDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/telhadoverde";
    private static final String USER = "root";
    private static final String PASSWORD = "170399Ma";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // carrega driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static void inserir(double captada, double irrigacao, double reservatorio2, double economizada) {
        String sql = "INSERT INTO agua (captada, irrigacao, reservatorio2, economizada, data_registro) VALUES (?, ?, ?, ?, ?)";
        Timestamp dataRegistro = new Timestamp(System.currentTimeMillis());

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, captada);
            stmt.setDouble(2, irrigacao);
            stmt.setDouble(3, reservatorio2);
            stmt.setDouble(4, economizada);
            stmt.setTimestamp(5, dataRegistro);

            stmt.executeUpdate();
            System.out.println("Dados inseridos com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void ins(double d, double d0, double d1, double d2) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}