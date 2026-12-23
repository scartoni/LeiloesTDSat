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

    public ArrayList<ProdutosDTO> listarProdutos() throws SQLException {
        var produtos = new ArrayList<ProdutosDTO>();
        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id";
        try (var banco = new conectaDAO().connectDB();
             var consulta = banco.prepareStatement(sql);
             var linhas = consulta.executeQuery()) {
            while (linhas.next()) {
                var produto = new ProdutosDTO();
                produto.setId(linhas.getBigDecimal("id").toBigIntegerExact());
                produto.setNome(linhas.getString("nome"));
                produto.setValor(linhas.getObject("valor", Integer.class));
                produto.setStatus(linhas.getString("status"));
                produtos.add(produto);
            }
        }
        return produtos;
    }
}
