# CRUD Java e MySQL no VS Code — Empresa A

Projeto completo baseado no material do SENAI/SC (Prof. Fernando Sagaz Melo), incluindo o CRUD no Terminal (`MenuProdutos`), a janela Swing (`TelaProdutos`) e os 4 desafios resolvidos no `ProdutoDAO`, `MenuProdutos` e `TelaProdutos`.

## Como usar

1. **Banco de dados:** Execute o script `banco_empresa_a.sql` no MySQL Workbench.
2. **Driver JDBC (`mysql-connector-j-*.jar`):** Copie o arquivo `.jar` do MySQL Connector/J para a pasta `lib/` dentro de `CrudProdutos/`.
3. **Senha do MySQL:** Ajuste a constante `SENHA` em `Conexao.java` (e `senha` em `TesteConexao.java`) conforme a senha do usuário `root` do seu computador.
4. **Execução:** Abra a pasta `CrudProdutos` no VS Code e execute `TesteConexao.java`, `MenuProdutos.java` ou `TelaProdutos.java`.

# Autor

Wesley Machado Boldt https://github.com/wesleymachadoboldt/CrudProdutos