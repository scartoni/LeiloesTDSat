import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {
    public void cadastrarProduto(ProdutosDTO produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, 'A Venda')";
        try (var banco = new conectaDAO().connectDB();
             var inserir = banco.prepareStatement(sql)) {
            inserir.setString(1, produto.getNome());
            inserir.setInt(2, produto.getValor());
            if (inserir.executeUpdate() != 1) {
                throw new SQLException("Registro não confirmado.");
            }
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        return new ArrayList<>();
    }
}
