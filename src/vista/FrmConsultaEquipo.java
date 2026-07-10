package vista;

import dao.EquipoDAO;
import dominio.Equipo;
import javax.swing.JOptionPane;

public class FrmConsultaEquipo extends javax.swing.JFrame {

    public FrmConsultaEquipo() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblIcono = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        btnConsultar = new javax.swing.JButton();
        lblResultados = new javax.swing.JLabel();
        lblResCodigo = new javax.swing.JLabel();
        txtResCodigo = new javax.swing.JTextField();
        lblResNombre = new javax.swing.JLabel();
        txtResNombre = new javax.swing.JTextField();
        lblResMarca = new javax.swing.JLabel();
        txtResMarca = new javax.swing.JTextField();
        lblResSerie = new javax.swing.JLabel();
        txtResSerie = new javax.swing.JTextField();
        lblResEstado = new javax.swing.JLabel();
        txtResEstado = new javax.swing.JTextField();
        lblFondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TechService S.A. - Consulta de Equipos");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblIcono.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/computer.png"))); // NOI18N
        jPanel1.add(lblIcono, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 15, 50, 50));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(20, 90, 170));
        lblTitulo.setText("TechService S.A.");
        jPanel1.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 310, 25));

        lblSubtitulo.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        lblSubtitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblSubtitulo.setText("Consulta de Equipos");
        jPanel1.add(lblSubtitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 45, 310, 20));

        lblCodigo.setFont(new java.awt.Font("Segoe UI", 3, 13)); // NOI18N
        lblCodigo.setForeground(new java.awt.Color(255, 255, 255));
        lblCodigo.setText("Código del equipo:");
        jPanel1.add(lblCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 90, -1, -1));

        txtCodigo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(txtCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 220, 32));

        btnConsultar.setBackground(new java.awt.Color(20, 90, 170));
        btnConsultar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnConsultar.setForeground(new java.awt.Color(255, 255, 255));
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/buscar.png"))); // NOI18N
        btnConsultar.setText("Consultar");
        btnConsultar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConsultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, 130, 32));

        lblResultados.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblResultados.setForeground(new java.awt.Color(255, 255, 255));
        lblResultados.setText("Información del equipo");
        jPanel1.add(lblResultados, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 165, -1, -1));

        lblResCodigo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblResCodigo.setForeground(new java.awt.Color(255, 255, 255));
        lblResCodigo.setText("Código:");
        jPanel1.add(lblResCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 195, -1, -1));

        txtResCodigo.setEditable(false);
        txtResCodigo.setBackground(new java.awt.Color(240, 240, 240));
        txtResCodigo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtResCodigo.setFocusable(false);
        jPanel1.add(txtResCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 215, 320, 30));

        lblResNombre.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblResNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblResNombre.setText("Nombre:");
        jPanel1.add(lblResNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 255, -1, -1));

        txtResNombre.setEditable(false);
        txtResNombre.setBackground(new java.awt.Color(240, 240, 240));
        txtResNombre.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtResNombre.setFocusable(false);
        jPanel1.add(txtResNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 275, 320, 30));

        lblResMarca.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblResMarca.setForeground(new java.awt.Color(255, 255, 255));
        lblResMarca.setText("Marca:");
        jPanel1.add(lblResMarca, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 315, -1, -1));

        txtResMarca.setEditable(false);
        txtResMarca.setBackground(new java.awt.Color(240, 240, 240));
        txtResMarca.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtResMarca.setFocusable(false);
        jPanel1.add(txtResMarca, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 335, 320, 30));

        lblResSerie.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblResSerie.setForeground(new java.awt.Color(255, 255, 255));
        lblResSerie.setText("Número de serie:");
        jPanel1.add(lblResSerie, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 375, -1, -1));

        txtResSerie.setEditable(false);
        txtResSerie.setBackground(new java.awt.Color(240, 240, 240));
        txtResSerie.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtResSerie.setFocusable(false);
        jPanel1.add(txtResSerie, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 395, 320, 30));

        lblResEstado.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblResEstado.setForeground(new java.awt.Color(255, 255, 255));
        lblResEstado.setText("Estado:");
        jPanel1.add(lblResEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 435, -1, -1));

        txtResEstado.setEditable(false);
        txtResEstado.setBackground(new java.awt.Color(240, 240, 240));
        txtResEstado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtResEstado.setFocusable(false);
        jPanel1.add(txtResEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 455, 320, 30));

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_consulta.png"))); // NOI18N
        jPanel1.add(lblFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 390, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        String codigo = txtCodigo.getText().trim();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un código de equipo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            EquipoDAO dao = new EquipoDAO();
            Equipo equipo = dao.consultarPorCodigo(codigo);

            if (equipo == null) {
                JOptionPane.showMessageDialog(this, "Equipo no encontrado", "Aviso", JOptionPane.WARNING_MESSAGE);
                limpiarCampos();
                return;
            }

            txtResCodigo.setText(equipo.getCodigo());
            txtResNombre.setText(equipo.getNombre());
            txtResMarca.setText(equipo.getMarca());
            txtResSerie.setText(equipo.getNumeroSerie());
            txtResEstado.setText(equipo.getEstado());
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error de conexión", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void limpiarCampos() {
        txtResCodigo.setText("");
        txtResNombre.setText("");
        txtResMarca.setText("");
        txtResSerie.setText("");
        txtResEstado.setText("");
    }

    public static void main(String args[]) {
        try {
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
        }
        java.awt.EventQueue.invokeLater(() -> new FrmConsultaEquipo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblIcono;
    private javax.swing.JLabel lblResCodigo;
    private javax.swing.JLabel lblResEstado;
    private javax.swing.JLabel lblResMarca;
    private javax.swing.JLabel lblResNombre;
    private javax.swing.JLabel lblResSerie;
    private javax.swing.JLabel lblResultados;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtResCodigo;
    private javax.swing.JTextField txtResEstado;
    private javax.swing.JTextField txtResMarca;
    private javax.swing.JTextField txtResNombre;
    private javax.swing.JTextField txtResSerie;
    // End of variables declaration//GEN-END:variables
}
