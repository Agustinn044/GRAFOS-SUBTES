package prueba;

import java.awt.Color;

public class SegundaPantalla extends javax.swing.JFrame {
    
 private Main main; 
 
    public SegundaPantalla() {
        initComponents();
    }

    public SegundaPantalla(Main main) {
        this.main = main; 
        initComponents();
    }
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnSubteA = new javax.swing.JButton();
        btnSubteB = new javax.swing.JButton();
        btnSubteC = new javax.swing.JButton();
        btnSubteD = new javax.swing.JButton();
        btnSubteE = new javax.swing.JButton();
        btnSubteH = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnSalirPrograma = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Light", 2, 24)); // NOI18N
        jLabel1.setText("QUE LINEA DE SUBTE DESEA VER?");
        jLabel1.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(255, 0, 0), null));

        btnSubteA.setBackground(new java.awt.Color(255, 255, 204));
        btnSubteA.setForeground(new java.awt.Color(255, 255, 204));
        btnSubteA.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IGU/logoLinea-A_resized.png"))); // NOI18N
        btnSubteA.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSubteA.setBorderPainted(false);
        btnSubteA.setMaximumSize(null);
        btnSubteA.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSubteAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSubteAMouseExited(evt);
            }
        });
        btnSubteA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubteAActionPerformed(evt);
            }
        });

        btnSubteB.setBackground(new java.awt.Color(255, 255, 204));
        btnSubteB.setForeground(new java.awt.Color(255, 255, 204));
        btnSubteB.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IGU/logoLinea-B_resized.png"))); // NOI18N
        btnSubteB.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSubteB.setBorderPainted(false);
        btnSubteB.setMaximumSize(null);
        btnSubteB.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSubteBMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSubteBMouseExited(evt);
            }
        });
        btnSubteB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubteBActionPerformed(evt);
            }
        });

        btnSubteC.setBackground(new java.awt.Color(255, 255, 204));
        btnSubteC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IGU/logoLinea-C_resized.png"))); // NOI18N
        btnSubteC.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSubteC.setBorderPainted(false);
        btnSubteC.setMaximumSize(null);
        btnSubteC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSubteCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSubteCMouseExited(evt);
            }
        });
        btnSubteC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubteCActionPerformed(evt);
            }
        });

        btnSubteD.setBackground(new java.awt.Color(255, 255, 204));
        btnSubteD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IGU/Linea-D-2_resized.png"))); // NOI18N
        btnSubteD.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSubteD.setBorderPainted(false);
        btnSubteD.setMaximumSize(null);
        btnSubteD.setMinimumSize(new java.awt.Dimension(72, 72));
        btnSubteD.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSubteDMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSubteDMouseExited(evt);
            }
        });
        btnSubteD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubteDActionPerformed(evt);
            }
        });

        btnSubteE.setBackground(new java.awt.Color(255, 255, 204));
        btnSubteE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IGU/logoLinea-E_resized.png"))); // NOI18N
        btnSubteE.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSubteE.setBorderPainted(false);
        btnSubteE.setMaximumSize(null);
        btnSubteE.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSubteEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSubteEMouseExited(evt);
            }
        });
        btnSubteE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubteEActionPerformed(evt);
            }
        });

        btnSubteH.setBackground(new java.awt.Color(255, 255, 204));
        btnSubteH.setIcon(new javax.swing.ImageIcon(getClass().getResource("/IGU/Linea-H-1_resized.png"))); // NOI18N
        btnSubteH.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSubteH.setBorderPainted(false);
        btnSubteH.setMaximumSize(null);
        btnSubteH.setMinimumSize(new java.awt.Dimension(72, 72));
        btnSubteH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSubteHMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSubteHMouseExited(evt);
            }
        });
        btnSubteH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubteHActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 12)); // NOI18N
        jButton1.setText("<- VOLVER");
        jButton1.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, new java.awt.Color(0, 204, 204), new java.awt.Color(0, 0, 0)));
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton1MouseExited(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnSalirPrograma.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnSalirPrograma.setForeground(new java.awt.Color(204, 0, 0));
        btnSalirPrograma.setText("X");
        btnSalirPrograma.setAlignmentX(0.5F);
        btnSalirPrograma.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        btnSalirPrograma.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnSalirPrograma.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnSalirPrograma.setMaximumSize(new java.awt.Dimension(0, 0));
        btnSalirPrograma.setMinimumSize(new java.awt.Dimension(0, 0));
        btnSalirPrograma.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSalirProgramaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSalirProgramaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSalirProgramaMouseExited(evt);
            }
        });
        btnSalirPrograma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirProgramaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSalirPrograma, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 17, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(103, 103, 103))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnSubteA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSubteB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSubteC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSubteD, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSubteE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSubteH, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35))))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jButton1))
                    .addComponent(btnSalirPrograma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnSubteB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubteA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubteC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubteD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubteE, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubteH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void btnSubteDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubteDActionPerformed
        main.hallarCaminoAbreviado(44, 59);
    }//GEN-LAST:event_btnSubteDActionPerformed

    private void btnSubteAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubteAActionPerformed
        main.hallarCaminoAbreviado(0, 17);
    }//GEN-LAST:event_btnSubteAActionPerformed

    private void btnSubteBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubteBActionPerformed
         main.hallarCaminoAbreviado(18, 34);
    }//GEN-LAST:event_btnSubteBActionPerformed

    private void btnSubteCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubteCActionPerformed
        main.hallarCaminoAbreviado(35, 43);
    }//GEN-LAST:event_btnSubteCActionPerformed

    private void btnSubteEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubteEActionPerformed
        main.hallarCaminoAbreviado(60, 77);
    }//GEN-LAST:event_btnSubteEActionPerformed

    private void btnSubteHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubteHActionPerformed
        main.hallarCaminoAbreviado(78, 89);
    }//GEN-LAST:event_btnSubteHActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    Pantalla panta = new Pantalla(main);
    panta.setVisible(true); 
    panta.setLocationRelativeTo(null); 
    dispose(); 
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnSalirProgramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirProgramaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSalirProgramaActionPerformed

    private void btnSalirProgramaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalirProgramaMouseClicked
        System.exit(0);
    }//GEN-LAST:event_btnSalirProgramaMouseClicked

    private void btnSalirProgramaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalirProgramaMouseEntered
        btnSalirPrograma.setBackground(Color.red);
        btnSalirPrograma.setForeground(Color.white);
    }//GEN-LAST:event_btnSalirProgramaMouseEntered

    private void btnSalirProgramaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSalirProgramaMouseExited
        btnSalirPrograma.setBackground(Color.white);
        btnSalirPrograma.setForeground(Color.red);
    }//GEN-LAST:event_btnSalirProgramaMouseExited

    private void jButton1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseEntered
        jButton1.setBackground(Color.gray);
        jButton1.setForeground(Color.yellow);
    }//GEN-LAST:event_jButton1MouseEntered

    private void jButton1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseExited
        jButton1.setBackground(Color.white);
        jButton1.setForeground(Color.black);
    }//GEN-LAST:event_jButton1MouseExited

    private void btnSubteAMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteAMouseEntered
         btnSubteA.setSize(btnSubteA.getWidth() + 8, btnSubteA.getHeight() + 8);
    }//GEN-LAST:event_btnSubteAMouseEntered

    private void btnSubteAMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteAMouseExited
        btnSubteA.setSize(btnSubteA.getWidth() - 8, btnSubteA.getHeight() - 8);
    }//GEN-LAST:event_btnSubteAMouseExited

    private void btnSubteBMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteBMouseEntered
         btnSubteB.setSize(btnSubteB.getWidth() + 8, btnSubteB.getHeight() + 8);
    }//GEN-LAST:event_btnSubteBMouseEntered

    private void btnSubteBMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteBMouseExited
        btnSubteB.setSize(btnSubteB.getWidth() - 8, btnSubteB.getHeight() - 8);
    }//GEN-LAST:event_btnSubteBMouseExited

    private void btnSubteCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteCMouseEntered
        btnSubteC.setSize(btnSubteC.getWidth() + 8, btnSubteC.getHeight() + 8);
    }//GEN-LAST:event_btnSubteCMouseEntered

    private void btnSubteCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteCMouseExited
        btnSubteC.setSize(btnSubteC.getWidth() - 8, btnSubteC.getHeight() - 8);
    }//GEN-LAST:event_btnSubteCMouseExited

    private void btnSubteDMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteDMouseEntered
        btnSubteD.setSize(btnSubteD.getWidth() + 8, btnSubteD.getHeight() + 8);
    }//GEN-LAST:event_btnSubteDMouseEntered

    private void btnSubteDMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteDMouseExited
        btnSubteD.setSize(btnSubteD.getWidth() - 8, btnSubteD.getHeight() - 8);
    }//GEN-LAST:event_btnSubteDMouseExited

    private void btnSubteEMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteEMouseEntered
        btnSubteE.setSize(btnSubteE.getWidth() + 8, btnSubteE.getHeight() + 8);
    }//GEN-LAST:event_btnSubteEMouseEntered

    private void btnSubteEMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteEMouseExited
         btnSubteE.setSize(btnSubteE.getWidth() - 8, btnSubteE.getHeight() - 8);
    }//GEN-LAST:event_btnSubteEMouseExited

    private void btnSubteHMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteHMouseEntered
        btnSubteH.setSize(btnSubteH.getWidth() + 8, btnSubteH.getHeight() + 8);
    }//GEN-LAST:event_btnSubteHMouseEntered

    private void btnSubteHMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSubteHMouseExited
        btnSubteH.setSize(btnSubteH.getWidth() - 8, btnSubteH.getHeight() - 8);
    }//GEN-LAST:event_btnSubteHMouseExited

  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalirPrograma;
    private javax.swing.JButton btnSubteA;
    private javax.swing.JButton btnSubteB;
    private javax.swing.JButton btnSubteC;
    private javax.swing.JButton btnSubteD;
    private javax.swing.JButton btnSubteE;
    private javax.swing.JButton btnSubteH;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
