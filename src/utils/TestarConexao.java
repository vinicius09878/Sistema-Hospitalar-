import utils.Conexao;
import java.sql.Connection;

public class TestarConexao {
    public static void main(String[] args) {
        Connection con = Conexao.getConnection();
        if (con != null) {
            System.out.println("Conectado com sucesso!");
        } else {
            System.out.println("Falha na conexão!");
        }
    }
}
