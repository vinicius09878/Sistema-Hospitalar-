package com.raven.form;

public class Panel_Action extends javax.swing.JPanel {

    private TableActionEvent event;
    private int row;

    public Panel_Action() {
        initComponents();
    }

    public void initEvent(TableActionEvent event, int row) {
        this.event = event;
        this.row = row;
    }

    public TableActionEvent getEvent() {
        return event;
    }

    public int getRow() {
        return row;
    }


    @SuppressWarnings("unchecked")
    private void initComponents() {//GEN-BEGIN:initComponents

        editar = new Buttons_Label.ActionButton();
        actionButton2 = new Buttons_Label.ActionButton();
        actionButton3 = new Buttons_Label.ActionButton();

        setBackground(new java.awt.Color(255, 255, 255));

        editar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/pen.png"))); // NOI18N
        editar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editarActionPerformed(evt);
            }
        });

        actionButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/eye.png"))); // NOI18N
        actionButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionButton2ActionPerformed(evt);
            }
        });

        actionButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/raven/icon/delete.png"))); // NOI18N
        actionButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(editar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(actionButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(actionButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(editar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(actionButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(actionButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }//GEN-END:initComponents

    private void editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editarActionPerformed
     if (event != null) {
            event.onEdit(row);
        }
    }//GEN-LAST:event_editarActionPerformed

    private void actionButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionButton2ActionPerformed
        if (event != null) {
            event.onView(row);
        }
    }//GEN-LAST:event_actionButton2ActionPerformed

    private void actionButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionButton3ActionPerformed
             if (event != null) {
            event.onDelete(row);
        }
    }//GEN-LAST:event_actionButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public Buttons_Label.ActionButton actionButton2;
    public Buttons_Label.ActionButton actionButton3;
    public Buttons_Label.ActionButton editar;
    // End of variables declaration//GEN-END:variables
}
