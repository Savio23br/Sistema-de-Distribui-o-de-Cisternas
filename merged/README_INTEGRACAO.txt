INTEGRACAO - SISTEMA DE DISTRIBUICAO DE CISTERNAS

Conteudo:
- src/: codigo-fonte integrado.
- lib/sqlite-jdbc-3.47.1.0.jar: driver JDBC do SQLite.

Compilacao (a partir da pasta do projeto):
  mkdir build
  javac -cp lib/sqlite-jdbc-3.47.1.0.jar -d build $(find src -name "*.java")

Execucao:
  java -cp "build:lib/sqlite-jdbc-3.47.1.0.jar" Main

No Windows PowerShell, use ; no classpath:
  java -cp "build;lib/sqlite-jdbc-3.47.1.0.jar" Main

A compilacao foi verificada com sucesso nesta integracao.

ATENCAO - PENDENCIAS ANTES DA ENTREGA:
1. A interface ainda possui entradas numericas que podem gerar NumberFormatException em alguns menus.
2. Existem blocos catch vazios em Main.java e AuthService.java; eles precisam exibir mensagens claras.
3. O esquema SQLite atual ainda nao persiste todos os relacionamentos do diagrama (solicitante, aprovador, cisterna no chamado; veiculo na rota; cisterna no sensor).
4. Chamados sao mantidos na lista da rota em memoria e ainda nao sao recarregados do banco ao iniciar o programa.
5. O login ainda armazena senha em texto puro.
6. O fluxo atual cria chamado com solicitante somente quando o usuario logado e Morador; os menus e fluxos de motorista devem ser validados pelo grupo.
7. O construtor compatível de Morador permite autenticação sem comunidade associada; Main associa o morador a comunidade carregada durante a sessão, mas essa associação ainda nao e persistida.
8. Validar manualmente todos os perfis, fluxos e o banco em uma maquina limpa antes da apresentacao.

A integracao preserva a interface, AuthService, DatabaseManager e driver JDBC do ZIP dos colegas; recupera os modelos de dominio do ZIP original e adiciona construtores de compatibilidade para manter a integracao compilavel.
