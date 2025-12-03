package dao;

import model.Administrador;
import utils.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdministradorDAO {

    // ============================================================
    // SALVAR ADMINISTRADOR + CRIAR USUÁRIO
    // ============================================================
    public void salvar(Administrador a) throws Exception {
        String sqlAdm = "INSERT INTO administrador "
                + "(nome, email, cpf, chave_acesso, telefone, senha, nascimento, endereco) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sqlAdm, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, a.getNome());
            stmt.setString(2, a.getEmail());
            stmt.setString(3, a.getCpf());
            stmt.setString(4, a.getChaveAcesso());
            stmt.setString(5, a.getTelefone());
            stmt.setString(6, a.getSenha());

            if (a.getNascimento() != null) {
                stmt.setDate(7, Date.valueOf(a.getNascimento()));
            } else {
                stmt.setNull(7, Types.DATE);
            }

            stmt.setString(8, a.getEndereco());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int adminId = rs.getInt(1);

                // Inserir usuário vinculado
                String sqlUser = "INSERT INTO usuarios (email, senha, tipo, referencia_id) "
                               + "VALUES (?, ?, ?, ?)";

                try (PreparedStatement stmtUser = con.prepareStatement(sqlUser)) {
                    stmtUser.setString(1, a.getEmail());
                    stmtUser.setString(2, a.getSenha());
                    stmtUser.setString(3, "ADMIN");
                    stmtUser.setInt(4, adminId);
                    stmtUser.executeUpdate();
                }
            }
        }
    }

    // ============================================================
    // LISTAR TODOS
    // ============================================================
    public List<Administrador> listarTodos() {
        List<Administrador> lista = new ArrayList<>();
        String sql = "SELECT * FROM administrador";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Administrador a = new Administrador();

                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setEmail(rs.getString("email"));
                a.setCpf(rs.getString("cpf"));
                a.setChaveAcesso(rs.getString("chave_acesso"));
                a.setTelefone(rs.getString("telefone"));
                a.setSenha(rs.getString("senha"));

                Date d = rs.getDate("nascimento");
                if (d != null) {
                    a.setNascimento(d.toLocalDate());
                }

                a.setEndereco(rs.getString("endereco"));

                lista.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ============================================================
    // LOGIN ADMIN → retorna objeto Administrador se OK
    // ============================================================
    public Administrador login(String email, String senha) {
        String sql = "SELECT * FROM administrador WHERE email = ? AND senha = ?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Administrador a = new Administrador();

                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setEmail(rs.getString("email"));
                a.setSenha(rs.getString("senha"));

                return a; // login válido
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // login inválido
    }
}
