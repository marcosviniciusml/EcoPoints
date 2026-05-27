package ecopoints;

public class TelaListar extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaListar.class.getName());

    public TelaListar() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaListar = new javax.swing.JTextArea();
        btnAtualizar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Cidadãos Cadastrados");

        // O JTextArea precisa de um JScrollPane ao redor para ter barra de rolagem
        // quando a lista de cidadãos for grande
        txtAreaListar.setColumns(20);
        txtAreaListar.setRows(10);
        txtAreaListar.setEditable(false);
        jScrollPane1.setViewportView(txtAreaListar);

        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(this::btnAtualizarActionPerformed);

        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnAtualizar)
                        .addGap(18, 18, 18)
                        .addComponent(btnVoltar)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(10, 10, 10)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAtualizar)
                    .addComponent(btnVoltar))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        // Fecha apenas esta janela, mantendo o programa rodando
        this.dispose();
    }

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {
        // Limpa o conteúdo anterior da área de texto antes de buscar novos dados
        txtAreaListar.setText("");

        // Abre conexão com o banco de dados
        java.sql.Connection conn = Conexao.conectar();

        if (conn != null) {
            try {
                // Busca todos os cidadãos cadastrados no banco
                // ORDER BY Nome organiza a lista em ordem alfabética
                String sql = "SELECT * FROM cidadao ORDER BY Nome";
                java.sql.PreparedStatement ps = conn.prepareStatement(sql);
                java.sql.ResultSet rs = ps.executeQuery();

                // Verifica se há algum resultado antes de tentar exibir
                boolean temRegistros = false;

                // Percorre cada linha retornada pelo banco e exibe na tela
                while (rs.next()) {
                    temRegistros = true;
                    txtAreaListar.append("ID: " + rs.getInt("idCidadao") + "\n");
                    txtAreaListar.append("Nome: " + rs.getString("Nome") + "\n");
                    txtAreaListar.append("CPF: " + rs.getString("CPF") + "\n");
                    txtAreaListar.append("Email: " + rs.getString("Email") + "\n");
                    txtAreaListar.append("Telefone: " + rs.getString("Telefone") + "\n");
                    txtAreaListar.append("------------------------\n");
                }

                // Informa o usuário caso não haja cidadãos cadastrados
                if (!temRegistros) {
                    txtAreaListar.setText("Nenhum cidadão cadastrado.");
                }

                ps.close();
                conn.close();

            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Erro ao listar cidadãos: " + e.getMessage(),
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
        java.awt.EventQueue.invokeLater(() -> new TelaListar().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtAreaListar;
    // End of variables declaration
}