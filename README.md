# LeiloesTDSat

Projeto de um sistema desktop para uma casa de leilões. A proposta é acompanhar os produtos pelo nome, valor e situação, desde o cadastro até a venda.

A tela inicial permite cadastrar produtos no MySQL e consultar todos os itens. A lista geral permite registrar uma venda e abrir a consulta exclusiva de vendidos.

## Tecnologias

- Java com Swing para as telas.
- Apache NetBeans e Apache Ant para edição e compilação.
- MySQL com JDBC e MySQL Connector/J 8.0.21 para a conexão.

## Configuração local

1. Abra o projeto no NetBeans com um JDK compatível com o nível de linguagem Java 18. A compilação foi testada com o JDK 23.
2. Coloque o arquivo `mysql-connector-java-8.0.21.jar` do material complementar na pasta `lib`.
3. No MySQL local, crie o banco vazio `uc11_antoniel_leiloes`, selecione-o e importe `uc11.sql` do material complementar uma única vez.
4. Use uma conta MySQL local com `SELECT`, `INSERT` e `UPDATE (status)` na tabela `produtos`. Defina `LEILOES_MYSQL_USUARIO` e `LEILOES_MYSQL_SENHA` no ambiente que inicia o NetBeans. Para outro esquema, defina também `LEILOES_MYSQL_BANCO`. A conexão usa a porta 3306 e exige TLS.
5. Como alternativa às variáveis, crie `.scartoni-leiloes/mysql.properties` na pasta pessoal do usuário. Salve em UTF-8, com acesso restrito, uma propriedade por linha: `usuario=seu_usuario`, `senha=sua_senha` e `banco=uc11_antoniel_leiloes`. Não inclua esse arquivo no projeto.
6. Execute com F6. Em `cadastroVIEW`, preencha nome e valor em reais inteiros positivos, sem símbolo ou centavos. Clique em **Salvar** e confira a confirmação. Em **Consultar Produtos**, o novo item deve aparecer com status `A Venda`. **Voltar** retorna ao cadastro.

## Registrar uma venda

Na tabela de produtos, selecione a linha de um item com status `A Venda`. Clique em **Vender** e confira o ID, o nome e o valor. **Cancelar** mantém o item disponível. **Confirmar venda** grava o status `Vendido` e atualiza a lista.

Clique em **Consultar Vendas** para ver somente os itens vendidos. Use **Voltar** para retornar à lista geral.
