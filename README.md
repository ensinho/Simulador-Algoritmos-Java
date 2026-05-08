## ANALISE COMPARATIVA DE ALGORITMOS DE SUBSTITUICAO DE PAGINAS EM JAVA
## LINK DO GITHUB: https://github.com/ensinho/Simulador-Algoritmos-Java

Autor 1: Enzo Esmeraldo

Palavras-chave: memoria virtual. substituicao de paginas. fifo. lru. relogio. algoritmo otimo.

## Resumo

Este artigo apresenta o desenvolvimento de um simulador de substituicao de paginas implementado em Java com interface grafica Swing. O objetivo do projeto foi comparar o comportamento dos algoritmos FIFO, LRU, Relogio (segunda chance) e Otimo, considerando o numero de faltas de pagina para uma mesma cadeia de referencias e diferentes quantidades de molduras de memoria. Como principal contribuicao, o simulador oferece uma visualizacao tabular e grafica dos resultados, facilitando a compreensao dos impactos de cada estrategia de substituicao no desempenho da memoria virtual. Os resultados obtidos mostram que o algoritmo Otimo estabelece o limite teorico inferior de faltas, enquanto o LRU tende a se aproximar desse desempenho em cenarios praticos. O FIFO e o Relogio, por sua vez, apresentam comportamento intermediario, com destaque para a ocorrencia da anomalia de Belady em determinadas configuracoes.


## Instalacao e Execucao

### Requisitos

- **Java Development Kit (JDK)**: Versao 11 ou superior
- **Sistema Operacional**: Windows, macOS ou Linux
- **Gerenciador de Dependencias**: Nenhum

### Como Executar

#### Opcao 1: Via Terminal (Linux/macOS)

1. **Navegue ate o diretorio do projeto:**
   ```bash
   cd /caminho/para/PageReplacementSimulator
   ```

2. **Compile o arquivo Java:**
   ```bash
   javac src/Simulador.java
   ```

3. **Execute a aplicacao:**
   ```bash
   java -cp src Simulador
   ```

#### Opcao 2: Via Terminal 

1. **Abrir o CMD:**
   ```cmd
   cd C:\caminho\para\PageReplacementSimulator
   ```

2. **Compile o código Java:**
   ```cmd
   javac src\Simulador.java
   ```

3. **Execute a aplicacao:**
   ```cmd
   java -cp src Simulador
   ```

#### Opcao 3: Via IDE

1. **Abra a IDE e importe o projeto**
2. **Localize o arquivo `src/Simulador.java`**
3. **Clique com botao direito e selecione "Run" ou pressione `Shift+F10` (IntelliJ) / `Ctrl+F11` (Eclipse)**

### Uso da Aplicacao

A interface grafica permitira:

- **Inserir uma cadeia de paginas**: Digite numeros separados por virgula (ex: `7,0,1,2,0,3,0,4,2,3`)
- **Definir numero de molduras**: Indique quantas molduras de memoria estao disponiveis
- **Clicar em "Simular"**: Executa todos os 4 algoritmos simultaneamente
- **Visualizar resultados**: Tabela com faltas de pagina para cada algoritmo
- **Ver grafico comparativo**: Abas permitem alternar entre visualizacao de tabela e grafico de barras

#### Exemplos Rapidos

Clicar nas opções "Exemplo 1", "Exemplo 2"...  para testar com modelos predefinidas.


## Introducao

Nos sistemas operacionais modernos, a memoria virtual permite que programas utilizem mais memoria do que a quantidade fisica disponivel na RAM. Para isso, o sistema operacional faz o gerenciamento das paginas entre memoria principal e armazenamento secundario. Quando uma nova pagina precisa ser carregada e não existem molduras livres, torna-se necessario escolher qual pagina sera removida da memoria.

Esse problema e tratado pelos algoritmos de substituicao de paginas, que possuem diferentes estrategias para decidir qual pagina deve sair. Dependendo do padrao de acesso das paginas, alguns algoritmos podem apresentar desempenho melhor que outros, reduzindo a quantidade de faltas de pagina e melhorando o aproveitamento da memoria.

Durante a disciplina de Sistemas Operacionais, algoritmos como FIFO, LRU, Relogio e Otimo sao frequentemente estudados de forma teorica. No entanto, apenas observar os conceitos não deixa tao claro como eles se comportam na pratica. Por isso, este trabalho propoe a implementacao de um simulador em Java para comparar esses algoritmos utilizando diferentes cadeias de referencia e quantidades de molduras.

O objetivo principal foi observar como cada politica reage em diferentes cenarios e analisar quais estrategias conseguem aproveitar melhor a localidade das referencias.

## Metodologia

O projeto foi desenvolvido em Java utilizando Swing para a interface grafica. A ideia inicial era criar uma aplicacao simples que permitisse inserir uma cadeia de paginas e visualizar rapidamente o comportamento dos algoritmos de substituicao.

A entrada da aplicacao consiste em uma sequencia de paginas separadas por virgula e uma quantidade de molduras de memoria. A partir disso, o sistema executa cada algoritmo e calcula o total de faltas de pagina.

Os algoritmos implementados foram:

FIFO (First In, First Out): remove a pagina mais antiga presente na memoria.
LRU (Least Recently Used): remove a pagina menos utilizada recentemente.
Relogio (Clock/Segunda Chance): utiliza bits de referencia para aproximar o comportamento do LRU com menor custo computacional.
Otimo: remove a pagina cujo proximo uso demorara mais para acontecer.

Durante a implementacao, foi possivel perceber diferencas importantes entre os algoritmos. O FIFO apresentou implementacao mais simples, enquanto o LRU exigiu maior controle sobre a ordem de uso das paginas. Ja o algoritmo Relogio precisou do gerenciamento adicional do ponteiro circular e dos bits de referencia.

Para os testes iniciais, foi utilizada uma cadeia classica:

7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1

Tambem foram criados outros conjuntos de entrada para simular diferentes padrões de acesso:

Modelo A: comportamento mesclado entre repeticao e insercao de novas paginas.
Modelo B: alta localidade temporal, com reutilizacao frequente das mesmas paginas.
Modelo C: baixa localidade, simulando uma maior rotacao de paginas.

A interface foi organizada com tabelas e graficos de barras para facilitar a visualizacao dos resultados e tornar a comparacao mais intuitiva.

## Resultados e Discussao

Com tres molduras de memoria e a cadeia padrao, o simulador retornou os seguintes valores:

| Algoritmo | Faltas de Pagina |
|-----------|------------------|
| FIFO      | 15               |
| LRU       | 12               |
| Relogio   | 14               |
| Otimo     | 9                |

Ao variar o numero de molduras, os resultados observados foram:

| Molduras | FIFO | LRU | Relogio | Otimo |
|----------|------|-----|---------|-------|
| 2        | 15   | 17  | 15      | 13    |
| 3        | 15   | 12  | 14      | 9     |
| 4        | 10   | 8   | 9       | 8     |
| 5        | 9    | 7   | 9       | 7     |

Os dados mostram aspectos teoricos importantes. O algoritmo Otimo apresentou ( como esperado ), em todos os cenarios, o menor numero de faltas ou desempenho similar, confirmando seu papel como limite inferior ideal. O LRU apresentou comportamento consistente e proximo ao Otimo em configuracoes com maior numero de molduras. O algoritmo Relogio manteve desempenho intermediario, conforme esperado por ser uma aproximacao eficiente do LRU. Ja o FIFO mostrou uma situacao classica de anomalia de Belady, em que o aumento de molduras não produz melhora proporcional, evidenciando que sua politica de substituicao não considera localidade temporal.

Com o objetivo de produzir uma comparacao mais abrangente, tambem foram executados os Modelos B e C, mantendo o mesmo intervalo de molduras (2 a 5).

### Modelo B (alta localidade)

| Molduras | FIFO | LRU | Relogio | Otimo |
|----------|------|-----|---------|-------|
| 2        | 13   | 10  | 13      | 9     |
| 3        | 9    | 6   | 9       | 6     |
| 4        | 8    | 6   | 8       | 5     |
| 5        | 5    | 5   | 5       | 5     |

No Modelo B, observa-se queda acentuada nas faltas conforme o aumento das molduras, pois a cadeia concentra referencias em um subconjunto pequeno de paginas. Nesse contexto, LRU e Otimo convergem rapidamente para resultados muito proximos, enquanto FIFO e Relogio acompanham a tendencia de melhora com pequena diferenca absoluta.

### Modelo C (baixa localidade)

| Molduras | FIFO | LRU | Relogio | Otimo |
|----------|------|-----|---------|-------|
| 2        | 20   | 20  | 20      | 19    |
| 3        | 20   | 20  | 20      | 18    |
| 4        | 20   | 20  | 20      | 17    |
| 5        | 20   | 20  | 20      | 16    |

No Modelo C, praticamente não existe reaproveitamento imediato das paginas. Como a cadeia possui muitas referencias diferentes em sequencia, quase todos os algoritmos acabam sofrendo um numero elevado de faltas.

Nesse caso, FIFO, LRU e Relogio apresentaram resultados muito parecidos. Isso mostra que, quando a localidade temporal e baixa, mesmo algoritmos mais inteligentes possuem dificuldade para obter vantagem significativa. O Otimo ainda conseguiu desempenho melhor, mas com ganhos menores em comparacao aos outros modelos.

### Sintese comparativa dos modelos

Uma visao consolidada mostra que os algoritmos reagem de maneira distinta ao perfil de carga. Em cadeias com alta localidade, o custo de faltas diminui rapidamente com o aumento de molduras. Em cadeias dispersas, o ganho existe, mas em ritmo menor, pois o conjunto de trabalho excede com frequencia a capacidade disponivel.

Do ponto de vista pratico, os resultados sugerem alguns pontos interessantes. Primeiro, não existe algoritmo universalmente melhor em custo de implementacao e desempenho simultaneamente. Segundo, politicas que consideram historico recente (LRU e aproximacoes) tendem a obter vantagem em cargas realistas. Terceiro, a escolha do numero de molduras pode ser tao importante quanto a propria politica de substituicao, sobretudo em ambientes com multiprogramacao intensa.

## Conclusao

O desenvolvimento do simulador permitiu observar na pratica o funcionamento dos algoritmos de substituicao de paginas estudados teoricamente na disciplina. A utilizacao de Java e Swing foi suficiente para construir uma interface simples e funcional para os testes.

Os experimentos mostraram que o algoritmo Otimo serve como referencia ideal de desempenho, embora não seja aplicavel em sistemas reais. O LRU apresentou bons resultados em cenarios com maior localidade temporal, enquanto o Relogio demonstrou ser uma alternativa interessante por aproximar o comportamento do LRU com menor complexidade.

O FIFO se destacou pela simplicidade de implementacao, mas tambem apresentou as maiores limitacoes em alguns testes. Alem disso, os resultados reforcaram como o padrao de acesso das paginas influencia diretamente o desempenho dos algoritmos.

De forma geral, o projeto ajudou a compreender melhor os impactos das politicas de substituicao de paginas e mostrou como simulacoes praticas podem complementar o aprendizado teorico em Sistemas Operacionais.

## Referencias

TANENBAUM, Andrew S.; BOS, Herbert. Sistemas Operacionais Modernos. 4. ed. Sao Paulo: Pearson, 2016.
