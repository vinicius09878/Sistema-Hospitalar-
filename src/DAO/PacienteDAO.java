package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Paciente;
import utils.Conexao;

public class PacienteDAO {

    // ============================================================
    //   SALVAR PACIENTE + CRIAR USUÁRIO AUTOMÁTICO
    // ============================================================
    public void salvar(Paciente paciente) throws Exception {

        String sqlPaciente = "INSERT INTO pacientes (nome, email, cpf, telefone, endereco, senha, nascimento) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmtPaciente = con.prepareStatement(sqlPaciente, Statement.RETURN_GENERATED_KEYS)) {

            // ========= SALVAR PACIENTE =========
            stmtPaciente.setString(1, paciente.getNome());
            stmtPaciente.setString(2, paciente.getEmail());
            stmtPaciente.setString(3, paciente.getCpf());
            stmtPaciente.setString(4, paciente.getTelefone());
            stmtPaciente.setString(5, paciente.getEndereco());
            stmtPaciente.setString(6, paciente.getSenha());

            if (paciente.getNascimento() != null) {
                stmtPaciente.setDate(7, new java.sql.Date(paciente.getNascimento().getTime()));
            } else {
                stmtPaciente.setNull(7, Types.DATE);
            }

            stmtPaciente.executeUpdate();

            // PEGAR ID GERADO
            ResultSet rs = stmtPaciente.getGeneratedKeys();
            int idGerado = 0;

            if (rs.next()) {
                idGerado = rs.getInt(1);
            }

            // ========= INSERIR NA TABELA USUÁRIOS =========
            String sqlUsuario = "INSERT INTO usuarios (email, senha, tipo, referencia_id) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement stmtUsuario = con.prepareStatement(sqlUsuario);
            stmtUsuario.setString(1, paciente.getEmail());
            stmtUsuario.setString(2, paciente.getSenha());
            stmtUsuario.setString(3, "PACIENTE");
            stmtUsuario.setInt(4, idGerado);

            stmtUsuario.executeUpdate();
        }
    }

    // ============================================================
    //   LISTAR TODOS
    // ============================================================
    public List<Paciente> listarTodos() {
        List<Paciente> lista = new ArrayList<>();
        String sql = "SELECT * FROM pacientes ORDER BY nome";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(criarPaciente(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ============================================================
    //   BUSCAR POR NOME OU CPF (PARA A PESQUISA NO HEADER)
    // ============================================================
    public List<Paciente> buscarPorNomeOuCPF(String texto) {
        List<Paciente> lista = new ArrayList<>();

        String sql = "SELECT * FROM pacientes "
                   + "WHERE LOWER(nome) LIKE ? OR cpf LIKE ? "
                   + "ORDER BY nome";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            String filtro = "%" + texto.toLowerCase() + "%";

            stmt.setString(1, filtro);
            stmt.setString(2, "%" + texto + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(criarPaciente(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ============================================================
    //   BUSCAR POR ID (para EDITAR e VER)
    // ============================================================
    public Paciente buscarPorId(int id) {
        String sql = "SELECT * FROM pacientes WHERE id = ?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return criarPaciente(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ============================================================
    //   ATUALIZAR PACIENTE
    // ============================================================
    public void atualizar(Paciente paciente) throws Exception {

        String sql = "UPDATE pacientes SET nome = ?, email = ?, cpf = ?, "
                + "telefone = ?, endereco = ?, nascimento = ? "
                + "WHERE id = ?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getEmail());
            stmt.setString(3, paciente.getCpf());
            stmt.setString(4, paciente.getTelefone());
            stmt.setString(5, paciente.getEndereco());

            if (paciente.getNascimento() != null) {
                stmt.setDate(6, new java.sql.Date(paciente.getNascimento().getTime()));
            } else {
                stmt.setNull(6, Types.DATE);
            }

            stmt.setInt(7, paciente.getId());

            stmt.executeUpdate();
        }
    }

    // ============================================================
    //   DELETAR PACIENTE
    // ============================================================
    public void deletar(int id) {
        String sql = "DELETE FROM pacientes WHERE id = ?";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ============================================================
    //   MÉTODO AUXILIAR PARA CRIAR PACIENTE A PARTIR DO RESULTSET
    // ============================================================
    private Paciente criarPaciente(ResultSet rs) throws Exception {
        Paciente p = new Paciente();

        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setEmail(rs.getString("email"));
        p.setCpf(rs.getString("cpf"));
        p.setTelefone(rs.getString("telefone"));
        p.setEndereco(rs.getString("endereco"));
        p.setSenha(rs.getString("senha"));

        Date data = rs.getDate("nascimento");
        if (data != null) {
            p.setNascimento(new java.util.Date(data.getTime()));
        }

        return p;
    }
}
