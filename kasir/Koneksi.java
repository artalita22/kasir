/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasir;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author user
 */
public class Koneksi {
    private static Connection koneksi;
    
    public static Connection getKoneksi() throws SQLException {
        if (koneksi == null || koneksi.isClosed()) {
            try {
                String url = "jdbc:postgresql://localhost:5432/dbRestoran";
                String user = "postgres";      // ganti sesuai user PostgreSQL
                String password = "12345678";  // ganti sesuai password PostgreSQL
                koneksi = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Koneksi PostgreSQL Berhasil!");
            } catch (SQLException e) {
                System.out.println("❌ Koneksi Gagal: " + e.getMessage());
                throw e;
            }
        }
        return koneksi;
    }

    static Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
