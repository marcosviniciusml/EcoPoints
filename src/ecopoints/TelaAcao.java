package ecopoints;

public class TelaAcao extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaAcao.class.getName());

    public TelaAcao() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtIdCidadao = new javax.swing.JTextField();
        txtLocal = new javax.swing.JTextField();
        cbTipoAcao = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Registrar Acao Sustentavel");
        jLabel2.setText("ID do Cidadao:");
        jLabel3.setText("Tipo de Acao:");
        jLabel4.setText("Local:");

        cbTipoAcao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
            "Plantio de arvore", "Reciclagem", "Mutirao de limpeza", "Doacao"
        }));

        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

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
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbTipoAcao, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtLocal, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegistrar)
                        .addGap(18, 18, 18)
                        .addComponent(btnVoltar)))
                .addContainerGap(150, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtIdCidadao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbTipoAcao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtLocal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrar)
                    .addComponent(btnVoltar))
                .addContainerGap(50, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        String idStr = txtIdCidadao.getText();
        String local = txtLocal.getText();
        String tipoAcao = cbTipoAcao.getSelectedItem().toString();

        if (idStr.isEmpty() || local.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Preencha todos os campos!",
                "Aviso",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idCid = Integer.parseInt(idStr);

        int pts = 0;
        switch (tipoAcao) {
            case "Plantio de arvore":  pts = 50; break;
            case "Reciclagem":         pts = 35; break;
            case "Mutirao de limpeza": pts = 30; break;
            case "Doacao":             pts = 20; break;
        }

        java.sql.Connection conn = Conexao.conectar();

        if (conn != null) {
            try {
                String sqlAcao = "INSERT INTO acao_sustentavel (Tipo_Acao, Data_, Local_, ID_Cid) VALUES (?, CURDATE(), ?, ?)";
                java.sql.PreparedStatement psAcao = conn.prepareStatement(sqlAcao, java.sql.Statement.RETURN_GENERATED_KEYS);
                psAcao.setString(1, tipoAcao);
                psAcao.setString(2, local);
                psAcao.setInt(3, idCid);
                psAcao.executeUpdate();

                java.sql.ResultSet rs = psAcao.getGeneratedKeys();
                int idAcao = 0;
                if (rs.next()) {
                    idAcao = rs.getInt(1);
                }

                String sqlPontos = "INSERT INTO pontos (Quantidade, Data_, idAcao, ID_Cid) VALUES (?, CURDATE(), ?, ?)";
                java.sql.PreparedStatement psPontos = conn.prepareStatement(sqlPontos);
                psPontos.setInt(1, pts);
                psPontos.setInt(2, idAcao);
                psPontos.setInt(3, idCid);
                psPontos.executeUpdate();

                javax.swing.JOptionPane.showMessageDialog(this,
                    "Acao registrada! Voce ganhou " + pts + " pontos!",
                    "Sucesso",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);

                txtIdCidadao.setText("");
                txtLocal.setText("");

                psAcao.close();
                psPontos.close();
                conn.close();

            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Erro ao registrar acao: " + e.getMessage(),
                    "Erro",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaAcao().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cbTipoAcao;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txtIdCidadao;
    private javax.swing.JTextField txtLocal;
}