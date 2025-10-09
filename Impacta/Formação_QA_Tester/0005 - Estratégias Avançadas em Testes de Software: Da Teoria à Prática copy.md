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

![alt text](imagens/image-23.png)

Exemplo de necessidade de contratação:

![alt text](imagens/image-24.png)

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

![alt text](imagens/image-25.png)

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

![alt text](imagens/image-26.png)

* Cronograma
    * Um plano detalhado que define quando as atividades de teste ocorrerão, desde a preparação até a execução e encerramento dos testes.

Exemplo de cronograma:

![alt text](imagens/image-27.png)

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

![alt text](imagens/image-28.png)

Exemplo de história de usuário e casos de teste

![alt text](imagens/image-29.png)

![alt text](imagens/image-30.png)

![alt text](imagens/image-31.png)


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

Uma abordagem de teste para realizar atividades de teste e garantia da qualidade o mais cedo possível no ciclo devida de desenvolvimento de software.

![alt text](imagens/image-34.png)

![alt text](imagens/image-35.png)

![alt text](imagens/image-36.png)

Como trazer o testes para o inicio do projeto? Envolvendo o QA nas etapas que antecedem os testes.

![alt text](imagens/image-37.png)

* Envolver os desenvolvedores nos testes
* Automatizar para reduzir os erros humanos e trazer feedbacks mais rápidos
* Testar continuamente em todas as fases

### Benefícios

* Prevenção de bugs: Se eu achar um erro na história de usuário, vou previnir que o desenvolvedor construa a funcionalidade "errada" e aquilo vire um erro no futuro.
* Redução de custo: quanto mais cedo um erro é encontrado, mais barato ele é.
* Redução de tempo de entrega: quanto antes eu encontro o problema, menos retrabalho eu gero.
* Maior eficiência no clico de desenvolvimento: A qualidade será inserida no ciclo todo.
* Maior colaboração entre o time: a cultura de que a qualidade é uma responsabilidade de todos é firmada.
* Feedback rápido e frequente: cada fase pode oferecer um feedback de como está a aderencia do projeto.

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 05: Analise de risco em testes de software

**Risco** é um possível evento, perigo, ameaça ou situação cuja ocorrência causa um efeito adverso. Um fator que pode resultar em consequências negativas.

O nível de risco é determinado pela **probabilidade** do evento e pelo **impacto** desse evento.

* Riscos de Projeto
    * Questões organizacionais
        * Falta de alinhamento com a equipe
        * Prazo mal definido
        * Falta de priorização clara
    * Pessoas
        * Falta de capaccitação
        * Alta rotatividade
        * Questões pessoais
    * Técnico
        * Conhecimento inadequado
        * Debto técnico
    * Financeiro
        * Falta de orçamento
    * Terceiros
        * Dependência de serviços externos instáveis

* Riscos de Produto
    * Insatisfação do usuário
        * Usuário ter experiência ruim devido a muitos bugs, interface confusa, lentidção
    * Perda de receita, confiança, reputação
        * Vazamento de dados
    * Danos a terceiros
    * Custos
        * Retrabalhos
    * Penalidades criminais
        * LGPD
    * Danos físicos
        * Softwares que controla maquinários


![alt text](imagens/image-38.png)

---

### Análise de risco

A análise de riscos consiste na **identificação** e na **avaliação** de riscos.

A identificação de riscos consiste em gerar uma lista de riscos;

A avaliação de riscos envolve a categorização, a determnação da probabilidade e do impacto dos riscos, a priorização e a proposta de maneiras de lidar com eles.

---

### APR

A Análise Preliminar de Riscos (APR) é uma técnica sistemática utilizada para identificar e avaliar riscos em projetos, e produtos especialmente nas fases iniciais de desenvolvimento.

**Objetivos**
* Identificar riscos
* Avaliar o impácto
* Avaliar a propabilidade
* Priorizar riscos
* Definir medidas mitigatórias

![alt text](imagens/image-39.png)

![alt text](imagens/image-40.png)

![alt text](imagens/image-41.png)

![alt text](imagens/image-42.png)

---

### Diretriz

* Faça reunições de brainstorming envolvendo o time todo;
* Mapeia o histórico de falhas e ou Riscos já conhecidos;
* Pergunto o que pode dar errado;
* Identifique o impacto se o item não for atendido;
* Identifique a complexidade do código ou funcionalidade;

---

<br><br>
<div style="page-break-after: always;"></div>

## Aula 06: Estratégias de testes de AP

Uam descrição de como realizar testes para atingir os seus objetivos em determinadas circunstâncias.

Ela orienta como os testes serão conduzidos para garantir que o produto atenda aos requisitos de qualidade desejados.

* Objetivos do testes
    * Defineclaramente o que os testes devem alcançar, como verificar a funcionalidade, a performance, a segurança e a usabilidade do software.
    * Ex baseado no exemplo do e-commercer: 
        * Garantir que todas as funcionalidades essesncias (navegação de produtos, carrinho de compras, checkout, etc.) funcione conforme o especificado.
        * Verificar a performance do aplicativo sob diferentes cargas de usuários.
        * Assegurar a compatibildiade em diversos dispositivos e navegadores.
        * validar a segurança das transações e dados pessoais dos usuários.
        * Avaliar a usuabilidade e a experiência do usuário.

---

* Escopo de testes
    * Especifica quais funcionalidades e característica sdo software serão testadas e quais serão excluídas. 
    * Definir quais testes fazem parte do projeto que estamos trabalhando.

---

* Tipos de Testes:
    * **Testes funcionais:** Verifica todas as funcionalidades essenciais, como cadastro de usuário, navegação de produtos, adição ao carrinho, checkout e pagamento, estão funcionando corretamente.
    * **Testes de integração:** Verifica a integração entre módulos, como login de usuário e navegação de produtos. Valida se os diferntes sistemas integrado ao e-commercer, como getways de pagamento e sistemas de estoque, funcionam corretamente em conjuto.
    * **Testes de regressão:** Serão realizados após cada atualização ou correção de bug para garantir que nenhuma funcionalidade existente foi comprometida.
    * **Testes de performance:** Incluindo testes de carga e estresse para avaliar como o aplicativo se comporta sob diferentes condições de uso.
    * **Testes de segurança:** Foco na proteção de dados dos usuários e transações financeiras.
    * **Testes de Compatibildiade:** Garantir que o e-commerce funione corretamente em diferentes navegadores, dispositivos e sistema operacionais.
    * **Testes de Usabilidade:** Avaliar a experiência do usuário, verificando se o site é fácil de navegar, intuitivo e oferece uma boainteração em diferentes dispositivos.

---

* Ambientes de teste
    * Detalha o ambiente onde os testes serão realizados.
        * **Site**: Ambiente Stager
        * **Navegadores:** Chrome, Safare e Firefox
        * **Dispositivos móveis Físicos:** iPhone 12, Samsungo Galaxy S21.
        * **Emuladores**: Diferentes versões de iOS e Android.
        * **Conexões de Rede:** Wi-Fi, 4G, 5G.

---

* Ferramentas
    * Identifica as ferramentas necessárias para tealizar os testes.
        * **Gerenciamento de testes:** XRay
        * **Testes de integração:** Postman
        * **Teste de Sistema:** Cypress
        * **Testes de Performance:** JMeter e K6
        * **Testes de Compatibilidade:** Browser Stack

---

* Critérios de entrada e saída
    * Definir os critérios que devem ser atendidos antes de iniciar os testes (critérios de entrada) e os critérios para considerar um testes como concluído (critériso de saída).

        * **Critérios de Entrada**
            * Ambiente de testes configurado
            * Requisitos e especificações de funcionalidades disponíveis
            * Dados de teste preparados.


        * **Critérios de Saída**
            * Execução de todos os casos de teste planejados.
            * Nenhum defeito crítico ou bloqueador aberto.
            * Relatório de teste aprovado pelos stakeholders.


---

* Gerenciamento de defeitos

     * acompanhamento do bug desde sua descoberta, registro, acompanhamento, resolução, disponibilização, resteste e fechamento.

     * Incluir a ferramenta de rastreamento de defeitos e as responsabilidades dos membros da equipe.
        * Defeitos identificados serão registrados no Jura como Bug.
        * Priorização dos defeitos: Crítico, Alto, Médio, Baixo.
        * Revisões diárias dos defeitos para priorização e correção.

![alt text](imagens/image-43.png)


---

* Métricas

![alt text](imagens/image-44.png)




