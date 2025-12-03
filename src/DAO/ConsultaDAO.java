package DAO;

import java.sql.*;
import utils.Conexao;
import model.Consulta;

public class ConsultaDAO {

    public boolean agendarConsulta(Consulta c) {
        String sql = "INSERT INTO consulta (id_paciente, id_medico, id_recepcionista, data_consulta, hora, observacao) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, c.getIdPaciente());
            stmt.setInt(2, c.getIdMedico());
            stmt.setInt(3, c.getIdRecepcionista());
            stmt.setDate(4, Date.valueOf(c.getData()));
            stmt.setTime(5, Time.valueOf(c.getHora()));
            stmt.setString(6, c.getObservacao());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ResultSet listarConsultasMedico(int idMedico) {
        String sql = "SELECT * FROM consulta WHERE id_medico = ?";

        try {
            Connection con = Conexao.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idMedico);
            return stmt.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ResultSet listarConsultasPaciente(int idPaciente) {
        String sql = "SELECT * FROM consulta WHERE id_paciente = ?";

        try {
            Connection con = Conexao.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, idPaciente);
            return stmt.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
