package com.tictactoe.tictaclare;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PlayerManager {
    public static void insertPlayerIfNotExists(String playerName) {
        String checkQuery = "SELECT COUNT(*) FROM player WHERE name = ?";
        String insertQuery = "INSERT INTO player (name) VALUES (?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
             PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
            
            // Periksa apakah pemain sudah ada
            checkStmt.setString(1, playerName);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) == 0) {
                // Jika tidak ada, tambahkan pemain
                insertStmt.setString(1, playerName);
                insertStmt.executeUpdate();
                System.out.println("Pemain " + playerName + " berhasil ditambahkan.");
            }
        } catch (Exception e) {
            System.err.println("Error handling player: " + e.getMessage());
        }
    }
}
