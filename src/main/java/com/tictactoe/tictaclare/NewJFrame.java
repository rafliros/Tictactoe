package com.tictactoe.tictaclare;

import javax.swing.*;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import com.tictactoe.tictaclare.PlayerManager;

public class NewJFrame extends javax.swing.JFrame {
    
    private String playerX = "Player X";
    private String playerO = "Player O";
    int turn = 2;
    int[] buttonused = new int[9];
    int[] pXwon = new int[9];
    int[] pOwon = new int[9];

    
    private void initializePlayers() {
        // Input untuk Player X
        playerX = JOptionPane.showInputDialog(this, "Masukkan nama Player X", "Input Player", JOptionPane.PLAIN_MESSAGE);
        if (playerX == null || playerX.trim().isEmpty()) {
            playerX = "Player X"; // Default nama jika kosong
        }
        PlayerManager.insertPlayerIfNotExists(playerX); // Masukkan ke database

        // Input untuk Player O
        playerO = JOptionPane.showInputDialog(this, "Masukkan nama Player O", "Input Player", JOptionPane.PLAIN_MESSAGE);
        if (playerO == null || playerO.trim().isEmpty()) {
            playerO = "Player O"; // Default nama jika kosong
        }
        PlayerManager.insertPlayerIfNotExists(playerO); // Masukkan ke database
    }

    // Tambahkan getter untuk nama pemain jika diperlukan
    public String getPlayerX() {
        return playerX;
    }

    public String getPlayerO() {
        return playerO;
    }

public NewJFrame() {
    initComponents(); 
    initializePlayers();
    
}



  
    int pXwon()
    {
        if(pXwon[0]==1 && pXwon[1]==1 && pXwon[2]==1)
        {
            return 1;
        }
        if (pXwon[3]==1 && pXwon[4]==1 && pXwon[5]==1)
        {
            return 1;
        }if (pXwon[6]==1 && pXwon[7]==1 && pXwon[8]==1)
        {
            return 1;
        }if (pXwon[0]==1 && pXwon[3]==1 && pXwon[6]==1)
        {
            return 1;
        }if (pXwon[1]==1 && pXwon[4]==1 && pXwon[7]==1)
        {
            return 1;
        }if (pXwon[2]==1 && pXwon[5]==1 && pXwon[8]==1)
        {
            return 1;
        }if (pXwon[2]==1 && pXwon[4]==1 && pXwon[6]==1)
        {
            return 1;
        }if (pXwon[0]==1 && pXwon[4]==1 && pXwon[8]==1)
        {
            return 1;
        }
        return 0;       
    }
    
    int pOwon()
    {
        if(pOwon[0]==1 && pOwon[1]==1 && pOwon[2]==1)
        {
            return 1;
        }
        if (pOwon[3]==1 && pOwon[4]==1 && pOwon[5]==1)
        {
            return 1;
        }if (pOwon[6]==1 && pOwon[7]==1 && pOwon[8]==1)
        {
            return 1;
        }if (pOwon[0]==1 && pOwon[3]==1 && pOwon[6]==1)
        {
            return 1;
        }if (pOwon[1]==1 && pOwon[4]==1 && pOwon[7]==1)
        {
            return 1;
        }if (pOwon[2]==1 && pOwon[5]==1 && pOwon[8]==1)
        {
            return 1;
        }if (pOwon[2]==1 && pOwon[4]==1 && pOwon[6]==1)
        {
            return 1;
        }if (pOwon[0]==1 && pOwon[4]==1 && pOwon[8]==1)
        {
            return 1;
        }
        return 0;       
    }
    
    private boolean isDraw() {
    for (int i = 0; i < 9; i++) {
        if (buttonused[i] == 0) {
            return false; // Masih ada tombol yang belum digunakan
        }
    }
    return true; // Semua tombol sudah digunakan
}
    
    
    
    private int checkWinner(int[] marks) {
    int[][] winConditions = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Horizontal
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Vertikal
        {0, 4, 8}, {2, 4, 6}            // Diagonal
    };

    for (int[] condition : winConditions) {
        if (marks[condition[0]] == 1 &&
            marks[condition[1]] == 1 &&
            marks[condition[2]] == 1) {
            return 1; // Kondisi menang ditemukan
        }
    }
    return 0; // Tidak ada pemenang
}


private void handleButtonAction(JButton button, int index) {
    if (buttonused[index] == 0) {
        if (turn % 2 == 0) {
            button.setText("X");
            pXwon[index] = 1;
        } else {
            button.setText("O");
            pOwon[index] = 1;
        }

        buttonused[index] = 1;
        turn++;

        int resultX = checkWinner(pXwon);
        int resultO = checkWinner(pOwon);

        if (resultX == 1) {
            JOptionPane.showMessageDialog(this, "Player X Won!");
            resetGame();
        } else if (resultO == 1) {
            JOptionPane.showMessageDialog(this, "Player O Won!");
            resetGame();
        }
    } else {
        JOptionPane.showMessageDialog(this, "Tombol ini sudah digunakan!");
    }
}

private void resetGame() {
    turn = 2;
    for (int i = 0; i < 9; i++) {
        buttonused[i] = 0;
        pXwon[i] = 0;
        pOwon[i] = 0;
    }

    // Reset tampilan tombol
    b0.setText("");
    b1.setText("");
    b2.setText("");
    b3.setText("");
    b4.setText("");
    b5.setText("");
    b6.setText("");
    b7.setText("");
    b8.setText("");
}
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        b0 = new javax.swing.JButton();
        b2 = new javax.swing.JButton();
        b1 = new javax.swing.JButton();
        b4 = new javax.swing.JButton();
        b3 = new javax.swing.JButton();
        b5 = new javax.swing.JButton();
        b6 = new javax.swing.JButton();
        b7 = new javax.swing.JButton();
        b8 = new javax.swing.JButton();
        Reset = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        b0.setFont(new java.awt.Font("Segoe UI Emoji", 1, 48)); // NOI18N
        b0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b0ActionPerformed(evt);
            }
        });

        b2.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b2ActionPerformed(evt);
            }
        });

        b1.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b1ActionPerformed(evt);
            }
        });

        b4.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b4ActionPerformed(evt);
            }
        });

        b3.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b3ActionPerformed(evt);
            }
        });

        b5.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b5ActionPerformed(evt);
            }
        });

        b6.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b6ActionPerformed(evt);
            }
        });

        b7.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b7ActionPerformed(evt);
            }
        });

        b8.setFont(new java.awt.Font("Segoe UI Emoji", 0, 48)); // NOI18N
        b8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                b8ActionPerformed(evt);
            }
        });

        Reset.setFont(new java.awt.Font("Segoe UI Emoji", 0, 24)); // NOI18N
        Reset.setText("MULAI LAGI!!");
        Reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ResetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(b3, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(b4, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(b6, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(47, 47, 47)
                            .addComponent(b7, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(b0, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(47, 47, 47)
                            .addComponent(b1, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 53, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(b2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(b5, javax.swing.GroupLayout.DEFAULT_SIZE, 144, Short.MAX_VALUE)
                    .addComponent(b8, javax.swing.GroupLayout.DEFAULT_SIZE, 144, Short.MAX_VALUE))
                .addGap(62, 62, 62))
            .addGroup(layout.createSequentialGroup()
                .addGap(227, 227, 227)
                .addComponent(Reset)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(b2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
                    .addComponent(b0, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(b1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(b4, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(b3, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(b5, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(b6, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(b7, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(b8, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void b0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b0ActionPerformed
         if (buttonused[0] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b0.setText("x");
            buttonused[0] = 1;
            pXwon[0] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b0.setText("o");
            buttonused[0] = 1;
            pOwon[0] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b0ActionPerformed

    private void b1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b1ActionPerformed
        if (buttonused[1] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b1.setText("x");
            buttonused[1] = 1;
            pXwon[1] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b1.setText("o");
            buttonused[1] = 1;
            pOwon[1] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b1ActionPerformed

    private void b5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b5ActionPerformed
        if (buttonused[5] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b5.setText("x");
            buttonused[5] = 1;
            pXwon[5] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b5.setText("o");
            buttonused[5] = 1;
            pOwon[5] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b5ActionPerformed

    private void b2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b2ActionPerformed
        if (buttonused[2] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b2.setText("x");
            buttonused[2] = 1;
            pXwon[2] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b2.setText("o");
            buttonused[2] = 1;
            pOwon[2] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b2ActionPerformed

    private void b3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b3ActionPerformed
        if (buttonused[3] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b3.setText("x");
            buttonused[3] = 1;
            pXwon[3] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b3.setText("o");
            buttonused[3] = 1;
            pOwon[3] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b3ActionPerformed

    private void b4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b4ActionPerformed
        if (buttonused[4] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b4.setText("x");
            buttonused[4] = 1;
            pXwon[4] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b4.setText("o");
            buttonused[4] = 1;
            pOwon[4] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b4ActionPerformed

    private void b6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b6ActionPerformed
        if (buttonused[6] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b6.setText("x");
            buttonused[6] = 1;
            pXwon[6] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b6.setText("o");
            buttonused[6] = 1;
            pOwon[6] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b6ActionPerformed

    private void b7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b7ActionPerformed
        if (buttonused[7] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b7.setText("x");
            buttonused[7] = 1;
            pXwon[7] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Draw!");
                HistoryManager.saveMatch(playerX, playerO, "Draw");
                resetGame();
            }
        } else {
            turn++;
            b7.setText("o");
            buttonused[7] = 1;
            pOwon[7] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Game seri!");
                HistoryManager.saveMatch(playerX, playerO, "Draw!");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b7ActionPerformed

    private void b8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_b8ActionPerformed
        if (buttonused[8] == 0) {
        if (turn % 2 == 0) {
            turn++;
            b8.setText("x");
            buttonused[8] = 1;
            pXwon[8] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Game seri!");
                HistoryManager.saveMatch(playerX, playerO, "Draw!");
                resetGame();
            }
        } else {
            turn++;
            b8.setText("o");
            buttonused[8] = 1;
            pOwon[8] = 1;

            int result1 = pXwon();
            int result2 = pOwon();

            if (result1 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player X won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player X");
                resetGame();
            } else if (result2 == 1) {
                JOptionPane.showMessageDialog(rootPane, "Player O won !!!!");
                HistoryManager.saveMatch(playerX, playerO, "Player O");
                resetGame();
            } else if (isDraw()) {
                JOptionPane.showMessageDialog(rootPane, "Game seri!");
                HistoryManager.saveMatch(playerX, playerO, "Draw!");
                resetGame();
            }
        }
    } else {
        JOptionPane.showMessageDialog(rootPane, "Tombol ini sudah digunakan!");
    }
    }//GEN-LAST:event_b8ActionPerformed

    
    private void ResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetActionPerformed
        resetGame();
        
    }//GEN-LAST:event_ResetActionPerformed
     

    
    public void endGame(String winner) {
    String loser = winner.equals(playerX) ? playerO : playerX;
    HistoryManager.saveMatch(playerX, playerO, winner);

    JOptionPane.showMessageDialog(this, "Game Over! Pemenang: " + winner,
            "Hasil Pertandingan", JOptionPane.INFORMATION_MESSAGE);
    resetGame(); // Opsional: Reset game untuk ronde berikutnya
}

public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> {
        new NewJFrame().setVisible(true);
    });
}


    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Reset;
    private javax.swing.JButton b0;
    private javax.swing.JButton b1;
    private javax.swing.JButton b2;
    private javax.swing.JButton b3;
    private javax.swing.JButton b4;
    private javax.swing.JButton b5;
    private javax.swing.JButton b6;
    private javax.swing.JButton b7;
    private javax.swing.JButton b8;
    // End of variables declaration//GEN-END:variables
}
