import java.math.BigInteger;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {
    public boolean venderProduto(BigInteger id) throws SQLException {
        if (id == null || id.signum() <= 0 || id.bitLength() > 64) {
            throw new IllegalArgumentException("ID inválido.");
        }
        // Verificar a disponibilidade no UPDATE também protege contra vendas simultâneas.
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status = 'A Venda'";
        try (var banco = new conectaDAO().connectDB();
             var venda = banco.prepareStatement(sql)) {
            venda.setBigDecimal(1, new BigDecimal(id));
            return venda.executeUpdate() == 1;
        }
    }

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
        return consultar("SELECT id, nome, valor, status FROM produtos ORDER BY id");
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() throws SQLException {
        return consultar("SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido' ORDER BY id");
    }

    private ArrayList<ProdutosDTO> consultar(String sql) throws SQLException {
        var produtos = new ArrayList<ProdutosDTO>();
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
