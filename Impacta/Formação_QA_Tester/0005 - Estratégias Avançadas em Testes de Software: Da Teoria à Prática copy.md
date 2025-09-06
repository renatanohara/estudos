## Aula 01: Planejamento de Testes

### O Plano de teste

Um plano de teste descreve os objetivos, recursos e os processos de um projeto de teste.

* Documenta os meios e o cronograma para atingir os objetivos do teste
* Ajuda a garantir que as atividades de teste realizadas atenderão aos critérios estabelecidos.
* Serve como um meio de comunicação com os membros da equipe e outros stakeholders
* Demonstra que os teses serguirão a política e a estratégia de testes existentes.

### O Conteúdo

* Contexto do teste
    * O escopo do teste, quais as partes do teste que vão ser testadas, dentro de qual cenário?
    * O que não vai ser testado? O que não vamos garantir ao final do teste
    * Quais bugs podem passar para produção e quais são críticos?
    * Quais são os critérios para que os testes passem com sucesso? Quais os critérios para os testes falharem?
    * Quais são nossas restrinções? Tempo, orçamento, mão de obra?

* Stakeholders
    * Quais sã oas funções, responsabilidades, necessidades de contratação e treinamento dos stakeholders envolvidos? 
    * Temos a necessidade contrtar um novo papel/cargo? Qual a justificativa para a nova contratação?
    * Será necessário disponibilizar algum treinamento?

Exemplos de papeis:

![alt text](image-23.png)

Exemplo de necessidade de contratação:

![alt text](image-24.png)

* Comunicação
    * Quais serão os meios de comunicações oficiais? Qual será a frequência?

* Riscos

    * Riscos do produto:
     * Falhas de funcionalidade
        * Quais funcionalidades são extremamente críticas e não podem ficar indisponíveis?

     * Desempenho:
        * Qual é o desempenho mínimo para atender ao cliente? Se o cliente precisa que o sistema aguente 100 usuário simultaneos, não podemos entregar um sitema qu aguenta apenas 40.

     * Segurança:
        * Quais são as exigências de segurança? Quais testes são necessários?

     * Compatibilidade:
        * Para quais dispositivos e versões o sitema tem que ter a compatibilidade garantida?


    * Riscos do projeto

        * Prazos
            * Qual é o nosso prazo de entrega? Como vamos fazer o acompanhamento para garantir que conseguiremos cumprir o prazo?

        * Recursos
            * Quais ferramentas e pessoas são nossos recursos. Se alguém entrar de férias, como será feito o repasse das tarefas? 

        * Comunicação
            * A comunicação é clara e eficiênte? A linguagem está adequada? 

        * Mudanlas de escopo
            * Como vamos nos adaptar as mudanças de requisitos? Vamos comprometer a qualidade para cumprir um prazo? Vamos atrasar a entrega para garantir qualdiade? Vamos tirar outra funcionalidade para não impactar no que foi planejado?

Exemplo de riscos:

![alt text](image-25.png)

* Estratégia de teste
    * Uma estratégia de teste de software é um plano de alto nível que descreve a abordagem e os princípios a serem seguidos para testar um sistema ou aplicação.
        * Objetivo do teste
        * Escopo do teste
        * Tipos de teste
        * Ambientes de testes
        * Ferramentas
        * Casos de teste
        * Gerenciamento de defeitos
        * Métricas

* Orçamento
    * Estimativa dos custos necessários para execução dos testes. Isso pode incluir saçrios da equipe, custos de ferramentas e licenças de software, infraestrutra, treinamentos.

Exemplos de custos:

![alt text](image-26.png)

* Cronograma
    * Um plano detalhado que define quando as atividades de teste ocorrerão, desde a preparação até a execução e encerramento dos testes.

Exemplo de cronograma:

![alt text](image-27.png)

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 02: Design de Casos de Teste

### Cenário de Teste

* Um cenário de teste é o caminho a ser seguido ou uma situação a ser testada.

* É um documento que descreve situações de teste que ajudam no trabalho do testador no momento de execução destes testes.

### Casos de teste

Um caso de teste é o cenário a ser executado para verificar se o que foi especificado está devidamente implementado.

**Baixo nível**: Um caso de teste com valores concretos de pré-condição, dados de entrada, resultados esperados e pós-condições, e descrição detalhada das ações (quando aplicáveis).

**Alto nível**: Um caso de teste com pré-condições abstratas, dados de entrada, resultados esperados, pós-condições e ações (quando aplicável).

#### Cenário de teste: estamos olhando para o funcionamento total de um fluxo/funcionalidade - Caso de teste: estamos olhando para o funcionamento isolado de uma fluxo/funcionalidae.

Então dentro de um cenário de teste é muito comum termos vários casos de teste.

### Template de casos de teste

* Identificação das condições de teste:
    * pré-condições
    * Pós-condições
    * critérios de aceitação
* Identificação dos casos de teste (o que testar)
* Detalhamento da massa de entrada e saída
* Especificação das configuraçẽos de ambiente
* Tipo de implementação do teste (manual/automatizada)
* Cronograma (fase em que o teste será realizado)
* Interdependências, caso exitam, entre os casos de teste.

![alt text](image-28.png)

Exemplo de história de usuário e casos de teste

![alt text](image-29.png)

![alt text](image-30.png)

![alt text](image-31.png)


**Boas práticas para escrever panos de teste**

**Efetivo:** Testar o que se plabejou testar;
**Economico:** sem passos de testes desnecessários
**Reutilizável:** Que possa ser repetido
**Rastreável**: Que possa identificar o requisito a ser testado
**Autoexplicativo:** que possa ser testado por qualquer testador

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 03: Testes Exploratórios

* No teste exploratório, os testes são modelados, executados e avaliados simultaneamente enquanto o testador aprende sobre o objeto de teste. 

* Durante o teste exploratório, os resultados dos testes mais recentes guiam o próximo teste. 

---

### Quando realizar

**Projetos ágeis:** Onde a flexibilidade e a rápida adaptação são cruciais. 

**Novas Funcionalidades**: Para explorar e entender novas funcionalidades de software.

**Regiões críticas**: Quando áreas críticas do software precisam ser testadas intensamente. 

**Ambiente de Teste Dinâmico:** Onde os requisitos mudam frequentemente e a documentação detalhada e tradicional é difícil de manter

---

### Teste baseado em sessão - testes exploratórios

**Duração:** Cada sessão tem uma duração fixa geralmente entre 60 e 120 minutos.

**Objetivo:** Cada sessão tem um objetivo específico ou uma área de foco, como testar uma funcionalidade específica ou explorar um módulo particular do software.

**Carta de Missão**: É uma declaração breve que defini o objetivo da sessão. Por exemplo, "Explorar a funcionalidade de login para identficar falhas de segurança"

---

### Documentação dos testes exploratórios

* **Cobertura de teste:** Quais dados de entrada foram utilizados, quanto foi coberto, e quanto ainda resta para ser testado.

* **Nota de avaliação**: Observações durante os tesets, estabilidade na execução das funcionalidades em teste, detecção de defeitos, e qualquer outra lista de ideias. 

* **Lista de risco:** Quis riscos foram cobertos e quais permanecem entre os mais importantes?

* **Questões, perguntas e anomalias:** Qualquer comportamento ineperado, alguma dúvida, qualquer preocupação com as ideias/tentativas de teste, ambiente de teste, dados de teste, a incompreensão da função, scripts de teste ou o sistema em teste.

* **Comportamento atual:** registro do comportamento real do sistema que precisa ser salvo (p. ex., vídeo, capturas de tela, arquivos de dados de saída).

---

### Finalização

Após a sessão, o testador discute os resultados com a equipe ou líder de teste, revisando os achados e planejando ações futuras.

Esses momento ajuda a garantir que os insights obtidos durante a sessão sejam analisados e que qualquer falha crítica seja abordada imediatamente.

---

### Exemplos: 

**Realizar um teste exploratório no carrinho de compras do site de QA-Commerce.**

**Duração:** 90 minutos.

**Objerivo:** Identificar falhas e garantir que a funcionalidade esteja operando corretamente. 

**Carta de Missão:** Explorar a funcionalidade do carrinho de compras para garantir que produtos possam ser adicionados, removidos e modificados correamente. Verificara precisão do cálculo do total e as mensagens de erro adequadas, 

#### Passo 1: Documentação e Planejamento:

Planejamento: 
* Adicionar e remover produtos do carrinho
* Remover produtos do carrinho
* Modificar a quantidade de produtos
* Verificar cálculos de preço total
* Verificar a persistência do carrinho apśo o logout e login

* Execução:

    * Adicionar produtos ao carrinho:
        * Navegar por diferentes categorias e adiconar produtos ao carrinho.
        * Verificar se os produtos aparecem corretamente no carrinho.
        * Confirmar que o preço individual e o subtotal estão corretos. 

    * Remover Produtos do Carrinho:
        * Remover um único produto e verificar se ocarrinho é atualizado corretamente.
        * Tentar remover todos os produtos e verificar a mensagem de "Carrinho Vazio".

    * Modificar quantidade de produtos:
        * Aumentar e diminuir a quantidade de produtos no carrinho
        * Verficar se o total é recalculado corretamente após cada modificação.

    * Verficar Cálculos de Preço Total:
        * Confirmar que os cálculos de subtotal, impostos e total estão corretos. 
        * Testar com diferentes combinações de produtos e quantidades.

    * Persistência do Carrinho
        * Faazer logout com produtos nocarrinho e depois falizer login novamente
        * Verificar se o carrinho mantém os produtos adicionados anteriormente.

    * Testar Limites e comportamentos específicos:
        * Aidicionar a quantidade máxima permitida de um produto
        * Aidicionar um produto esgotado e verificar a mensagem de erro.
        * Tentar adicionar um produto inválido atravś da URL.

---

**Notas da sessão:**

* Adicionei 3 camisetas ao carrinho: Subtotal $45.00. Total com imposto: $48.60.
* Removi uma camiseta. Subtotal atualizado: $30.00. Total com imposto: $32.40.
* Aumentei a quantidade de camisetas para 5. Subtotal $75.00. Total com imposto: $81.00.
* Logout com 5 camisetas no carrinho. Login novamente, manteve os 5 produtos.
* Tentei adicionar um produto esgotado (Produto ID: 123). Mensagem de erro adequada exibida.

---

**Defeitos Encontrados**

* O cálculo do total falhou ao adicioanr um produto de categoria específica (produto ID: 456). O imposto não foi incluído corretamente.

* Ao remover todos os produtos, a mensagem de "Carrinho Vazio" Apareceu mas o subtotal ainda mostrava $0.00 ao invés de desaparecer.

---

**Ações futuras**

* Realizar sessões adicionais focadas em outras funcionalidades, como o processo de checkout

* Testar a integração com o sistema de pagamento e verificar a precisão dos cálculos finais.

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 04: Shift left testing

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 05: Analise de risco em testes de software

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 06: Estratégias de testes de AP

---

<br><br>
<div style="page-break-after: always;"></div>