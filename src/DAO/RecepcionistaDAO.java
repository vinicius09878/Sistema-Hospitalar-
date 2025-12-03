package dao;

import model.Recepcionista;
import utils.Conexao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecepcionistaDAO {

    // =====================================================
    // SALVAR RECEPCIONISTA
    // =====================================================
    public void salvar(Recepcionista r) throws Exception {

        String sql = "INSERT INTO recepcionista "
                + "(nome, email, cpf, chave_acesso, telefone, senha, nascimento, endereco) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, r.getNome());
            stmt.setString(2, r.getEmail());
            stmt.setString(3, r.getCpf());
            stmt.setString(4, r.getChaveAcesso());
            stmt.setString(5, r.getTelefone());
            stmt.setString(6, r.getSenha());

            if (r.getNascimento() != null) {
                stmt.setDate(7, Date.valueOf(r.getNascimento()));
            } else {
                stmt.setNull(7, Types.DATE);
            }

            stmt.setString(8, r.getEndereco());

            stmt.executeUpdate();

            // Criar usuário automaticamente
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);

                String sqlUser = "INSERT INTO usuarios "
                        + "(email, senha, tipo, referencia_id) VALUES (?, ?, ?, ?)";

                try (PreparedStatement stmtU = con.prepareStatement(sqlUser)) {
                    stmtU.setString(1, r.getEmail());
                    stmtU.setString(2, r.getSenha());
                    stmtU.setString(3, "RECEP");
                    stmtU.setInt(4, id);
                    stmtU.executeUpdate();
                }
            }
        }
    }

    // =====================================================
    // LISTAR TODOS
    // =====================================================
    public List<Recepcionista> listarTodos() {
        List<Recepcionista> lista = new ArrayList<>();

        String sql = "SELECT * FROM recepcionista ORDER BY nome";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(map(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // =====================================================
    // BUSCAR POR NOME OU CPF
    // =====================================================
    public List<Recepcionista> buscarPorNomeOuCPF(String texto) {
        List<Recepcionista> lista = new ArrayList<>();
        String sql = "SELECT * FROM recepcionista WHERE LOWER(nome) LIKE ? OR cpf LIKE ? ORDER BY nome";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            String filtro = "%" + texto.toLowerCase() + "%";
            stmt.setString(1, filtro);
            stmt.setString(2, "%" + texto + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add(map(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // =====================================================
    // BUSCAR POR ID (para edição ou visualização)
    // =====================================================
    public Recepcionista buscarPorId(int id) {
        String sql = "SELECT * FROM recepcionista WHERE id=?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return map(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // =====================================================
    // ATUALIZAR RECEPCIONISTA
    // =====================================================
    public void atualizar(Recepcionista r) throws Exception {
        String sql = "UPDATE recepcionista SET "
                + "nome=?, email=?, cpf=?, chave_acesso=?, telefone=?, senha=?, nascimento=?, endereco=? "
                + "WHERE id=?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, r.getNome());
            stmt.setString(2, r.getEmail());
            stmt.setString(3, r.getCpf());
            stmt.setString(4, r.getChaveAcesso());
            stmt.setString(5, r.getTelefone());
            stmt.setString(6, r.getSenha());

            if (r.getNascimento() != null) {
                stmt.setDate(7, Date.valueOf(r.getNascimento()));
            } else {
                stmt.setNull(7, Types.DATE);
            }

            stmt.setString(8, r.getEndereco());
            stmt.setInt(9, r.getId());

            stmt.executeUpdate();
        }
    }

    // =====================================================
    // DELETAR RECEPCIONISTA (RETORNA TRUE SE DELETADO)
    // =====================================================
    public boolean deletar(int id) {
        String sqlUser = "DELETE FROM usuarios WHERE referencia_id=? AND tipo='RECEP'";
        String sqlRecep = "DELETE FROM recepcionista WHERE id=?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmtUser = con.prepareStatement(sqlUser);
             PreparedStatement stmtRecep = con.prepareStatement(sqlRecep)) {

            stmtUser.setInt(1, id);
            stmtUser.executeUpdate();

            stmtRecep.setInt(1, id);
            int linhas = stmtRecep.executeUpdate();

            return linhas > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =====================================================
    // AUXILIAR: MONTAR OBJETO
    // =====================================================
    private Recepcionista map(ResultSet rs) throws Exception {
        Recepcionista r = new Recepcionista();

        r.setId(rs.getInt("id"));
        r.setNome(rs.getString("nome"));
        r.setEmail(rs.getString("email"));
        r.setCpf(rs.getString("cpf"));
        r.setChaveAcesso(rs.getString("chave_acesso"));
        r.setTelefone(rs.getString("telefone"));
        r.setSenha(rs.getString("senha"));

        Date d = rs.getDate("nascimento");
        if (d != null) r.setNascimento(d.toLocalDate());

        r.setEndereco(rs.getString("endereco"));

        return r;
    }
}
