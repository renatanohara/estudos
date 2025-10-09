## Aula 01: Introdução BDD - Desenvolvimento orientado a comportamento

### O que é o BDD?

* Behavior Driven Development (Desenvolvimento orientado a comportamento)
* É uma abordagem para desenvolvimento de software que se baseia em **comportamentos** do usuário ou do sistema;
* Derivado do TDD (Test Driven Development).

---

### TDD

**Test-Driven Developmen** é uma prática de desenvolvimento de softare onde os testes são escritos antes do código de produção.

![alt text](imagens/image-59.png)

---

**TDD**: Se concentra na funcionalidade do código e nos testes de unidade.

**BDD**: Foca no comportamento do sistema do ponto de vista do usuário final.

---

1. Ideia inicial:
O usuário (cliente ou área de negócio) apresenta uma ideia ou necessidade.

2. Discussão em equipe:
O devTeam se junta para conversar sobre como desenvolver uma solução, incluindo desenvolvedores, testadores e analstas de negócios (ou Producct Owner).

3. Elaboração de requisitos: 
Juntos, elaboram os requisitos, passando pelo refinamento detalhado até a planning. Daqui saem oscritérios de aceitação.

    **Técnica dos "3 amigos":** é uma abordaagem colaborativa onde três principais papéis se reúnem para discutir e fefinar histórias de usuário e requisitos. Normalmente, Dev, WA e PO.

4. Definição dos cenários:
Criam cenários de uso claros e específicos usando a liguagem Gherkin (dado, Quando, Então...), que descrevem o comportamento esperado dosistema.

5. Desenvolvimento
O cenário guiam tanto o desenvolvimento quanto os tests, garantindo que o comportamento desejado esteja sempre em foco.

6. Automação dos cenários
Esses cenários são utilizados como base para a automação de testes, assegurando que cada comportamento descrito seja validado.

7. Validação
Os usuárips utiliam os cenários para validaro produto pronto, confirmando se o comportamento atende às expectativas.


<br><br>
<div style="page-break-after: always;"></div>

## Aula 02: Gherkin - A escrita do BDD

### O que é o GHERKIN

Gherkin  é uma linguagem criada especificamente para descrições de comportamento, removendo os detalhes da lógica de programção e focando no comportamento que uma funcionaliade deve ter.

Um arquivo Gherkin contém:

* **Título da Funcionalidade:** Define o nome da funcionalidade que está sendo descrita.
* **Descrição da funcionalidade:** Fornece um contexto adicional sobre a funcionalidade, explicando seu propósito e relevância.
* **Cenários**: Descrevem interações específicas do usuário com a funcionaldiade, detalhando como ela deve se comportar em diferentes situações.

---

### Estrutura do Gherkin

Cada arquivo é estruturado com:

* FUNCIONALIDADE: Descreve a ideia principal da funcionalidade a ser desenvolvida: 

    * **Eu como** usuário do sistema XYZ
    * **Quero** fazer tal coisa
    * **para* receber um resultado

Cada cenário é estruturado com:

* DADO (pré-requisitos:) Descrevem o estado incial ou as condições prévias necessárias para ocenário.
* QUANDO (ações): Detalham as ações ou eventos que ocorrem no cenário.
* ENTÃO (resultado esperado): Especificam o comportamento esperado ou o resultado após as ações serem executadas.

---

**GHERKIN NÃO É UM CASO DE TESTE!**
* O Gherkn descreve o comportamento do sistema de forma **declaravira**, não **imperativa** como um caso de teste.
* Deve fornecer uma visão clara e concisa dos cenários de uso.

![alt text](imagens/image-60.png)

![alt text](imagens/image-61.png)

![alt text](imagens/image-62.png)

---

### Conclusão

* Imperativo: Detalha cada passo e cada campo específico que o usuário precisa preencher, destando a complecidade e a quantiadade de informações necessárias.

* Declarativo: Foca no "comportamento" esperado ao fornecer todas as informações necessárias, simplificando a descrição e tornando-a mais fácil de entender e manter.

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 03: Escrita de cenários em Gherkin

**Funcionalidade: Adicionar Produtos**

COMO um administrador de um e-commercer,

QUERO adicionar novos produtos ao catálogo,

PARA que os clientes possam comprá-los

---

**Regras de negócio**

* RN01: Qando o administrador acessar a página de adcionar produtos, e fizer a autentação com usuário admin, deve ser exibido um formulário para entrada de dados do produto.

* RN02: Quando o administrador preencher todos oscampos obrigatórios e salvar, o sistema deve adicionar o produto ao catálogo e exibir uma mensagem de sucesso. 

* RN03: Quando o administrador não preencher um campo obrigatório e tentar salvar, o siteam deve exibir uma mensagem de erro informando sobre o campo faltante.

* RN04: Quando a administrador tentar adicionar um produto com um SKU (código de produto) que já existe, o sistema deve exibir uma mensagem de erro informando que o SKU já existe.

---

### Cenário em Gherkin

Baseado na: RN01: Qando o administrador acessar a página de adcionar produtos, e fizer a autentação com usuário admin, deve ser exibido um formulário para entrada de dados do produto.

**Cenário**: Entrar na página Adicionar Produtos

DADO que acesse a página de adicionar produtos,

QUANDO autenticar com usuario admin,

ENTAO deve isualizar um formulário para entrada de dados do produto.

---

Baseado na: RN02: Quando o administrador preencher todos oscampos obrigatórios e salvar, o sistema deve adicionar o produto ao catálogo e exibir uma mensagem de sucesso. 

**Cenário:** Adicioanr um produto com todos os campos obrigatórios.

DADO que acesse a página de adicioanr produtos

QUANDO preencher todos os campos obrigatórios

E salvar o produto

ENTAO o produto deve ser adicionado ao catálogo.

---

Baseado na: RN03: Quando o administrador não preencher um campo obrigatório e tentar salvar, o siteam deve exibir uma mensagem de erro informando sobre o campo faltante.

**Cenário**: Adicionar um produto com campo obrigatório faltando

DADO que acesse a página de adicionar produtos

QUANDO não preencher um campo obrigatório 

E tentar salvar o produto

ENTAO deve exibir uma mensagem de erro informando sobre o campo faltante.


---

Baseado na: RN04: Quando a administrador tentar adicionar um produto com um SKU (código de produto) que já existe, o sistema deve exibir uma mensagem de erro informando que o SKU já existe.


**Cenário:** Adicionar um produto com SKU duplicado

DADO que acesse a página de adicionar produtos

QUANDO preencher todos os campos obrigatórios

E o SKU já existe no catálogo

ENTAO deve exibir uma mensagem de erro "SKU já existe"

---

### Cenário em Gherkin: com exemplos fixos

Quando se tem exemplos de massa de dados para inserir:

**Cenário**: Adicionar produtos com todos os campos obrigatórios

DADO que acesse a página de adicionar produtos

QUANDO preencher os campos obrigatórios com "camiseta", "Camiseta Nerd", "50.99" e "DKU-001234"

ENTAO o produto deve ser adicionado ao catálogo.

---

### Cenário em Gherkin: Esquema do cenário

Quando s tem uma série de exemplos de massa de dados para inserir no cenário, que possam aumentar a cobertura. 

**Esquema do cenário:** Adicionar produto com todos os campos obrigatórios

DADO que acesse a página de adicionar produtos

QUANDO preencher os campos obrigatórios com <nome>, <descrição>, <preço> e <SKU>

ENTAO o produto deve ser adicionado ao catálogo.

Exemplos:

|  **nome**   |  **descrição** |  **preço** |  **SKU**  |
|---|---|---|---|
| "Camiseta"  | "Desc 1"  | "50.99"  | SKU-00123  | 
|  "Caneca" | " "  | "1.000"  | SKU-00456  | 


---

### Contexto

observe que todos os cenários começam do mesmo jeito "DADO que acesse a página de adicionar produtos"

Para otimizar a escrita dos testes, podemos colocar esse passo em comum como "contexto" dos cenários de teste, ficanod desta forma:

![alt text](imagens/image-63.png)



<br><br>
<div style="page-break-after: always;"></div>

## Aula 04: Hands-on: Escrevendo Gherkin no VScode

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 05: Cucumber - Ferramenta de apoio ao BDD

### O que é Cucumber?

* É uma ferramenta de software que facilita o Desenvolvimento orientado a comportamento (BDD - Behavior-Driven-Development);
* Ele permite que você escreva testes que são facilmente commpreensíveis por todas as partes interessadas do projeto, usando linguagem Gherkin.

---

### Características do Cucumber:

* Cucumber utiliza a linguagem Gherkin para definir cenários de testes.
* Permite automação de testes escritos em Gherkin.
* Suporta diversas linguagens de programação.
* Favorece a colaboração entre desenvolvedores, testadores e analistas.
* Oferece feedback rápido ao integrar testes em pipelines de CI/CD.

---

### Palavras reservadas

* Feature
* Scenario
* Given
* When
* Then
* And
* Scenario Outiline
* Bacground
* Examples

---

### Hands-on

#language: pt

Funcionalidade: Calculadora
Como não sei fazer conta de cabeça
Quero usar a calculadora do sistema
Para obter os resultados corretos

Cenário: Soma de dois números
Dado que acesse a calculadora
Quando eu somar 2 + 3
Então o resultado da soma dever ser 5



---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 06: Critérios de aceitação em Gherkin

* **História de usuáario**
    * Como cliente,
    Quero escolher a forma de envio durante o processo de finaliação de compra e visualizar o valor total autalizado,
    Para que eu possa ter clareza dos custos totais antes de finalizar a compra.

---

* **Critérios de aceite**
    * O usuário pode escolher entre diferentes métodos de envio, com base em prazos e custos
    * O sistema deve exibir o valor do frete de acordo com a opção de envio selecionada
    * O valor total da compra (incluindo o frete) é atualizado e exibido automaticamente
    * O usuário pode prosseguir para a seleção do método de pagamento após escolher a forma de envio. 

---

* **Critérios com Gherkin:**

1. O usuário pode escolher entre diferentes métodos de envio, com base em prazos e custos.

* **Cenário**: Exibir opções de envio com prazos e custos
   * **Dado** que o usuário está na tela de checkout
   * **Quando** visualiza as opções de envio
   * **Então** o sistema deve exibir diferentes métodos de envio, indicando o prazo de entrega e o custo de cada opção.

---
* **Esquema do Cenário:** Exibir opções de envio com prazos e custos
    * **Dado** que o usuário está na tela de checkout
    * **Quando** o cliente visualiza as <Opções de envio>
    * **Então** O sistema deve exibir os diferentes <prazos> e <custos> correspondentes a cada opção de envio.

---

Exemplos:


|  Opções de envio | prazos | custos | 
| ------------- | ------------- | ------------- |
| Envio Padrão  | 5 a 7 dias  | R$ 10,00 |
| Envio Prioritário | 1 dia útil | R$ 30,00 |
| Retirada na Loja  | Imediato  | R$ 0,00 |

---

3. O sistema deve exibir o valor do frete de acordo com a opção de envio selecionada

* **Cenário:** Exibir o valor do frete de acordo com a opção de envio selecionada
    * **Dado** que o usuário está na tela de checkout com opções de envio exibidas
    * **Quando** seleciona um método de envio
    * **Então** o sistema deve exibir o valor do frete correspondente ao mpetodo de envio selecionado

---

3. O valor total da compra (incluindo frete) é atualizado e exibido automaticamente.

* **Cenário:** Atualizar e exibir o valor total da compra automaticamente ao incluir o frete

    * **Dado** que o usuário está na tela de checkout com um método de envio selecionado
    * **Quando** o sistema exibe o valor do frete
    * **Então** o valor total da compra, incluindo o frete, deve ser atualizado automaticamente.

---

4. O usuário pode prosseguir para a seleção do método de pagamento após escolher a forma de envio

@Positivo
* **Cenário:** Prosseguir para seleção do método de pagamento
    * **Dado** que o usuário está na tela de checkout com um método de envio selecionado
    * **Quando** confirma a seleção do método de envio
    * **Então** o sistema deve permitir que o usuário prossiga para a tela de seleção do método de 
    
@negativo
* **Cenário:** Impedir prosseguimento para seleção de pagamento sem escolher método de envio
    * **Dado** que o usuário está na tela de checkout **sem** um método de envio selecionado
    * **quando** tenta prosseguir para tela de seleção do método de pagamento
    * **entao** o sistema deve exibir a mensagem "Por favor, selecione um método de envio"
    * **E** não deve permitir que o usuároo avance para a tela de seleção do método de pagamento.