## Aula 01: Definiton of Ready e Definition of Done

### DOR - Definition of Ready

* Conceito do Desenvolvimento Ágil
* Representa todas as premissas necessárias para que a equipe inicie o desenvolvimento.

---

### Analogia

O que eu preciso já ter para começar a fazer uma sopa para o jantar?

* DOR de uma sopa:
    * Igredientes frescos: cenoura, tomate, abóbora e temperos;
    * Utensílios: panela, talhares;
    * Espaço limpo e organizado
    * fogão a gás

---

### Exemplo de DOR

* Histórias de Interface Gráfica com Protótipo Desenhado e Anexado.
* API de Parceiros com a URL da Documentação.
* Todos os itens com critérios de aceite
* Histórias devem ser INVEST;
* Histórias refinadas;
* Todos os itens acordados com a área de negócio.
* Arquitetura desenhada.

---

### DOD - Definition of Done

* Conceito do Desenvolvimento Ágil
* Representa todas as premissas necessárias para a que a equipe considere como entregue.

---

Exemplo: o que eu preciso para definir que a sopa está pronta?

* DOD de uma sopa:
    * Igredientes cozidos com a textura necessária;
    * Utilização de todos os igredientes: cenoura, tomate, abóbota e temperos;
    * Espaço limpo e organizado
    * Utilização de padrões de segurança alimentar;

---

###  Exemplo de DOD

* Cobertura de testes unidade mínima de 80%
* Testes automatizados dos critérios de aceitação;
* Todos os cenários de teste (funcionais e não funcionais) executados e aprovados
* Funcionalidade publicada em produção
* Documentação concluída

---

### Vantagens DOR e DOD

* Clareza de Expectativas
* Melhoria de Comunicação
* Prevenção de Retrabalho
* Melhoria da Qualidade

---

### Dicas extra

1. Identifique as pessoas interessadas
2. Analise o processo atual
3. Estimule o time a identificar os critérios que devem estar na DoR/DoD
4. Documente
5. Compartilhe

<br><br>
<div style="page-break-after: always;"></div>

## Aula 02: Product backlog

### O que é o Product Backlog

**Scrum Guide**

O Product backlog é uma lista emergente e ordenada do que é necessário para melhorar o produto. Esta lista é utilizada posteriormente na Sprint.

---

### Itens de Backlog

* Histórias de usuário
* Requisitos
* Bugs
* Melhorias
* Débitos Técnicos

---

### Importância do Backlog

* Auxilia e garante que a equipe trabalhe nas tarefas mais importantes, assegurando que o desenvolvimento do produto esteja alinhado com as necessidades dos stakeholders.

---


<br><br>
<div style="page-break-after: always;"></div>


## Aula 03: Épicos, histórias de usuário e tarefas

### O que é o épico

Um épico é um grande corpo de trabalho que precisa ser desenvolvido e que, geralmente, é muito grande ou complexo para ser concluído em um único ciclo de desenvolvimento.

---

* Desenvolver sistema de checkout para o e-commmercer:

    * Este épico abrange todo o processo de finalização da compra, desde o carrinho até o pagamento.

![alt text](imagens/image-52.png)

---

### Exemplos Histórias de Usuário

US001: Como cliente, quero adicionar itens ao meu carrinho de compras, para que eu possa revisá-los antes de finalizar a compra.

US002: Como cliente, quero finalizar minha compra usando diferentes métodos de pagamento, para que eu possa escolher o que melhor me atende.

US003: Como cliente, quero calcular o ferete para o meu endereço antes de finalizar a compra, para que eu possa saber o custo total do pedido.


---

### O que significa tarefa?

As tarefas são unidades detalhadas de trabalho que precisam ser concluídas para atingir os objetivos descritos nas histórias de usuário. Elas representam etapas e ações individuais.

---

### Exemplos de tarefas

1.  Como cliente, quero adicionar itens ao meu carrinho de compras, para que eu possa revisá-los antes de finalizar a compra.

    * Desenvolver funcionalidade para adicionar itens ao carrinho
    * Implementar visualização do carrinho de compras
    * Criar botão para editar quantidade dos itens no carrinho
    * Executar teste de performance
    * Criar automação de teste do carrinho

![alt text](imagens/image-53.png)

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 04: Histórias de usuário e critérios de aceitação

### O que significa história de usuário?

O propósito de uma história de usuário é articular como um pedaço de trabalho entregará um valor específico de volta ao cliente.

---

### O que é critério de aceitação?

Os critérios de aceitação definem as condições que precisam ser atendidas para que a história seja considerada concluída.

---

### Construindo a história de usuário

I - **independente**: a história não deve depender diretamente de outra.
N - **negociável**: dever ser flexível para ajustes durante o desenvolvimento.
V - **valiosa**
E - **estimável**: deve ser possível estimar o esforço para realizá-la
S - **simples**: deve ser somples o suficiente para ser concluída em uma sprint
T - **Testável**: precisa ser testável para verificar se os critérios de aceitação foram atendidos

---

### Construindo a história de Usuário

* **História de usuáario**
    * Como cliente,
    Quero escolher a forma de envio durante o processo de finaliação de compra e visualizar o valor total autalizado,
    Para que eu possa ter clareza dos custos totais antes de finalizar a compra.

A história é invest? Essa funcionalidade é independente? É possível negociar em caso de mudança? Vai entregar varlot para o usuário? É possível estimar? Fazer em uma sprint? testar?

---

### Constrindo os critérios de aceite

* **Critérios de aceite**
    * O usuário pode escolher entre diferentes métodos de envio, com base em prazos e custos
    * O sistema deve exibir o valor do frete de acordo com a opção de envio selecionada
    * O valor total da compra (incluindo o frete) é atualizado e exibido automaticamente
    * O usuário pode prosseguir para a seleção do método de pagamento após escolher a forma de envio. 

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 05: Principais métricas ágeis

### Métricas Ágeis

* Proporcionam insights sobre a produtividade nos diferentes estágios de desenvolvimento.
* Ajuda a avaliar a qualidade de um produto e nonitorar o desempenho da equipe.

---

### Principais Métricas:

* Velocidade (velocity)
    * Mede a quantidade de trabalho que a equipe consegue concluir em uma sprint. É calculada somando o número de pontos de história ou tarefas concluídas.
    ![alt text](imagens/image-54.png)
---

* Lead Time
    * Mede o **tempo total** que uma tarefa ou item de trabalho leva para ser concluído desde o momento em que é solicitada até a sua entrega. encloba **todo o clico de vida do item**, incluindo o tempo de espera.
     ![alt text](imagens/image-55.png)
---

* Cycle time
    * Mede o **tempo** que uma equipe leva para concluir uma tarefa, desde o momento em que começa a trabalhar nela até sua conclusão. O objetivo é acompanhar a **duração do ciclo de vida** de um item de trabalho
    ![alt text](imagens/image-56.png)
---

* Throughput
    * Quantidade de itens de trabalho (como histórias de usuário, bugs, tarefas) que são concluídos em um determinado período.
    ![alt text](imagens/image-57.png)
---

* Criados vs resolvido
    * Criados versus resolvidos podem ser usados para mostrar a diferença entre o número de pendências criadas e o número de pendencias solucionadas ao longo do tempo.
    ![alt text](imagens/image-58.png)
---

