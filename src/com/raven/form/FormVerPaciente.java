package com.raven.form;

import dao.PacienteDAO;
import model.Paciente;

public class FormVerPaciente extends javax.swing.JFrame {

    public FormVerPaciente(int pacienteId) {
        initComponents();
        carregarDados(pacienteId);
    }

    private void carregarDados(int id) {
        PacienteDAO dao = new PacienteDAO();
        Paciente p = dao.buscarPorId(id);

        if (p != null) {
            lblNome.setText(p.getNome());
            lblEmail.setText(p.getEmail());
            lblCpf.setText(p.getCpf());
            lblTelefone.setText(p.getTelefone());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblCpf = new javax.swing.JLabel();
        lblTelefone = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalhes do Paciente");
        setResizable(false);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTitulo.setText("Informações do Paciente");

        lblNome.setText("Nome:");
        lblEmail.setText("Email:");
        lblCpf.setText("CPF:");
        lblTelefone.setText("Telefone:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo)
                        .addComponent(lblNome)
                        .addComponent(lblEmail)
                        .addComponent(lblCpf)
                        .addComponent(lblTelefone))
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
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblTelefone;
    private javax.swing.JLabel lblTitulo;
}
