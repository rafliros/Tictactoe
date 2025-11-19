package com.tictactoe.tictaclare;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class HistoryManager {
    public static void saveMatch(String playerX, String playerO, String winner) {
        String query = "INSERT INTO history (player_x, player_o, winner) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, playerX);
            pstmt.setString(2, playerO);
            pstmt.setString(3, winner);
            pstmt.executeUpdate();
            System.out.println("Match history saved: Winner - " + winner);
        } catch (Exception e) {
            System.err.println("Error saving match history: " + e.getMessage());
        }
    }
}


