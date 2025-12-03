package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.Conexao;
import model.Medico;

public class MedicoDAO {

    // -----------------------------------------------------------
    // SALVAR MÉDICO
    // -----------------------------------------------------------
    public void salvar(Medico m) throws Exception {
        String sql = "INSERT INTO medico (nome, email, crm, telefone) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getEmail());
            stmt.setString(3, m.getCrm());
            stmt.setString(4, m.getTelefone());

            stmt.executeUpdate();
        }
    }

    // -----------------------------------------------------------
    // ATUALIZAR MÉDICO
    // -----------------------------------------------------------
    public boolean atualizar(Medico m) {
    String sql = "UPDATE medico SET nome = ?, email = ?, crm = ?, telefone = ? WHERE id = ?";

    try (Connection con = Conexao.getConnection();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, m.getNome());
        stmt.setString(2, m.getEmail());
        stmt.setString(3, m.getCrm());
        stmt.setString(4, m.getTelefone());
        stmt.setInt(5, m.getId());

        int linhas = stmt.executeUpdate();
        return linhas > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


    // -----------------------------------------------------------
    // BUSCAR POR NOME OU CRM
    // -----------------------------------------------------------
    public List<Medico> buscarPorNomeOuCRM(String filtro) {

        List<Medico> lista = new ArrayList<>();
        String sql = "SELECT * FROM medico WHERE nome LIKE ? OR crm LIKE ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            String search = "%" + filtro + "%";

            stmt.setString(1, search);
            stmt.setString(2, search);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medico m = new Medico();
                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setEmail(rs.getString("email"));
                m.setCrm(rs.getString("crm"));
                m.setTelefone(rs.getString("telefone"));
                lista.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // -----------------------------------------------------------
    // LISTAR TODOS
    // -----------------------------------------------------------
    public List<Medico> listarTodos() {

        List<Medico> lista = new ArrayList<>();
        String sql = "SELECT * FROM medico";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Medico m = new Medico();

                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setEmail(rs.getString("email"));
                m.setCrm(rs.getString("crm"));
                m.setTelefone(rs.getString("telefone"));

                lista.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // -----------------------------------------------------------
    // BUSCAR POR ID 
    // -----------------------------------------------------------
    public Medico buscarPorId(int id) {

        String sql = "SELECT * FROM medico WHERE id = ?";
        Medico m = null;

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                m = new Medico();
                m.setId(rs.getInt("id"));
                m.setNome(rs.getString("nome"));
                m.setEmail(rs.getString("email"));
                m.setCrm(rs.getString("crm"));
                m.setTelefone(rs.getString("telefone"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return m;
    }

    // -----------------------------------------------------------
    // DELETAR MÉDICO
    // -----------------------------------------------------------
    public void deletar(int idMedico) throws Exception {

        String sql = "DELETE FROM medico WHERE id = ?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, idMedico);
            stmt.executeUpdate();
        }
    }
}
