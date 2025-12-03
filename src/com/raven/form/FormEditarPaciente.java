package com.raven.form;

import dao.PacienteDAO;
import model.Paciente;
import javax.swing.*;
import java.awt.*;

public class FormEditarPaciente extends JFrame {

    private int pacienteId;

    public FormEditarPaciente(int id) {
        this.pacienteId = id;
        initComponents();
        carregarDados();
        setLocationRelativeTo(null);
    }

    private void carregarDados() {
        PacienteDAO dao = new PacienteDAO();
        Paciente p = dao.buscarPorId(pacienteId);

        if (p != null) {
            txtNome.setText(p.getNome());
            txtEmail.setText(p.getEmail());
            txtCpf.setText(p.getCpf());
            txtTelefone.setText(p.getTelefone());
        }
    }

    // ---------------------------------------------------------
    // Método SALVAR — SEM ALTERAÇÃO
    // ---------------------------------------------------------
    private void salvar() {
        try {
            Paciente p = new Paciente();

            p.setId(pacienteId);
            p.setNome(txtNome.getText());
            p.setEmail(txtEmail.getText());
            p.setCpf(txtCpf.getText());
            p.setTelefone(txtTelefone.getText());

            PacienteDAO dao = new PacienteDAO();
            dao.atualizar(p);

            JOptionPane.showMessageDialog(this, "Paciente atualizado com sucesso!");
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------
    // LAYOUT IGUAL AO FormEditarMedico
    // ---------------------------------------------------------
    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new JLabel();
        txtNome = new JTextField();
        txtEmail = new JTextField();
        txtCpf = new JTextField();
        txtTelefone = new JTextField();
        btnSalvar = new JButton();

        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Editar Paciente");

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel1.setText("Editar Paciente");

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(evt -> salvar());

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1)
                        .addComponent(txtNome, 260, 260, 260)
                        .addComponent(txtEmail, 260, 260, 260)
                        .addComponent(txtCpf, 260, 260, 260)
                        .addComponent(txtTelefone, 260, 260, 260)
                        .addComponent(btnSalvar, 120, 120, 120))
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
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
                    .addGap(20)
                    .addComponent(btnSalvar, 32, 32, 32)
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    private JLabel jLabel1;
    private JTextField txtNome;
    private JTextField txtEmail;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JButton btnSalvar;
}
