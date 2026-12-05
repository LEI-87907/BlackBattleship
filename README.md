# BlackBattleship

Testes de caixa-preta (testes de aceitação) automatizados com **Selenium WebDriver** e **Selenide**,
seguindo o padrão **Page Object Model (POM)**, com relatórios gerados pelo **Allure Report**.

Projeto realizado no âmbito da unidade curricular de **Engenharia de Software** (ISCTE-IUL, 2026/2027) — Ficha 5.

## Identificação do grupo

| Nome          | Número | Turma   | GitHub      |
|---------------|--------|---------|-------------|
| Pedro Vicente | 87907  | LEI-PL  | [LEI-87907](https://github.com/LEI-87907) |

> O grupo é composto apenas por um elemento, que assume todos os papéis pedidos no enunciado.

## Estrutura do projeto

- `src/main/java` — classes *Page Object*.
- `src/test/java` — classes de teste (*Page Test*).
- `reports/` — relatórios gerados (Allure).

## Product Backlog

Sistema em teste: jogo **Battleship** do site [papergames.io](https://papergames.io/en/battleship)
(versão *online* do jogo da Batalha Naval, para 2 jogadores, contra o robô, contra amigos ou contra jogadores aleatórios).

O *backlog* foi elaborado com a ajuda de um LLM, a partir da exploração manual do site, com o *prompt*:

> *"Atua como Product Owner de uma equipa Scrum. Com base no jogo Battleship do site https://papergames.io/en/battleship,
> escreve o Product Backlog em português de Portugal, sob a forma de user stories numeradas no formato
> 'Como <papel>, quero <objetivo>, para <benefício>', cada uma com critérios de aceitação verificáveis
> e ordenadas por prioridade."*

O resultado foi revisto e ajustado ao comportamento real do site.

| ID   | User story | Critérios de aceitação | Prioridade | Teste automático |
|------|------------|------------------------|------------|------------------|
| US1  | Como **visitante**, quero escolher um *nickname* quando começo a jogar, para poder jogar sem criar conta. | Ao clicar em "Play vs robot" sem sessão iniciada aparece a janela "Who are you?"; com um *nickname* válido a janela fecha e o *nickname* passa a ser mostrado; com o campo vazio a janela não fecha. | Alta | `UserStory1Test` |
| US2  | Como **jogador**, quero jogar contra o robô, para treinar sem precisar de outro jogador. | Depois de escolher o *nickname* é criada uma sala (`/en/r/...`) com dois tabuleiros de 10x10: "Your boats" (os meus navios) e o tabuleiro do adversário. | Alta | `UserStory2Test` |
| US3  | Como **jogador**, quero disparar sobre uma posição do tabuleiro do adversário, para tentar afundar os seus navios. | Na minha vez, ao clicar numa célula do tabuleiro do adversário a célula fica marcada como acerto (*hit*) ou água (*no-hit*). | Alta | `UserStory3Test` |
| US4  | Como **jogador**, quero poder desistir de um jogo, para sair de uma partida que já não quero terminar. | O botão "Resign" pede confirmação ("Are you sure you want to continue?"); "Cancel" mantém o jogo; "Resign" termina o jogo e volta à página do Battleship. | Média | `UserStory4Test` |
| US5  | Como **jogador**, quero criar uma sala privada e obter uma ligação para partilhar, para jogar com um amigo. | Ao clicar em "Play with a friend" aparece "Share this link with a friend" com uma ligação da sala (`https://papergames.io/en/r/...`); "Leave room" volta à página do Battleship. | Média | `UserStory5Test` |
| US6  | Como **visitante**, quero ler as regras do jogo na página, para saber como se joga. | A página do Battleship tem a secção "Rules of Battleship game online". | Média | — |
| US7  | Como **jogador**, quero ver a classificação diária (*leaderboard*), para comparar o meu desempenho com o de outros jogadores. | A página mostra a lista ordenada de jogadores com a respetiva pontuação e a ligação "See all". | Baixa | — |
| US8  | Como **jogador**, quero jogar *online* com um jogador aleatório, para defrontar adversários reais. | "Play online with a random player" coloca o jogador numa fila de espera até encontrar adversário. | Média | — |
| US9  | Como **jogador**, quero configurar as opções do jogo contra o robô (roda dentada), para ajustar a dificuldade. | O botão de configuração junto a "Play vs robot" abre as opções do jogo. | Baixa | — |
| US10 | Como **organizador**, quero criar um torneio de Battleship, para jogar com vários amigos. | "Create tournament" abre o formulário de criação de torneio. | Baixa | — |
| US11 | Como **jogador**, quero usar armas especiais durante o jogo, para ter mais estratégias de ataque. | Durante o jogo são mostrados os botões das armas e o número de usos disponíveis de cada uma. | Baixa | — |
| US12 | Como **visitante**, quero navegar para os outros jogos do site (Tic Tac Toe, Connect 4, ...), para experimentar outros jogos. | O menu lateral tem ligações para os outros jogos e cada uma abre a página do jogo respetivo. | Baixa | — |

## Testes de caixa-preta (Selenium WebDriver + POM)

| User story | Page Object (`src/main/java`) | Page Test (`src/test/java`) | Cenário Selenium IDE |
|------------|-------------------------------|-----------------------------|----------------------|
| US1 | `UserStory1` | `UserStory1Test` | `UserStoryTest1` |
| US2 | `UserStory2` | `UserStory2Test` | `UserStoryTest2` |
| US3 | `UserStory3` | `UserStory3Test` | `UserStoryTest3` |
| US4 | `UserStory4` | `UserStory4Test` | `UserStoryTest4` |
| US5 | `UserStory5` | `UserStory5Test` | `UserStoryTest5` |

Os cenários foram também gravados no **Selenium IDE**, no projeto `TestSuite_87907`
(ficheiro [`TestSuite_87907.side`](TestSuite_87907.side) na raiz do projeto).
