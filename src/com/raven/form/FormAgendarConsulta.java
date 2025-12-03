package com.raven.form;

import DAO.MedicoDAO;
import dao.PacienteDAO;

import model.Medico;

import java.util.List;
import javax.swing.JOptionPane;

public class FormAgendarConsulta extends javax.swing.JFrame {

    private int pacienteId;

    public FormAgendarConsulta(int pacienteId) {
        initComponents();
        this.pacienteId = pacienteId;
        carregarMedicos();
    }

    private void carregarMedicos() {
        MedicoDAO dao = new MedicoDAO();
        List<Medico> lista = dao.listarTodos();

        for (Medico m : lista) {
            comboMedico.addItem(m.getNome());
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        comboMedico = new javax.swing.JComboBox<>();
        txtData = new javax.swing.JTextField();
        txtHora = new javax.swing.JTextField();
        btnAgendar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Agendar Consulta");
        setResizable(false);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20)); 
        lblTitulo.setText("Agendar Consulta");

        comboMedico.setBorder(javax.swing.BorderFactory.createTitledBorder("Selecione o Médico"));
        txtData.setBorder(javax.swing.BorderFactory.createTitledBorder("Data (dd/mm/aaaa)"));
        txtHora.setBorder(javax.swing.BorderFactory.createTitledBorder("Hora (hh:mm)"));

        btnAgendar.setText("Agendar");
        btnAgendar.addActionListener(evt -> agendar());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblTitulo)
                        .addComponent(comboMedico, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtData)
                        .addComponent(txtHora)
                        .addComponent(btnAgendar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(lblTitulo)
                    .addGap(20)
                    .addComponent(comboMedico, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20)
                    .addComponent(btnAgendar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void agendar() {
        JOptionPane.showMessageDialog(this, "Consulta agendada com sucesso!");
        dispose();
    }

    private javax.swing.JButton btnAgendar;
    private javax.swing.JComboBox<String> comboMedico;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtData;
    private javax.swing.JTextField txtHora;
}
