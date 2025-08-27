/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kasir;

import java.sql.Connection;

/**
 *
 * @author user
 */
public class TestKoneksi {

    public static void main(String[] args) {
        try {
            Connection conn = Koneksi.getKoneksi();
            if (conn != null) {
                System.out.println("✅ Koneksi ke database berhasil!");
            }
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

    