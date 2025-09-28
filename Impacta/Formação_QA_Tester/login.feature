            Funcionalidade! Login de Usuário
            Eu como usuário do e-commerce
            Quero me autenticar na plataforma
            Para realizar compras.

            Cenário: Login com sucesso
            Dado que estou na página de login
            Quando eu insirir as credenciais válidas
            Então devo ser redirecionado para a página inicial.

            Cenário: Login com falha
            Dado que estou na página de login
            Quando eu insirir credenciais inválidas
            Então devo ver uma mensagem de erro indicando falha no login.

            Esquema: Login com credenciais inválidas
            Dado que estou na página de login
            Quando eu insirir o nome de usuário "<username>" e a senha "<password>"
            Então devo ver uma mensagem de erro indicando falha no login.

            Exemplos:
            | username          | password      |
            | "usuarioInvalido" | "senhaErrada" |
            | "outroUsuario"    | "123456"      |
            | ""                | "senha"       |
            | "usuario"         | ""            |

