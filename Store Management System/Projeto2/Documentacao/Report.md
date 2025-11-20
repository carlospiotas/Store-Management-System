# ARQSOFT 2023-2024

## Descrição do projeto

Foi pedido para migrar a aplicação anterior para microserviços segregando a 
aplicação em duas aplicações diferentes(Produtos e reviews)



## Design do projeto

## Nível 1

### Vista Lógica

![VLN1](Nivel1/VLNivel1.svg)

## Nível 2
### Vista Lógica
![N2-VL-O](Nivel2/nivel2Logica.svg)

### Vista Física
![N2-VF-O](Nivel2/VistaFisicaNivel2.svg)


### Alternativa ao design escolhido

### Vista Lógica
![N2-VL-O](Nivel2/nivel2LogicaALT.svg)

### Vista Física
![N2-VF-O](Nivel2/VistaFisicaNivel2Alt.svg)


### Justificação do design
Como pode ser visto acima nos diagramas temos uma alternativa que era o uso de uma API Gateway.  

A opção de utilizar uma API Gateway para centralizar as solicitações 
e encaminhá-las para os respetivos microserviços. Esta abordagem simplifica a lógica do cliente, que apenas precisa interagir com a API Gateway.
Isso permite centralizar a segurança, facilitando os processos de autorização e autenticação e garantindo consistência nas políticas de segurança.

Além disso, a API Gateway oferece recursos de gerenciamento de tráfego, como balanceadores de carga e cache,
contribuindo para melhorar a escalabilidade e o desempenho do sistema. Também possibilita um monitoramento mais centralizado,
com a capacidade de gerar métricas e logs que facilitam o desenvolvimento e a manutenção.

Por outro lado, a presença de uma API Gateway torna a arquitetura mais complexa. 
Em projetos mais simples, a ausência dela pode facilitar o desenvolvimento e a manutenção.
A existência de uma API Gateway pode introduzir latência, o que pode ser uma preocupação em alguns casos.

A decisão de usar ou não uma API Gateway também está relacionada ao maior controlo sobre as operações que a ausência dela proporciona.
Isso oferece maior flexibilidade e personalização. Além disso, permite que cada serviço tenha escalabilidade independente,
o que pode ser benéfico em sistemas nos quais cada microserviço possui requisitos de escalabilidade diferentes.

Nestas imagens pode ser observada que em cada microserviço estão ligados a uma base de dados e a persistencia dos dados foram feitas em diferentes tipos.

A aplicação foi subdividida em três microsserviços, sendo o microsserviço de "Users" implementado em Node,
utilizando uma base de dados MongoDB, enquanto os outros dois microsserviços, relacionados a "Produtos" e "Reviews", 
foram desenvolvidos em Java, fazendo uso de duas bases de dados diferentes: uma em SQL e outra em Neo4J. Inicialmente, 
cada microsserviço deveria armazenar exclusivamente informações relacionadas à sua área de negócio específica.

Entretanto, essa abordagem foi ajustada posteriormente para permitir que certas informações fossem armazenadas nas bases de dados mesmo 
que não pertencessem diretamente à sua área de negócio. Um exemplo é a relação entre as "Reviews" e os "Produtos", onde, em algumas operações,
é necessário verificar informações dos produtos. Para resolver esse desafio, optamos por utilizar o RabbitMQ. Em cada post de informação, 
os dados são enviados por meio do RabbitMQ, e os microsserviços interessados persistem essas informações para realizar suas atividades.

Essa escolha foi motivada pela consideração de que a quantidade de operações de post nesses ambientes é relativamente pequena em comparação 
com as operações "get". Portanto, ao adotar essa solução, conseguimos reduzir a quantidade de pedidos "get" que seriam feitos aos microsserviços, 
otimizando a eficiência do sistema.

## RabbitMQ e Apache Kafka
Como se pode observar pelas vistas, existe o uso do RabbitMQ como tecnologia para a transmissão de mensagens entre os microserviços.
Uma alternativa ao RabbitMQ é a tecnologia Apache Kafka.

### Apache Kafka
O Apache Kafka é uma tecnologia de open-source que atua como um sistema de mensagens distribuído, 
sendo projetado especificamente como uma plataforma de streaming de eventos. No Kafka, as mensagens são tratadas como eventos,
e o sistema mantém um registro detalhado desses eventos, permitindo o processamento contínuo de fluxos e análises em tempo real. 
Sua arquitetura é construída para oferecer alta capacidade de processamento, tolerância a falhas e escalabilidade horizontal.

Essa plataforma é particularmente adequada para cenários em que a transmissão de dados em tempo real e a arquitetura orientada a eventos desempenham um papel crucial,
como na agregação de logs, na origem de eventos, na integração de dados e em análises em tempo real. Além disso, o Kafka armazena mensagens de forma persistente por padrão,
permitindo políticas configuráveis de retenção de dados. Sua tolerância a falhas é alcançada por meio da replicação de dados entre vários nós do broker.

No entanto, é crucial notar que o Kafka possui uma certa complexiade que exije que seja dedicado um tempo para compreender conceitos relacionados com a tecnologia.

### RabbitMQ
O RabbitMQ é um sistema popular de corretor de mensagens de código aberto que segue o Protocolo Avançado de Enfileiramento de Mensagens (AMQP) 
e concentra-se principalmente em padrões de enfileiramento de mensagens. Este sistema é projetado para ambientes de mensagens empresariais tradicionais,
nos quais as mensagens são enviadas de um produtor para uma fila e, posteriormente, consumidas por um consumidor.

Particularmente adequado para aplicações empresariais convencionais em que confiabilidade e entrega garantida são cruciais,
como sistemas de processamento de pedidos, gestão de inventário e outros cenários de mensagens. O RabbitMQ oferece suporte à persistência de mensagens armazenando-as em disco,
garantindo durabilidade em caso de falhas do sistema. Além disso, mantém as mensagens pelo tempo necessário aos consumidores ou até que sejam explicitamente excluídas.

Destaca-se pela facilidade de configuração e utilização em cenários tradicionais de mensagens, tornando-se uma escolha acessível e
eficiente para aqueles que necessitam de uma solução robusta e direta para suas necessidades de comunicação empresarial.

### Justificação escolha
A nossa escolha recaiu sobre a tecnologia RabbitMQ, mesmo reconhecendo as funcionalidades atrativas do Apache Kafka. O peso decisivo foi a facilidade de compreensão, utilização e configuração oferecida pelo RabbitMQ. 
Além disso, a sua adequação a aplicações empresariais convencionais torna-o mais compatível com as características do nosso sistema. Optamos por uma solução 
que atende às nossas necessidades de forma direta e eficiente, simplificando a integração e garantindo uma experiência mais acessível no contexto da nossa aplicação.

Na figura abaixo tem uma representação visual do RabbitMQ.

### Vista RabbitMQ
![RAB](Nivel3/RabbitMQ.svg)


## Nível 3
### Vista de Implementação
![N3-VI](Nivel3/nivel3VI.svg)

### Vista de Implementação Products
![N3-VI](Nivel3/nivel3VIProducts.svg)

### Vista Lógica
![N3-VL-O-O](Nivel3/nivel3VL.svg)

### Vista Lógica Products
![N3-VL-N-O](Nivel3/nivel3VLProducts.svg)

### Vista Lógica Alternativa
![N3-VL-O-L](Nivel3/VLNivel3Layered.svg)

### Motivo da escolha
Apresentamos duas alternativas para o projeto em questão: a arquitetura em camadas e a arquitetura Onion.
A arquitetura em camadas é uma opção válida, conhecida por sua simplicidade na divisão do sistema em camadas distintas e
facilidade de teste das camadas individualmente. No entanto, pode apresentar desafios em termos de reutilização e escalabilidade.

Por outro lado, a arquitetura Onion utiliza a inversão de dependências, tornando o sistema altamente flexível, 
facilitando a manutenção e escalabilidade. Essa arquitetura também simplifica a criação de testes unitários para o domínio, 
que reside no núcleo do sistema. No entanto, pode ser percebida como mais complexa em comparação com a arquitetura em camadas.

No nosso caso, optamos pela arquitetura Onion, uma vez que a escalabilidade é um atributo de qualidade fundamental do nosso sistema.


### Vista de Processos

#### SD Publish Products
![N3-VP-UC1](Nivel3/Sequence Diagrams/AcceptProduct.svg)

Para concretizar desta US, foram introduzidos dois atributos: um que indica se o produto está publicado e outro que é uma lista dos utilizadores que aceitaram o produto. 
No processo de realizar um pedido, o sistema procura o produto desejado através do SKU.
Em seguida, realiza as verificações necessárias, procurando o utilizador pelo nome de utilizador e efetuando as devidas validações. 
Após essas verificações, é registada uma aceitação do produto. Se, após essa adição, o produto estiver marcado como publicado, 
uma mensagem é enviada através do RabbitMQ para informar que o produto foi publicado.

![N3-VP-UC1](Nivel3/Sequence Diagrams/AcceptProdutoGeral.svg)

Na figura acima pode-se ver o funcionamento das mensagens nesta US.

#### SD Publish Reviews
![N3-VP-UC1](Nivel3/Sequence Diagrams/publishReview_N3.jpg)


## Escalonamento da aplicação.

Para viabilizar o dimensionamento da aplicação, esta foi implementada em contentores Docker. 
Isso possibilita melhorar o desempenho do sistema, uma vez que a aplicação escalona de acordo com as requisições recebidas.
Em outras palavras, a aplicação ajusta-se dinamicamente às demandas das suas funcionalidades.
Este ajuste é alcançado por meio do monitoramento da utilização da CPU. Quanto mais intensamente a aplicação 
é requisitada, novas réplicas são iniciadas para ajudar a atender a todos os pedidos. 
Esse método de escalonamento automático assegura uma resposta eficiente e rápida às variações na carga de trabalho,
garantindo um desempenho otimizado da aplicação.

Para implementar este sistema, recorremos ao Kubernetes. Inicialmente, criamos um recurso de deployment que integra a imagem do microsserviço. 
Em seguida, utilizamos um HorizontalPodAutoscaler para ajustar dinamicamente o número de instâncias, conforme a carga da aplicação.
No HPA, definimos o número mínimo e maximo máximo de réplicas do microsserviço, além de especificar a métrica a ser usada para controlar o número de instâncias.

Por fim, configuramos um serviço do tipo NodePort, que desempenha a função de load balancer. 
Este serviço é responsável por receber as solicitações e direcioná-las para os diferentes Pods do microsserviço
em execução. Assim, ao empregar o Kubernetes, conseguimos automatizar o escalonamento da aplicação de forma eficiente,
garantindo a adaptação dinâmica às variações na carga de trabalho e otimizando o desempenho do sistema.

## Tecnical Memo

**Issue**

Use of hardware parsiomonously

**Problema**

Desafios na gestão eficiente de recursos de hardware, buscando otimizar custos enquanto mantém a capacidade de resposta durante picos de demanda.

**Resumo da Solução**

Implementar uma estratégia de escalabilidade dinâmica através de instâncias/replicas automáticas,
utilizando mecanismos de CI/CD para ajustar a capacidade do sistema com base na demanda, 
com o objetivo de garantir o uso parcimonioso de hardware.

**Fatores**

   - Monitorização de Recursos: Implementação de ferramentas robustas de monitorização.
   - Virtualização e Containers: Adoção de tecnologias para consolidação de cargas de trabalho.
   - Load Balancer: Distribuição das cargas de trabalho para evitar gargalos.
   - Custo de Hardware: Reconhecer a necessidade de equilibrar desempenho e custo, evitando a operação contínua em hardware de alto custo quando não é essencial.


**Solução**

 - Implementar monitorização contínua de recursos.
 - Utilizar virtualização e containers para otimizar recursos.
 - Aplicar mecanismos de load balancer.
 - Configurar o sistema para aumentar ou reduzir o número de instâncias automaticamente, ajustando-se à demanda real.

**Motivação**

 - Melhorar a eficiência operacional.
 - Reduzir custos operacionais.


**Alternativas**

- A opção de dar deploy em um melhor hardware circunstancialmente em comparação com a abordagem de escalabilidade dinâmica.

**Problemas pendentes**

- Determinar a configuração ideal para o balanceamento de carga.
- Analisar a integração de serviços em nuvem com a infraestrutura existente.
- Analisar a possivel necessidade de gerenciar eficientemente múltiplos Sistemas de Gerenciamento de Banco de Dados.

----

**Issue**
Melhorar o processo de lançamento de software.

**Problema**
Desafios na frequência de lançamentos, buscando aprimorar a capacidade de implementar e entregar novas funcionalidades de maneira mais rápida e eficiente.

**Resumo da solução**

Adotar práticas de CI/CD para automatizar e agilizar os processos de desenvolvimento, teste e implantação, visando melhorar a frequência e eficiência nos lançamentos.

**Fatores**

- Existência de gargalos no ciclo de desenvolvimento que impactam a frequência de lançamentos.
- Importância de testes automatizados para garantir a estabilidade e qualidade das implementações.

**Solução**

- Implementar fluxos de CI/CD automatizados para integrar continuamente o código.
- Incorporar metodologias ágeis no ciclo de desenvolvimento.
- Implementar testes automatizados para garantir a qualidade do código.
- Incorporação de processos de revisão de código.
- Desenvolver uma pipeline de entrega contínua.


**Motivação**

- Assegurar que a organização possa responder rapidamente às mudanças nas demandas do mercado.
- Aumentar a satisfação dos utiliadores através de lançamentos mais previsiveis e estaveis.

**Alternativas**

- Considerar a alternativa de ciclos de desenvolvimento mais longos, priorizando estabilidade de lançamentos.

**Problemas pendentes**

- Identificar métricas específicas para avaliar o sucesso dos lançamentos.
- Determinar o treinamento necessário para a equipa sobre metodologias adotadas.
- Definir protocolos para a gestão de falhas durante testes.
- Abordar questões relacionadas ao gerenciamento eficiente de dependências e integração de componentes durante lançamentos frequentes.


## Testes realizados

Para testarmos os nossos endpoints de cada
microsserviço, utilizou-se o jmeter. Através desta tecnologia,
realizou-se testes de desempenho e carga para os diversos microsserviços e além disso, comparou-se
com a primeira parte do projeto.

### Reviews
Realizou-se testes de stress e load para o endpoint "/reviews", que retorna as reviews organizadas de acordo
com o algoritmo de recomendação.
#### Stress Tests
![reviews_summary_stress_old.png](Tests%2FReviews%2FStressTest_AllReviews_Old%2Freviews_summary_stress_old.png)
![reviews_table_stress_old.png](Tests%2FReviews%2FStressTest_AllReviews_Old%2Freviews_table_stress_old.png)
###### Project 1
![reviews_summary_stress_new.png](Tests%2FReviews%2FStressTest_AllReviews_New%2Freviews_summary_stress_new.png)
![reviews_table_stress_new.png](Tests%2FReviews%2FStressTest_AllReviews_New%2Freviews_table_stress_new.png)
###### Actual Project

Analisando ambos os testes realizados para o primeiro projeto e para o projeto atual, verificamos que notou-se
uma melhoria a nível de taxa de testes completos no projeto que utiliza microsserviços. Verificando-se assim,
uma melhoria de 16% a nível de erro e também percebe-se que a mediana do tempo de resposta melhorou.

### Load Test
![reviews_summary_load_old.png](Tests%2FReviews%2FLoadTest_AllReviews_Old%2Freviews_summary_load_old.png)
![reviews_table_stress_old.png](Tests%2FReviews%2FLoadTest_AllReviews_Old%2Freviews_table_stress_old.png)
###### Project 1
![reviews_load_summary_New.png](Tests%2FReviews%2FLoadTest_AllReviews_New%2Freviews_load_summary_New.png)
![reviews_load_table_New.png](Tests%2FReviews%2FLoadTest_AllReviews_New%2Freviews_load_table_New.png)
###### Actual Project

Analisando ambos os testes de carga,
pode-se visualizar que a taxa de erro
diminuiu de 91.23% para 65.46% e que a média do tempo de resposta diminuiu de 1682.64 segundos para
1437.97 segundos, mostrando assim, uma melhoria bastante significativa no nosso projeto.
### Products
Realizou-se testes de stress e load para o endpoint "/products", que retorna
todos os productos presentes na base de dados.
#### Stress Tests
![products_stress_summary_old.png](Tests%2FProducts%2FStressTest_AllProducts_Old%2Fproducts_stress_summary_old.png)
![products_stress_table_old.png](Tests%2FProducts%2FStressTest_AllProducts_Old%2Fproducts_stress_table_old.png)
###### Project 1
![products_stress_summary_new.png](Tests%2FProducts%2FStressTest_AllProducts_New%2Fproducts_stress_summary_new.png)
![products_stress_table_new.png](Tests%2FProducts%2FStressTest_AllProducts_New%2Fproducts_stress_table_new.png)
###### Actual Project

Analisando os testes de stress realizados no módulo de products, é possível
verificar que a quantidade de testes que falharam diminuiu, apesar
de o tempo de resposta aumentar. O tempo de resposta
ter aumentado, pode ser explicado devido ao facto de o docker
em conjunto com o rabbitmq,
necessitam de mais recursos da nossa máquina do que se fosse realizado localmente.
#### Load Tests
![product_load_table_old.png](Tests%2FProducts%2FLoadTest_AllProducts_Old%2Fproduct_load_table_old.png)
![products_load_summary_old.png](Tests%2FProducts%2FLoadTest_AllProducts_Old%2Fproducts_load_summary_old.png)
###### Project 1
![product_load_table_new.png](Tests%2FProducts%2FLoadTest_AllProducts_New%2Fproduct_load_table_new.png)
![products_load_summary_new.png](Tests%2FProducts%2FLoadTest_AllProducts_New%2Fproducts_load_summary_new.png)
###### Actual Project
Nos testes de load, verifica-se que a taxa de testes falhados diminuiu ainda que
seja uma percentagem mínima. Além disso, verifica-se que o tempo
médio de resposta é praticamente idêntico.
### Users
Também foram feitos testes de load e stress
para o endpoint "/users", que retorna
todos os users presentes na nossa base
de dados em questão.
#### Stress Tests
![users_stress_summary_old.png](Tests%2FUsers%2FStressTest_AllUsers_Old%2Fusers_stress_summary_old.png)
![users_stress_table_old.png](Tests%2FUsers%2FStressTest_AllUsers_Old%2Fusers_stress_table_old.png)
###### Project 1
![users_stress_summary_new.png](Tests%2FUsers%2FStressTest_AllUsers_New%2Fusers_stress_summary_new.png)
![users_stress_table_new.png](Tests%2FUsers%2FStressTest_AllUsers_New%2Fusers_stress_table_new.png)
###### Actual Project
Nos testes de stress realizados para os utilizadores, verificou-se uma melhoria
a nível de testes falhados.Passando de uma taxa de 41.6% para 32.8%.
#### Load Tests
![users_load_summary_old.png](Tests%2FUsers%2FLoadTest_AllUsers_Old%2Fusers_load_summary_old.png)
![users_load_table_old.png](Tests%2FUsers%2FLoadTest_AllUsers_Old%2Fusers_load_table_old.png)
###### Project 1
![users_load_summary_new.png](Tests%2FUsers%2FLoadTest_AllUsers_New%2Fusers_load_summary_new.png)
![users_load_table_new.png](Tests%2FUsers%2FLoadTest_AllUsers_New%2Fusers_load_table_new.png)
###### Actual Project

Nos testes de load realizados para o módulo
de users, verificou-se que a taxa de testes falhados
melhorou ainda que uma taxa extremamente mínima, porém
verificou-se um tempo de resposta de 1856.13 segundos o
que é superior ao do projeto 1 de 2207.09 segundos.

Sendo assim, de um modo geral, pode-se concluir que 
o projeto atual torna-se superior em relação ao 
projeto inicial, mostrando assim, uma das vantagens da utilização de microsserviços.
