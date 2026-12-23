import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class conectaDAO {
    public Connection connectDB() throws SQLException {
        String usuario = System.getenv("LEILOES_MYSQL_USUARIO");
        String senha = System.getenv("LEILOES_MYSQL_SENHA");
        String banco = System.getenv("LEILOES_MYSQL_BANCO");
        if (usuario == null && senha == null) {
            Path arquivo = Path.of(System.getProperty("user.home"), ".scartoni-leiloes", "mysql.properties");
            Properties local = new Properties();
            try (var leitor = Files.newBufferedReader(arquivo)) {
                local.load(leitor);
            } catch (IOException | IllegalArgumentException erro) {
                throw new SQLException("Confira o arquivo mysql.properties.", erro);
            }
            usuario = local.getProperty("usuario");
            senha = local.getProperty("senha");
            banco = local.getProperty("banco", banco);
        }
        if (banco == null) banco = "uc11_antoniel_leiloes";
        if (!banco.matches("[A-Za-z0-9_]+") || usuario == null || usuario.isBlank()
                || senha == null || senha.isBlank()) {
            throw new SQLException("Configuração do MySQL incompleta.");
        }
        String url = "jdbc:mysql://localhost:3306/" + banco
                + "?sslMode=REQUIRED&serverTimezone=America/Sao_Paulo&connectTimeout=5000&socketTimeout=10000";
        return DriverManager.getConnection(url, usuario, senha);
    }
}
