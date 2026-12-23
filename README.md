# LeiloesTDSat

Projeto de um sistema desktop para uma casa de leilões. A proposta é acompanhar os produtos pelo nome, valor e situação, desde o cadastro até a venda.

Esta versão inicial reúne as telas de cadastro e listagem e a conexão com o banco. As operações de cadastro, consulta e venda ainda não estão implementadas.

## Tecnologias

- Java com Swing para as telas.
- Apache NetBeans e Apache Ant para edição e compilação.
- MySQL com JDBC e MySQL Connector/J 8.0.21 para a conexão.

## Configuração local

1. Abra o projeto no NetBeans com um JDK compatível com o nível de linguagem Java 18. A compilação foi testada com o JDK 23.
2. Coloque o arquivo `mysql-connector-java-8.0.21.jar` do material complementar na pasta `lib`.
3. No MySQL local, crie o banco vazio `uc11_antoniel_leiloes`, selecione-o e importe `uc11.sql` do material complementar uma única vez.
4. Defina `LEILOES_MYSQL_USUARIO` e `LEILOES_MYSQL_SENHA` no ambiente que inicia o NetBeans. A conexão usa a porta 3306 e exige TLS. Não grave credenciais no projeto.
5. Para visualizar o formulário inicial, execute o arquivo `src/cadastroVIEW.java`.
