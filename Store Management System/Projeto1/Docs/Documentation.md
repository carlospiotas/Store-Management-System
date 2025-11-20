# ARQSOFT 2023-2024

## Descrição do projeto

Esta aplicação disponibiliza REST endpoints para gerenciar:
• Produtos
• Review de Produtos
• UpVotes e DownVotes.


## Design do projeto

## Nível 1

### Vista Lógica

![VLN1](Diagramas/Nivel1/VLNivel1.svg)

## Nível 2
### Vista Lógica
![N2-VL-O](Diagramas/Nivel2/VistaLogicanivel2Old vp.svg)

### Vista Física
![N2-VF-O](Diagramas/Nivel2/VistaFisicaNivel2Old.svg)

## Após Alterações

### Vista Lógica
![N2-VL-N](Diagramas/Nivel2/VistaLogicanivel2New vp.svg)

### Vista Física
![N2-VL-N](Diagramas/Nivel2/VistaFisicaNivel2New.svg)

## Nível 3
### Vista de Implementação Inicial
![N3-VI](diagramas/nivel3/VINivel3Old.svg)

### Vista de Implementação Final
![N3-VI](diagramas/nivel3/VINivel3New.svg)

### Vista Lógica Inicial
![N3-VL-O-O](diagramas/nivel3/VLNivel3Old.svg)

### Vista Lógica Alternativa
![N3-VL-O-L](diagramas/nivel3/VLNivel3Layered.svg)

### Vista Lógica Adotada
![N3-VL-N-O](diagramas/nivel3/VLNivel3New.svg)

###Motivo da escolha
Apresentamos duas alternativas para o projeto em questão: a arquitetura em camadas e a arquitetura Onion. A arquitetura em camadas é uma opção válida, conhecida por sua simplicidade na divisão do sistema em camadas distintas e facilidade de teste das camadas individualmente. No entanto, pode apresentar desafios em termos de reutilização e escalabilidade.

Por outro lado, a arquitetura Onion utiliza a inversão de dependências, tornando o sistema altamente flexível, facilitando a manutenção e escalabilidade. Essa arquitetura também simplifica a criação de testes unitários para o domínio, que reside no núcleo do sistema. No entanto, pode ser percebida como mais complexa em comparação com a arquitetura em camadas.

No nosso caso, optamos pela arquitetura Onion, uma vez que a escalabilidade é um atributo de qualidade fundamental do nosso sistema.



### Vista de Processos

#### SD Criação de produtos
![N3-VP-UC1](diagramas/Nivel3/Sequence Diagram/PostProduct.png)

#### SD UC2 recomendação de reviews
![N3-VP-UC1](diagramas/nivel3/Sequence Diagram/GetReview.png)


### Class Diagram
![N3-VP-UC2](IRepos.svg)

![N3-VP-UC2](AlgoritimoReview.svg)

![N3-VP-UC2](AlgoritimoSku.svg)

####Motivo da escolha
A equipa identificou pontos de variação em três áreas críticas: a geração de SKUs, os algoritmos de recomendação de avaliações e a implementação de novas bases de dados. Dado o foco na escalabilidade do sistema conforme exigido pelo enunciado do projeto, optamos por adotar uma abordagem baseada em interfaces.

Criamos interfaces correspondentes a cada um dos pontos de variação, e os diferentes algoritmos e implementações de base de dados foram projetados para implementar essas interfaces, cumprindo seus respectivos métodos. Essa estratégia permite-nos manter uma interface consistente e não requer mudanças nas outras classes sempre que precisarmos alternar entre diferentes algoritmos ou implementações.

Essa abordagem ajuda-nos a desacoplar os componentes do sistema, garantindo flexibilidade, testabilidade e facilitando futuras substituições de implementações à medida que o sistema evolui. Além disso, está alinhada com as melhores práticas de design de software, promovendo a inversão de controle e a injeção de dependência.

Um ponto que tambem era importante era a configurabilidade.
Para garantir configurabilidade, implementamos um arquivo que contém informações essenciais para a escolha dos algoritmos e do tipo de banco de dados que serão utilizados. Esse arquivo inclui os caminhos dos algoritmos a serem aplicados e o tipo de base de dados a ser utilizado.





## Alteração do projeto a nível de código
Houve uma alteração do modelo em que os ids deixaram de ser Long e passaram a ser String para acomodarem as novas bases de dados em que por exemplo o mongoDB guarda os seus ids em alfanumerico logo impossibilita que o modelo tenha um id a Long.


