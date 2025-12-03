package com.raven.form;

import dao.RecepcionistaDAO;
import model.Recepcionista;

public class FormVerRecepcionista extends javax.swing.JFrame {

    public FormVerRecepcionista(int id) {
        initComponents();
        carregarDados(id);
    }

    private void carregarDados(int id) {
        RecepcionistaDAO dao = new RecepcionistaDAO();
        Recepcionista r = dao.buscarPorId(id);

        if (r != null) {
            lblNome.setText("Nome: " + r.getNome());
            lblEmail.setText("Email: " + r.getEmail());
            lblCpf.setText("CPF: " + r.getCpf());
            lblTelefone.setText("Telefone: " + r.getTelefone());
            lblEndereco.setText("Endereço: " + r.getEndereco());
            lblChave.setText("Chave Acesso: " + r.getChaveAcesso());
            lblNascimento.setText("Nascimento: " + 
                (r.getNascimento() != null ? r.getNascimento().toString() : "")
            );
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblCpf = new javax.swing.JLabel();
        lblTelefone = new javax.swing.JLabel();
        lblEndereco = new javax.swing.JLabel();
        lblChave = new javax.swing.JLabel();
        lblNascimento = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalhes do Recepcionista");
        setResizable(false);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTitulo.setText("Informações do Recepcionista");

        lblNome.setText("Nome:");
        lblEmail.setText("Email:");
        lblCpf.setText("CPF:");
        lblTelefone.setText("Telefone:");
        lblEndereco.setText("Endereço:");
        lblChave.setText("Chave Acesso:");
        lblNascimento.setText("Nascimento:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo)
                        .addComponent(lblNome)
                        .addComponent(lblEmail)
                        .addComponent(lblCpf)
                        .addComponent(lblTelefone)
                        .addComponent(lblEndereco)
                        .addComponent(lblChave)
                        .addComponent(lblNascimento))
                    .addContainerGap(30, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(lblTitulo)
                    .addGap(18)
                    .addComponent(lblNome)
                    .addGap(18)
                    .addComponent(lblEmail)
                    .addGap(18)
                    .addComponent(lblCpf)
                    .addGap(18)
                    .addComponent(lblTelefone)
                    .addGap(18)
                    .addComponent(lblEndereco)
                    .addGap(18)
                    .addComponent(lblChave)
                    .addGap(18)
                    .addComponent(lblNascimento)
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JLabel lblEndereco;
    private javax.swing.JLabel lblChave;
    private javax.swing.JLabel lblNascimento;
}
