package com.raven.form;

import DAO.MedicoDAO;
import model.Medico;

public class FormVerMedico extends javax.swing.JFrame {

    private int medicoId;

    public FormVerMedico(int id) {
        this.medicoId = id;
        initComponents();
        carregarDados();
    }

    private void carregarDados() {
        MedicoDAO dao = new MedicoDAO();
        Medico m = dao.buscarPorId(medicoId);

        if (m != null) {
            lblNome.setText("Nome: " + m.getNome());
            lblEmail.setText("Email: " + m.getEmail());
            lblCRM.setText("CRM: " + m.getCrm());
            lblTelefone.setText("Telefone: " + m.getTelefone());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblCRM = new javax.swing.JLabel();
        lblTelefone = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Detalhes do Médico");
        setResizable(false);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblTitulo.setText("Informações do Médico");

        lblNome.setText("Nome:");
        lblEmail.setText("Email:");
        lblCRM.setText("CRM:");
        lblTelefone.setText("Telefone:");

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
                        .addComponent(lblCRM)
                        .addComponent(lblTelefone))
                    .addContainerGap(30, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(lblTitulo)
                    .addGap(20)
                    .addComponent(lblNome)
                    .addGap(18)
                    .addComponent(lblEmail)
                    .addGap(18)
                    .addComponent(lblCRM)
                    .addGap(18)
                    .addComponent(lblTelefone)
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblCRM;
    private javax.swing.JLabel lblTelefone;
}
