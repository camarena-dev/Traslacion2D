package trans_geo;

import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Escalacion extends javax.swing.JFrame {

    Plano p;
    DefaultTableModel model, modelE, modelE2;
    Operacion o;
    Formula f;

    int[] puntosX_original = {8, 4, 4, 0, 0, 4, 4, 8};
    int[] puntosY_original = {7, 7, 5, 5, 3, 3, 1, 1};

    int[] m1 = new int[8];
    int[] m2 = new int[8];
    int[] m3 = new int[8];
    int[] m4 = new int[8];

    String[] message = new String[8];
    String[] message2 = new String[8];

    int tr, tr2, ori = 0;

    public Escalacion() {
        super("Transformaciones Geométricas Compuestas: Escalación sucesiva");
        initComponents();
        p = new Plano();
        model = (DefaultTableModel) tbl_original.getModel();
        modelE = (DefaultTableModel) tbl_tras.getModel();
        modelE2 = (DefaultTableModel) tbl_tras1.getModel();

        this.setResizable(false);
        this.setLocationRelativeTo(null);

        jp_plano.setSize(500, 500);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        tf_tx = new javax.swing.JTextField();
        s2_label = new javax.swing.JLabel();
        trasladar = new javax.swing.JButton();
        jp_plano = new javax.swing.JPanel();
        btn_limpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_original = new javax.swing.JTable();
        sy_label = new javax.swing.JLabel();
        dibujar_trayectoria = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_tras = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btn_menu = new javax.swing.JButton();
        tf_ty = new javax.swing.JTextField();
        s1_label = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        graficar_original = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbl_tras1 = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        sx_label = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        btn_formulas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel3.setText("Escalación Sucesiva");

        tf_tx.setText("-1");

        s2_label.setText("Puntos Escalados S''");

        trasladar.setText("Escalar");
        trasladar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                trasladarActionPerformed(evt);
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

        btn_limpiar.setText("Limpiar");
        btn_limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiarActionPerformed(evt);
            }
        });

        tbl_original.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X", "Y"
            }
        ));
        jScrollPane1.setViewportView(tbl_original);

        sy_label.setText("Sy");

        dibujar_trayectoria.setText("Dibujar Trayectoria");
        dibujar_trayectoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dibujar_trayectoriaActionPerformed(evt);
            }
        });

        jLabel7.setText("Puntos Originales");

        tbl_tras.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X'", "Y'"
            }
        ));
        jScrollPane2.setViewportView(tbl_tras);

        jLabel1.setText("Graficación 2D por Computadora");

        btn_menu.setText("Menú");
        btn_menu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_menuActionPerformed(evt);
            }
        });

        tf_ty.setText("1");

        s1_label.setText("Puntos Escalados S'");

        jLabel2.setText("Transformaciones Geométricas: Compuestas");

        graficar_original.setText("Graficar Original");
        graficar_original.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                graficar_originalActionPerformed(evt);
            }
        });

        tbl_tras1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Punto", "X''", "Y''"
            }
        ));
        jScrollPane3.setViewportView(tbl_tras1);

        jLabel6.setText("Vector de Escalación");

        sx_label.setText("Sx");

        jButton1.setText("Operaciones");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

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
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(graficar_original))
                                .addGap(33, 33, 33)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(s1_label)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(dibujar_trayectoria))
                                .addGap(35, 35, 35)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btn_limpiar)
                                    .addComponent(s2_label)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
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
                                        .addComponent(trasladar)))
                                .addGap(27, 27, 27)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jButton1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btn_menu))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addComponent(btn_formulas))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(146, 146, 146)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(181, 181, 181)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(210, 210, 210)
                        .addComponent(jLabel3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jp_plano, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(s1_label, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(s2_label, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(graficar_original)
                            .addComponent(dibujar_trayectoria)
                            .addComponent(btn_limpiar))
                        .addGap(45, 45, 45)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tf_tx, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(sy_label)
                            .addComponent(tf_ty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(trasladar)
                            .addComponent(sx_label)
                            .addComponent(btn_formulas))
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btn_menu)
                            .addComponent(jButton1))
                        .addGap(14, 14, 14))
                    .addComponent(jp_plano, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void trasladarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_trasladarActionPerformed
        // TODO add your handling code here:
        if(tr2 == 1){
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

        if (tr == 1) {
            for (int i = 0; i < 8; i++) {
                m3[i] = (m1[i] * matrizTraslacion[0][0]) + (m2[i] * matrizTraslacion[1][0]) + (1 * matrizTraslacion[2][0]);
                m4[i] = (m1[i] * matrizTraslacion[0][1]) + (m2[i] * matrizTraslacion[1][1]) + (1 * matrizTraslacion[2][1]);
                p.punto(m3[i], m4[i], new Color(17, 122, 101));
                p.puntoString("P''" + (i + 1), new Color(17, 122, 101));
                modelE2.addRow(new Object[]{"P''" + (i + 1), m3[i], m4[i]});

                if (i > 0) {
                    p.linea(m3[i], m4[i], m3[i - 1], m4[i - 1], new Color(17, 122, 101));
                }
            }

            for (int i = 0; i < 8; i++) {
                message2[i] = ("X''" + (i + 1) + ": " + (m1[i] + "*" + matrizTraslacion[0][0]) + "+" + (m2[i] + "*" + matrizTraslacion[1][0]) + "+" + (1 + "*" + matrizTraslacion[2][0]) + " = " + m3[i] + " \nY''" + (i + 1) + ": " + (m1[i] + "*" + matrizTraslacion[0][1]) + "+" + (m2[i] + "*" + matrizTraslacion[1][1]) + "+" + (1 + "*" + matrizTraslacion[2][1]) + " = " + m4[i] + " \n");
            }

            o.setMessage(message2);

            tr2 = 1;
            return;
        }
        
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

    private void jp_planoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jp_planoMouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_jp_planoMouseClicked

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        // TODO add your handling code here:
        repaint();
        model.setRowCount(0);
        modelE.setRowCount(0);
        modelE2.setRowCount(0);

        tr = 0;
        tr2 = 0;
        ori = 0;
    }//GEN-LAST:event_btn_limpiarActionPerformed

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

        if (tr2 == 1) {
            for (int i = 0; i < 8; i++) {
                p.lineapunteada(m1[i], m2[i], m3[i], m4[i], new Color(243, 156, 18));
            }
        }
    }//GEN-LAST:event_dibujar_trayectoriaActionPerformed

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

    private void btn_menuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_menuActionPerformed
        // TODO add your handling code here:
        Menú m = new Menú();
        m.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_menuActionPerformed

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

    private void btn_formulasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_formulasActionPerformed
        // TODO add your handling code here:
        Formula f = new Formula();
        f.setImagen("escala2");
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
            java.util.logging.Logger.getLogger(Escalacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Escalacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Escalacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Escalacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Escalacion().setVisible(true);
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
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPanel jp_plano;
    private javax.swing.JLabel s1_label;
    private javax.swing.JLabel s2_label;
    private javax.swing.JLabel sx_label;
    private javax.swing.JLabel sy_label;
    private javax.swing.JTable tbl_original;
    private javax.swing.JTable tbl_tras;
    private javax.swing.JTable tbl_tras1;
    private javax.swing.JTextField tf_tx;
    private javax.swing.JTextField tf_ty;
    private javax.swing.JButton trasladar;
    // End of variables declaration//GEN-END:variables
}
