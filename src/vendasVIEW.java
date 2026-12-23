import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JDialog {
    private final JLabel titulo = new JLabel("Consultando vendas...");
    private final JTable vendas = new JTable();
    private final JButton voltar = new JButton("Voltar");

    public vendasVIEW(JFrame janela) {
        super(janela, "LeiloesTDSat | Vendas", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel painel = new JPanel(new BorderLayout(12, 16));
        painel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 18f));
        painel.add(titulo, BorderLayout.NORTH);
        vendas.setModel(new DefaultTableModel(new String[]{"ID", "Nome", "Valor (R$)", "Status"}, 0) {
            @Override public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        });
        vendas.getAccessibleContext().setAccessibleName("Produtos vendidos");
        vendas.getColumnModel().getColumn(1).setPreferredWidth(230);
        vendas.setRowHeight(26);
        vendas.setPreferredScrollableViewportSize(new Dimension(540, 220));
        painel.add(new JScrollPane(vendas), BorderLayout.CENTER);
        JPanel rodape = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        voltar.addActionListener(e -> dispose());
        rodape.add(voltar);
        painel.add(rodape, BorderLayout.SOUTH);
        setContentPane(painel);
        getRootPane().setDefaultButton(voltar);
        pack();
        setLocationRelativeTo(janela);
        carregarVendas();
    }

    private void carregarVendas() {
        new SwingWorker<List<ProdutosDTO>, Void>() {
            @Override protected List<ProdutosDTO> doInBackground() throws SQLException {
                return new ProdutosDAO().listarProdutosVendidos();
            }

            @Override protected void done() {
                if (!isDisplayable()) return;
                try {
                    var produtos = get();
                    var modelo = (DefaultTableModel) vendas.getModel();
                    for (var produto : produtos) {
                        modelo.addRow(new Object[]{produto.getId(), produto.getNome(),
                            produto.getValor(), produto.getStatus()});
                    }
                    titulo.setText(produtos.isEmpty() ? "Nenhuma venda registrada"
                            : "Produtos vendidos: " + produtos.size());
                } catch (InterruptedException erro) {
                    Thread.currentThread().interrupt();
                    titulo.setText("Consulta interrompida.");
                } catch (ExecutionException erro) {
                    titulo.setText("Não foi possível consultar as vendas. Verifique o MySQL.");
                }
            }
        }.execute();
    }
}
