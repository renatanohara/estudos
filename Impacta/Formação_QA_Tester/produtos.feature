            Funcionalidade: Adicionar Produtos
            Como um administrador de um e-commerce
            Quero adicionar novos produtos ao catálogo
            Para que os clientes possam visualizá-los e comprá-los

            Contexto:
            Dado que o administrador acesse a pagina de Adicionar Produtos

            @positivo @critico
            Cenário: Adicionar um produto com sucesso
            Quando preencher todos os campos obrigatórios com informações válidas
            E clicar no botão "Salvar"
            Então o produto deve ser adicionado ao catálogo

            @negativo
            Cenário: Tentar adicionar um produto sem preencher campos obrigatórios
            Quando não preencher ao menos um campo obrigatórios
            E clicar no botão "Salvar"
            Então uma mensagem de erro deve ser exibida

            @negativo
            Cenário: Adicionar um produto com SKU duplicado
            Quando preencher todos os campos obrigatórios
            E o sku ja estiver cadastrado
            E clicar no botão "Salvar"
            Então uma mensagem de erro deve ser exibida indicando que o SKU já está em uso

            @positivo   
            Cenário: Adicionar um produto com dados específicos
            Quando preencher o campo "Nome do Produto" com "Camiseta Azul"
            E preencher o campo "Descrição" com "Camiseta 100% algodão, tamanho M"
            E preencher o campo "Preço" com "49.90"
            E preencher o campo "SKU" com "CAM-AZ-001"
            E clicar no botão "Salvar"
            Então o produto "Camiseta Azul" deve ser adicionado ao catálogo com as informações corretas

            @positivo
            Esquema do cenario: Adicionar um produto com diferentes categorias
            Quando preencher o campo "Nome do Produto" com "<nome>"
            E preencher o campo "Descrição" com "<descrição>"
            E preencher o campo "Preço" com "<preço>"
            E preencher o campo "SKU" com "<sku>"
            E selecionar a categoria "<categoria>"
            E clicar no botão "Salvar"
            Então o produto "<nome>" deve ser adicionado ao catálogo na categoria "<categoria>"

            Exemplos:
            | nome            | descrição                          | preço  | sku        | categoria   |
            | Camiseta Azul   | Camiseta 100% algodão, tamanho M   | 49.90  | CAM-AZ-001 | Roupas      |
            | Tênis Esportivo | Tênis confortável para corrida     | 199.90 | TEN-ES-002 | Calçados    |
            | Mochila Escolar | Mochila resistente, capacidade 20L | 89.90  | MOC-ES-003 | Acessórios  |
            | Relógio Digital | Relógio à prova d'água             | 149.90 | REL-DI-004 | Eletrônicos |
            | Livro de Ficção | Romance best-seller                | 39.90  | LIV-FI-005 | Livros      |