package ecopoints;

public class TelaConsulta extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaConsulta.class.getName());

    public TelaConsulta() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtIdCidadao = new javax.swing.JTextField();
        btnConsultar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        lblResultado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Consultar Pontos");
        jLabel2.setText("ID do Cidadão:");
        lblResultado.setText("");

        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(this::btnConsultarActionPerformed);

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIdCidadao, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnConsultar)
                        .addGap(18, 18, 18)
                        .addComponent(btnVoltar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(lblResultado)))
                .addContainerGap(150, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(lblResultado))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtIdCidadao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConsultar)
                    .addComponent(btnVoltar))
                .addContainerGap(100, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        // Fecha apenas esta janela, mantendo o programa rodando
        this.dispose();
    }

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {
        String idStr = txtIdCidadao.getText();

        // Valida se o campo foi preenchido antes de consultar
        if (idStr.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Digite o ID do cidadão!",
                "Aviso",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idCid = Integer.parseInt(idStr);

        // Abre conexão com o banco de dados
        java.sql.Connection conn = Conexao.conectar();

        if (conn != null) {
            try {
                // Busca a soma de todos os pontos do cidadão informado
                // SUM() é uma função do SQL que soma todos os valores de uma coluna
                String sql = "SELECT SUM(Quantidade) AS total FROM pontos WHERE ID_Cid = ?";
                java.sql.PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, idCid);

                java.sql.ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    int total = rs.getInt("total");
                    // Exibe o total de pontos no label da tela
                    lblResultado.setText("Total de Pontos: " + total);
                }

                ps.close();
                conn.close();

            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Erro ao consultar pontos: " + e.getMessage(),
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new TelaConsulta().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lblResultado;
    private javax.swing.JTextField txtIdCidadao;
    // End of variables declaration
}