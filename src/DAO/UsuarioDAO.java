package DAO;

import java.sql.*;
import utils.Conexao;

public class UsuarioDAO {

    /**
     * Autentica o usuário no sistema.
     * @param email Email do usuário
     * @param senha Senha do usuário
     * @return tipo do usuário ("ADMIN", "MEDICO", "PACIENTE") ou null se login inválido
     */
    public String autenticar(String email, String senha) {
        String sql = "SELECT tipo, referencia_id FROM usuarios WHERE email = ? AND senha = ?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String tipo = rs.getString("tipo"); // ADMIN, MEDICO, PACIENTE
                int referenciaId = rs.getInt("referencia_id"); // caso queira usar em telas específicas
                return tipo;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // login inválido
    }

    /**
     * Recupera dados completos do usuário por email
     * @param email Email do usuário
     * @return ResultSet com dados do usuário, ou null se não encontrado
     */
    public ResultSet buscarUsuario(String email) {
        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try {
            Connection con = Conexao.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, email);
            return stmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Método para criar usuário (exemplo de insert)
     */
    public boolean criarUsuario(String nome, String email, String senha, String tipo, int referenciaId) {
        String sql = "INSERT INTO usuarios (nome, email, senha, tipo, referencia_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3, senha);
            stmt.setString(4, tipo);
            stmt.setInt(5, referenciaId);

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
