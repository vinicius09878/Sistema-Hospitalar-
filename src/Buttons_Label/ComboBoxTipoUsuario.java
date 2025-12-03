package Buttons_Label;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.UIManager;

public class ComboBoxTipoUsuario extends JComboBox<String> {

    public ComboBoxTipoUsuario() {
        super();
        carregarOpcoes();
        UIManager.put("ComboBox.noActionEventOnSetSelectedIndex", true);

        // Remove o placeholder ao selecionar algo válido
        this.addActionListener(e -> removerPlaceholder());
    }

    private void carregarOpcoes() {
        String[] tipos = {
            "Tipo de Usuario",   // placeholder
            "Administrador",
            "Paciente",
            "Medico",
            "Recepcionista"      // ⬅ adicionado
        };

        setModel(new DefaultComboBoxModel<>(tipos));
    }

    private void removerPlaceholder() {
        String item = (String) getSelectedItem();

        if (item == null) return;

        // Se o usuário selecionar um tipo válido → remove o placeholder
        if (!item.equals("Tipo de Usuario")) {
            DefaultComboBoxModel<String> model = (DefaultComboBoxModel<String>) getModel();

            if (model.getIndexOf("Tipo de Usuario") != -1) {
                model.removeElement("Tipo de Usuario");
            }
        }
    }

    public String getTipoSelecionado() {
        String item = (String) getSelectedItem();

        if (item == null || item.equals("Tipo de Usuario")) {
            return null; // nenhum tipo válido selecionado
        }

        return item;
    }
}
