package trans_geo;

import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class EscalacionB extends javax.swing.JFrame {

    Plano p;
    DefaultTableModel model, modelE, modelE2;
    Operacion o;
    Formula f;

    int[] puntosX_original = {8, 4, 4, 0, 0, 4, 4, 8};
    int[] puntosY_original = {7, 7, 5, 5, 3, 3, 1, 1};

    int[] m1 = new int[8];
    int[] m2 = new int[8];

    String[] message = new String[8];

    int tr, ori = 0;

    public EscalacionB() {
        super("Transformaciones Geométricas Básicas: Escalación Básica");
        initComponents();
        p = new Plano();
        model = (DefaultTableModel) tbl_original.getModel();
        modelE = (DefaultTableModel) tbl_tras.getModel();

        this.setResizable(false);
        this.setLocationRelativeTo(null);

        jp_plano1.setSize(500, 500);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jp_plano1 = new javax.swing.JPanel();
        btn_limpiar = new javax.swing.JButton();
        s1_label = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_original = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        graficar_original = new javax.swing.JButton();
        sy_label = new javax.swing.JLabel();
        dibujar_trayectoria = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_tras = new javax.swing.JTable();
        sx_label = new javax.swing.JLabel();
        tf_tx = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        trasladar = new javax.swing.JButton();
        btn_menu = new javax.swing.JButton();
        tf_ty = new javax.swing.JTextField();
        btn_formulas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jp_plano1Layout = new javax.swing.GroupLayout(jp_plano1);
        jp_plano1.setLayout(jp_plano1Layout);
        jp_plano1Layout.setHorizontalGroup(
            jp_plano1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );
        jp_plano1Layout.setVerticalGroup(
            jp_plano1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        btn_limpiar.setText("Limpiar");
        btn_limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiarActionPerformed(evt);
            }
        });

        s1_label.setText("Puntos Escalados S'");

        tbl_original.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tbl_original);

        jLabel2.setText("Transformaciones Geométricas: Básicas");

        graficar_original.setText("Graficar Original");
        graficar_original.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                graficar_originalActionPerformed(evt);
            }
        });

        sy_label.setText("Sy");

        dibujar_trayectoria.setText("Dibujar Trayectoria");
        dibujar_trayectoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dibujar_trayectoriaActionPerformed(evt);
            }
        });

        jLabel7.setText("Puntos Originales");

        jLabel6.setText("Vector de Escalación");

        jLabel3.setText("Escalación Básica");

        tbl_tras.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X'", "Y'"
            }
        ));
        jScrollPane2.setViewportView(tbl_tras);

        sx_label.setText("Sx");

        tf_tx.setText("-1");

        jButton1.setText("Operaciones");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setText("Graficación 2D por Computadora");

        trasladar.setText("Escalar");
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

        tf_ty.setText("1");

        btn_formulas.setText("Fórmulas");
        btn_formulas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_formulasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 12, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(3, 3, 3)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(sx_label, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(tf_tx, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(sy_label, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(tf_ty, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(trasladar))))
                                    .addComponent(jLabel7))
                                .addGap(181, 181, 181))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(btn_formulas)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton1))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(graficar_original)
                                                .addGap(18, 18, 18)
                                                .addComponent(dibujar_trayectoria)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn_limpiar))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(33, 33, 33)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(s1_label)
                                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 91, Short.MAX_VALUE)
                                        .addComponent(btn_menu)))
                                .addGap(18, 18, 18))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(71, 71, 71)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(64, 64, 64)
                                .addComponent(jLabel3))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addComponent(jLabel1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jp_plano1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jp_plano1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(graficar_original)
                    .addComponent(dibujar_trayectoria)
                    .addComponent(btn_limpiar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(tf_tx, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sy_label)
                    .addComponent(tf_ty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(trasladar)
                    .addComponent(sx_label))
                .addGap(1, 1, 1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(btn_formulas))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_menu)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        // TODO add your handling code here:
        repaint();
        model.setRowCount(0);
        modelE.setRowCount(0);
        modelE2.setRowCount(0);

        tr = 0;
        ori = 0;
    }//GEN-LAST:event_btn_limpiarActionPerformed

    private void graficar_originalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_graficar_originalActionPerformed
        // TODO add your handling code here:
        if (ori != 0) {
            JOptionPane.showMessageDialog(null, "No puedes volver a graficar la figura original");
            return;
        }

        p.setPanel(jp_plano1);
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
            JOptionPane.showMessageDialog(null, "Operación imposible, clickea de nuevo cuando hayas escalado la figura");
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

        int Sx = Integer.parseInt(tf_tx.getText());
        int Sy = Integer.parseInt(tf_ty.getText());

        int[][] matrizTraslacion = {
            {Sx, 0, 0},
            {0, Sy, 0},
            {0, 0, 1}
        };

        for (int i = 0; i < 8; i++) {
            m1[i] = (puntosX_original[i] * matrizTraslacion[0][0]) + (puntosY_original[i] * matrizTraslacion[1][0]) + (1 * matrizTraslacion[2][0]);
            m2[i] = (puntosX_original[i] * matrizTraslacion[0][1]) + (puntosY_original[i] * matrizTraslacion[1][1]) + (1 * matrizTraslacion[2][1]);
            p.punto(m1[i], m2[i], Color.magenta);
            p.puntoString("P'" + (i + 1), Color.MAGENTA);
            modelE.addRow(new Object[]{"P'" + (i + 1), m1[i], m2[i]});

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

    private void btn_formulasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_formulasActionPerformed
        // TODO add your handling code here:
        f = new Formula();
        f.setImagen("escala1");
        f.setVisible(true);
    }//GEN-LAST:event_btn_formulasActionPerformed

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
            java.util.logging.Logger.getLogger(EscalacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EscalacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EscalacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EscalacionB.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EscalacionB().setVisible(true);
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
    private javax.swing.JPanel jp_plano1;
    private javax.swing.JLabel s1_label;
    private javax.swing.JLabel sx_label;
    private javax.swing.JLabel sy_label;
    private javax.swing.JTable tbl_original;
    private javax.swing.JTable tbl_tras;
    private javax.swing.JTextField tf_tx;
    private javax.swing.JTextField tf_ty;
    private javax.swing.JButton trasladar;
    // End of variables declaration//GEN-END:variables
}
