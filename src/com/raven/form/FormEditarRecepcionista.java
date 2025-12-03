package com.raven.form;

import dao.RecepcionistaDAO;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import model.Recepcionista;

public class FormEditarRecepcionista extends javax.swing.JFrame {

    private int recepId;
    private Runnable onSaveCallback;

    public FormEditarRecepcionista(int id) {
        this.recepId = id;
        initComponents();
        carregarDados();
        setLocationRelativeTo(null);
    }

    public void setOnSaveCallback(Runnable callback) {
        this.onSaveCallback = callback;
    }

    private void carregarDados() {
        try {
            RecepcionistaDAO dao = new RecepcionistaDAO();
            Recepcionista r = dao.buscarPorId(recepId);

            if (r == null) {
                JOptionPane.showMessageDialog(this, "Erro: Recepcionista não encontrado.");
                dispose();
                return;
            }

            txtNome.setText(r.getNome());
            txtEmail.setText(r.getEmail());
            txtCpf.setText(r.getCpf());
            txtChave.setText(r.getChaveAcesso());
            txtTelefone.setText(r.getTelefone());
            txtSenha.setText(r.getSenha());
            txtEndereco.setText(r.getEndereco());
            txtNascimento.setText(r.getNascimento() != null ? r.getNascimento().toString() : "");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    // *** MÉTODO ATUALIZAR — NÃO ALTERADO ***
    // ---------------------------------------------------------
    private void atualizar() {

        try {
            Recepcionista r = new Recepcionista();

            r.setId(recepId);
            r.setNome(txtNome.getText());
            r.setEmail(txtEmail.getText());
            r.setCpf(txtCpf.getText());
            r.setChaveAcesso(txtChave.getText());
            r.setTelefone(txtTelefone.getText());
            r.setSenha(txtSenha.getText());
            r.setEndereco(txtEndereco.getText());

            if (!txtNascimento.getText().trim().isEmpty()) {
                r.setNascimento(LocalDate.parse(txtNascimento.getText()));
            }

            RecepcionistaDAO dao = new RecepcionistaDAO();
            dao.atualizar(r);

            JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");

            if (onSaveCallback != null) {
                onSaveCallback.run();
            }

            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao atualizar.");
        }
    }

    // ---------------------------------------------------------
    // *** DESING ALTERADO PARA O PADRÃO DO FORMEDITARMEDICO ***
    // ---------------------------------------------------------
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();

        txtNome = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        txtCpf = new javax.swing.JTextField();
        txtTelefone = new javax.swing.JTextField();
        txtChave = new javax.swing.JTextField();
        txtSenha = new javax.swing.JTextField();
        txtNascimento = new javax.swing.JTextField();
        txtEndereco = new javax.swing.JTextField();

        btnSalvar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Editar Recepcionista");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("Editar Recepcionista");

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(evt -> atualizar());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addComponent(txtNome, 260, 260, 260)
                        .addComponent(txtEmail, 260, 260, 260)
                        .addComponent(txtCpf, 260, 260, 260)
                        .addComponent(txtTelefone, 260, 260, 260)
                        .addComponent(txtChave, 260, 260, 260)
                        .addComponent(txtSenha, 260, 260, 260)
                        .addComponent(txtNascimento, 260, 260, 260)
                        .addComponent(txtEndereco, 260, 260, 260)
                        .addComponent(btnSalvar, 120, 120, 120))
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(jLabel1)
                    .addGap(10)
                    .addComponent(txtNome, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtEmail, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtCpf, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtTelefone, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtChave, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtSenha, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtNascimento, 32, 32, 32)
                    .addGap(10)
                    .addComponent(txtEndereco, 32, 32, 32)
                    .addGap(20)
                    .addComponent(btnSalvar, 32, 32, 32)
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtTelefone;
    private javax.swing.JTextField txtChave;
    private javax.swing.JTextField txtSenha;
    private javax.swing.JTextField txtNascimento;
    private javax.swing.JTextField txtEndereco;
}
