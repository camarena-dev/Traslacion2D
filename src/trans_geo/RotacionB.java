package trans_geo;

import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class RotacionB extends javax.swing.JFrame {

    Plano p;
    DefaultTableModel model, modelR;
    Operacion o;
    Formula f;

    int[] puntosX_original = {8, 4, 4, 0, 0, 4, 4, 8};
    int[] puntosY_original = {7, 7, 5, 5, 3, 3, 1, 1};

    int[] m1 = new int[8];
    int[] m2 = new int[8];

    String[] message = new String[8];

    int tr, ori = 0;

    public RotacionB() {
        super("Transformaciones Geométricas Básicas: Rotación Básica");
        initComponents();
        p = new Plano();
        model = (DefaultTableModel) tbl_original.getModel();
        modelR = (DefaultTableModel) tbl_tras.getModel();

        this.setResizable(false);
        this.setLocationRelativeTo(null);

        jp_plano.setSize(500, 500);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btn_limpiar = new javax.swing.JButton();
        s1_label = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_original = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        graficar_original = new javax.swing.JButton();
        dibujar_trayectoria = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_tras = new javax.swing.JTable();
        sx_label = new javax.swing.JLabel();
        tf_r = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        trasladar = new javax.swing.JButton();
        btn_menu = new javax.swing.JButton();
        jp_plano = new javax.swing.JPanel();
        btn_formulas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btn_limpiar.setText("Limpiar");
        btn_limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiarActionPerformed(evt);
            }
        });

        s1_label.setText("Puntos Rotados R'");

        tbl_original.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tbl_original);

        jLabel2.setText("Transformaciones Geométricas: Básica");

        graficar_original.setText("Graficar Original");
        graficar_original.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                graficar_originalActionPerformed(evt);
            }
        });

        dibujar_trayectoria.setText("Dibujar Trayectoria");
        dibujar_trayectoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dibujar_trayectoriaActionPerformed(evt);
            }
        });

        jLabel7.setText("Puntos Originales");

        jLabel6.setText("Vector de Rotación");

        jLabel3.setText("Rotación Básica");

        tbl_tras.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X'", "Y'"
            }
        ));
        jScrollPane2.setViewportView(tbl_tras);

        sx_label.setText("R");

        tf_r.setText("90");

        jButton1.setText("Operaciones");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setText("Graficación 2D por Computadora");

        trasladar.setText("Rotar");
        trasladar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                trasladarActionPerformed(evt);
            }
        });

        btn_menu.setText("Menú");
        btn_menu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_menuActionPerformed(evt);
            }
        });

        jp_plano.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jp_planoMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jp_planoLayout = new javax.swing.GroupLayout(jp_plano);
        jp_plano.setLayout(jp_planoLayout);
        jp_planoLayout.setHorizontalGroup(
            jp_planoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );
        jp_planoLayout.setVerticalGroup(
            jp_planoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        btn_formulas.setText("Fórmula");
        btn_formulas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_formulasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 22, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel7)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(55, 55, 55)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(s1_label)))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(graficar_original)
                                    .addGap(18, 18, 18)
                                    .addComponent(dibujar_trayectoria)
                                    .addGap(18, 18, 18)
                                    .addComponent(btn_limpiar))
                                .addComponent(jLabel6)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(sx_label, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(tf_r, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(trasladar)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_formulas)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_menu)
                        .addGap(19, 19, 19))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addComponent(jLabel3))
                            .addComponent(jLabel2)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(jLabel1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jp_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(s1_label, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_limpiar)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(graficar_original)
                        .addComponent(dibujar_trayectoria)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_r, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(trasladar)
                    .addComponent(sx_label))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_menu)
                    .addComponent(jButton1)
                    .addComponent(btn_formulas))
                .addContainerGap())
            .addComponent(jp_plano, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        // TODO add your handling code here:
        repaint();
        model.setRowCount(0);
        modelR.setRowCount(0);

        tr = 0;
        ori = 0;
    }//GEN-LAST:event_btn_limpiarActionPerformed

    private void graficar_originalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_graficar_originalActionPerformed
        // TODO add your handling code here:
        if (ori != 0) {
            JOptionPane.showMessageDialog(null, "No puedes volver a graficar la figura original");
            return;
        }

        p.setPanel(jp_plano);
        p.dibujarPlano();

        for (int i = 0; i < 8; i++) {
            p.punto(puntosX_original[i], puntosY_original[i], Color.BLUE);
            p.puntoString("P" + (i + 1), Color.BLUE);
            model.addRow(new Object[]{"P" + (i + 1), puntosX_original[i], puntosY_original[i]});

            if (i > 0) {
                p.linea(puntosX_original[i], puntosY_original[i], puntosX_original[i - 1], puntosY_original[i - 1], Color.blue);
            }
        }
        ori++;
    }//GEN-LAST:event_graficar_originalActionPerformed

    private void dibujar_trayectoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dibujar_trayectoriaActionPerformed
        // TODO add your handling code here:
        if (tr == 0) {
            JOptionPane.showMessageDialog(null, "No puedes dibujar la trayectoria antes de trazar la figura");
            return;
        }

        p.getGraphics();

        if (tr == 1) {
            for (int i = 0; i < 8; i++) {
                //x1,y1,x2,y2
                p.lineapunteada(puntosX_original[i], puntosY_original[i], m1[i], m2[i], new Color(243, 156, 18));
            }
        }
    }//GEN-LAST:event_dibujar_trayectoriaActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (tr == 0) {
            JOptionPane.showMessageDialog(null, "Operación imposible, clickea de nuevo cuando hayas rotado la figura");
            return;
        }

        Operaciones ofr = new Operaciones();

        ofr.setVisible(true);
        ofr.setOperacion(o);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void trasladarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_trasladarActionPerformed
        // TODO add your handling code here:
        if (tr == 1) {
            return;
        }

        p.getGraphics();

        o = new Operacion();

        int R = Integer.parseInt(tf_r.getText());
        double radianes = Math.toRadians(R);

        int[][] matrizTraslacion = {
            {(int) Math.round(Math.cos(radianes)), (int) Math.round(Math.sin(radianes)), 0},
            {(int) Math.round(-Math.sin(radianes)), (int) Math.round(Math.cos(radianes)), 0},
            {0, 0, 1}
        };

        for (int i = 0; i < 8; i++) {
            m1[i] = (puntosX_original[i] * matrizTraslacion[0][0]) + (puntosY_original[i] * matrizTraslacion[1][0]) + (1 * matrizTraslacion[2][0]);
            m2[i] = (puntosX_original[i] * matrizTraslacion[0][1]) + (puntosY_original[i] * matrizTraslacion[1][1]) + (1 * matrizTraslacion[2][1]);
            p.punto(m1[i], m2[i], Color.magenta);
            p.puntoString("P'" + (i + 1), Color.MAGENTA);
            modelR.addRow(new Object[]{"P'" + (i + 1), m1[i], m2[i]});

            if (i > 0) {
                p.linea(m1[i], m2[i], m1[i - 1], m2[i - 1], Color.magenta);
            }
        }

        tr = 1;

        for (int i = 0; i < 8; i++) {
            message[i] = ("X'" + (i + 1) + ": " + (puntosX_original[i] + "*" + matrizTraslacion[0][0]) + "+" + (puntosY_original[i] + "*" + matrizTraslacion[1][0]) + "+" + (1 + "*" + matrizTraslacion[2][0]) + " = " + m1[i] + " \nY'" + (i + 1) + ": " + (puntosX_original[i] + "*" + matrizTraslacion[0][1]) + "+" + (puntosY_original[i] + "*" + matrizTraslacion[1][1]) + "+" + (1 + "*" + matrizTraslacion[2][1]) + " = " + m2[i] + " \n");
        }
        o.setMessage(message);
    }//GEN-LAST:event_trasladarActionPerformed

    private void btn_menuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_menuActionPerformed
        // TODO add your handling code here:
        Menú m = new Menú();
        m.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_menuActionPerformed

    private void jp_planoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jp_planoMouseClicked

    }//GEN-LAST:event_jp_planoMouseClicked

    private void btn_formulasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_formulasActionPerformed
        // TODO add your handling code here:
        f = new Formula();
        f.setImagen("rota1");
        f.setVisible(true);
    }//GEN-LAST:event_btn_formulasActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RotacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RotacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RotacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RotacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RotacionB().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_formulas;
    private javax.swing.JButton btn_limpiar;
    private javax.swing.JButton btn_menu;
    private javax.swing.JButton dibujar_trayectoria;
    private javax.swing.JButton graficar_original;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel jp_plano;
    private javax.swing.JLabel s1_label;
    private javax.swing.JLabel sx_label;
    private javax.swing.JTable tbl_original;
    private javax.swing.JTable tbl_tras;
    private javax.swing.JTextField tf_r;
    private javax.swing.JButton trasladar;
    // End of variables declaration//GEN-END:variables
}
