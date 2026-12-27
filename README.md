# Codes-Java

14 projetos independentes para estudar Java. Cada pasta tem seu próprio diretório de fontes. Abra um projeto por vez e configure a pasta `src` como raiz dos fontes para evitar conflitos entre classes chamadas `Main`.

## Por onde começar

| Tema | Projeto | Ponto de entrada |
|---|---|---|
| Lógica e métodos auxiliares | [Projeto_Logica_01](Projeto_Logica_01/src) | Main |
| Cálculo de preços e modificador final | [Atributos e métodos finais](Atributos_e_métodos_finais/src) | CalculadoraPrecoVenda |
| Veículos e especialização de classes | [Herança](herança/src/herança) | Frota |
| Avaliação de alunos | [Interfaces](interfaces/src/interfaces) | AvaliacaoAluno |
| Operações matemáticas | [Polimorfismo](polimorfismo/src/polimorfismo) | CalculadoraControle |
| Organização de uma calculadora | [Padrões de projeto](Padroes_projeto_orientados_objeto/src) | Main |
| Jogo com bola e raquetes | [Pong](pong/src/pong) | Game |

## Executar o Pong

Com o JDK instalado, rode na raiz do repositório em PowerShell.

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Path 'pong/src/pong/*.java').FullName
java -cp out pong.Game
```

Para estudar o movimento da bola, comece em [Ball.java](pong/src/pong/Ball.java) e acompanhe as chamadas em [Game.java](pong/src/pong/Game.java).
