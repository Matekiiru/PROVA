# Loja Web

**Aluno:** Matheus de Lima Burin

E-commerce em Java EE 8 (Servlets, JSP, Filters, Listeners) com PostgreSQL.

## Executar no Codespaces
1. Code > Codespaces > Create codespace (ou Ctrl+Shift+P > Rebuild Container).
2. A compilação, o PostgreSQL e o Tomcat sobem automaticamente.
3. Na aba Ports, abra a porta 8080 e confira se a visibilidade está Public.

## Credenciais de teste
carlos@email.com / 123456

## Endpoints
`/`, `/login`, `/logout` (POST), `/produtos`, `/carrinho`, `/checkout`, `/pedidos`

## Testar o fechamento do pedido
Faça login, adicione produtos, clique em Finalizar compra e em Confirmar pedido.
A página mostra o número do pedido e o carrinho fica vazio.

Para conferir no banco, em um terminal fora do container web, ou com um cliente PostgreSQL
(host `db`, banco `loja_web`, usuário `loja`, senha `loja123`):

    SELECT * FROM pedido;
    SELECT * FROM pedido_item;
