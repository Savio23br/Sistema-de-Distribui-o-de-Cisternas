# Sistema de Distribuição de Água para Cisternas Comunitárias

Projeto acadêmico desenvolvido na disciplina de **Programação Orientada a Objetos (POO)** da Universidade Federal Rural do Semi-Árido (UFERSA), Campus Pau dos Ferros.

O sistema tem como objetivo auxiliar no gerenciamento do abastecimento de água em comunidades que utilizam cisternas, permitindo acompanhar os níveis de armazenamento, registrar solicitações de abastecimento, organizar rotas de distribuição e monitorar situações de baixa disponibilidade hídrica.

## Equipe de desenvolvimento

- **Felipe Andrade da Silva**
- **Handson Charles Menezes**
- **João Pedro Cortez Silva**
- **Pedro Lucas Silva Cordeiro**
- **Sávio de Oliveira Jerônimo**

**Docente:** Ruan Pabllo Barbosa Claudino

**Instituição:** Universidade Federal Rural do Semi-Árido (UFERSA) — Campus Pau dos Ferros.

## Objetivo do projeto

O projeto busca oferecer uma solução computacional para apoiar a distribuição de água em comunidades afetadas pela escassez hídrica.

A aplicação organiza o fluxo de abastecimento entre moradores, lideranças comunitárias e motoristas de carros-pipa, considerando as solicitações de água, a prioridade dos atendimentos, a capacidade dos veículos e a situação das cisternas.

Além disso, o sistema permite acompanhar a autonomia estimada dos reservatórios e identificar situações que exigem atenção por meio de alertas.

## Funcionalidades

### Gerenciamento de usuários e autenticação

- Cadastro e autenticação de usuários.
- Diferenciação de acesso conforme o perfil.
- Perfis disponíveis:
  - Morador;
  - Líder comunitário;
  - Motorista de carro-pipa.
- Menus específicos para cada tipo de usuário.

### Gerenciamento de comunidades e cisternas

- Cadastro de comunidades e municípios.
- Cadastro de cisternas com capacidade e nível inicial de água.
- Consulta do nível atual dos reservatórios.
- Cálculo da autonomia estimada da cisterna.
- Atualização do nível de água após operações de abastecimento.

### Chamados de abastecimento

- Abertura de solicitações de abastecimento.
- Definição do volume de água solicitado.
- Atribuição de prioridades.
- Acompanhamento do status dos chamados.
- Aprovação, priorização e cancelamento de solicitações.
- Controle de transições de estado para evitar operações incompatíveis.

### Logística de distribuição

- Cadastro de veículos de transporte de água.
- Verificação da capacidade de transporte.
- Organização de chamados em rotas.
- Ordenação das solicitações por prioridade.
- Confirmação de entregas e atualização do nível das cisternas.

### Monitoramento e alertas

- Simulação de leituras de sensores IoT.
- Atualização do nível da cisterna a partir das leituras.
- Classificação do reservatório conforme seu nível:
  - **NORMAL:** acima de 30% da capacidade;
  - **BAIXO:** até 30% da capacidade;
  - **CRÍTICO:** até 15% da capacidade.
- Geração de alertas para situações que exigem atenção.

## Tecnologias utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java | Linguagem principal de desenvolvimento |
| SQLite | Banco de dados relacional |
| JDBC | Comunicação entre Java e SQLite |
| SQLite JDBC | Driver de conexão com o banco de dados |
| Git e GitHub | Controle de versão e hospedagem do código |
| UML | Modelagem e representação das classes |

## Organização do projeto

O código é organizado em pacotes que representam as principais responsabilidades do sistema:

```text
src/
├── auth/
│   └── AuthService.java
├── database/
│   └── DatabaseManager.java
├── chamados/
│   └── ChamadoAbastecimento.java
├── comunidade/
│   ├── Comunidade.java
│   └── Cisterna.java
├── logistica/
│   ├── Rota.java
│   └── Veiculo.java
├── monitoramento/
│   ├── Alerta.java
│   └── SensorIoT.java
├── usuarios/
│   ├── Usuario.java
│   ├── Morador.java
│   ├── LiderComunitario.java
│   └── MotoristaCarroPipa.java
└── Main.java
```

A estrutura acima representa a organização conceitual dos principais componentes. Outros arquivos auxiliares podem estar presentes no projeto.

### Modelagem UML

O desenvolvimento partiu de uma modelagem inicial mais abrangente, que contemplava diferentes entidades relacionadas à infraestrutura comunitária, monitoramento e logística.

![Diagrama de Classes Abrangente](docs/diagrama-abrangente.jpeg)

Posteriormente, o modelo foi simplificado e reorganizado em pacotes, preservando as principais responsabilidades necessárias para a implementação.

![Diagrama de Classes Resumido](docs/diagrama-resumo.jpeg)

A segunda modelagem, dividida nos pacotes `usuarios`, `comunidade`, `chamados`, `logistica` e `monitoramento`, foi adotada como referência direta para o desenvolvimento das classes Java.

## Banco de dados

A aplicação utiliza SQLite para armazenar informações relacionadas à autenticação, comunidades, cisternas, chamados, veículos, rotas, sensores e alertas.

O acesso ao banco é realizado por meio de JDBC, centralizado na classe `DatabaseManager`.

O banco utilizado pela aplicação é identificado como:

```text
sistem.db
```

A autenticação e o gerenciamento dos cadastros são organizados pela classe `AuthService`.

## Como executar

### Pré-requisitos

- Java JDK instalado;
- Driver SQLite JDBC disponível na pasta `lib/`;
- Terminal ou ambiente de desenvolvimento Java, como Visual Studio Code.

### Compilação

A partir da pasta principal do projeto, execute:

**Windows PowerShell:**

```powershell
New-Item -ItemType Directory -Force out

$files = Get-ChildItem -Recurse src -Filter *.java |
    ForEach-Object { $_.FullName }

javac -cp "lib/sqlite-jdbc-3.47.1.0.jar" -d out $files
```

### Execução

**Windows:**

```powershell
java -cp "out;lib/sqlite-jdbc-3.47.1.0.jar" Main
```

**Linux:**

```bash
java -cp "out:lib/sqlite-jdbc-3.47.1.0.jar" Main
```

Os comandos consideram que `Main` não pertence a um pacote e que o driver está no caminho indicado. Caso a organização dos arquivos seja diferente, ajuste o comando de acordo com a estrutura efetiva do projeto.

## Regras de negócio e validações

O sistema utiliza validações para proteger a integridade das operações. Entre elas:

- Identificadores devem ser válidos.
- Volumes solicitados devem ser positivos.
- Capacidade e nível das cisternas devem respeitar seus limites.
- Veículos devem possuir placa válida e capacidade positiva.
- Chamados cancelados ou entregues não devem aceitar operações incompatíveis com seus estados.
- A confirmação de entrega deve considerar as condições da rota, do chamado, da cisterna e do veículo.

Essas regras são implementadas principalmente nas classes de domínio, evitando concentrar toda a lógica de negócio na interface principal.

## Limitações e trabalhos futuros

A versão atual representa um protótipo acadêmico, com escopo delimitado para a disciplina.

Entre as limitações e possibilidades de evolução estão:

- Ampliar o carregamento e a seleção para múltiplas comunidades e cisternas.
- Completar a persistência de todas as relações entre chamados, solicitantes, cisternas, rotas e veículos.
- Aprimorar a recuperação dos dados e a sincronização das entidades após reiniciar a aplicação.
- Implementar histórico detalhado de entregas e medições.
- Substituir a simulação de sensores por integração com dispositivos IoT reais.
- Aprimorar o tratamento de entradas inválidas e mensagens da interface.
- Desenvolver uma interface gráfica ou aplicação web.
- Reforçar a segurança do armazenamento de credenciais.

## Contexto acadêmico

O desenvolvimento do projeto permitiu aplicar conceitos fundamentais de Programação Orientada a Objetos, como:

- **Abstração:** representação de elementos do domínio por classes.
- **Encapsulamento:** proteção dos atributos e controle de acesso por métodos.
- **Herança:** especialização de usuários conforme seus perfis.
- **Polimorfismo:** utilização de comportamentos associados à hierarquia de usuários.
- **Associação e composição:** representação das relações entre comunidades, cisternas, chamados, rotas e veículos.
- **Tratamento de exceções:** controle de situações inválidas e operações incompatíveis.
- **Persistência:** integração entre objetos Java e um banco de dados relacional SQLite.

O projeto demonstra a aplicação desses conceitos na construção de uma solução voltada a um problema social relevante: a organização e o gerenciamento da distribuição de água em comunidades.

---

**UFERSA — Universidade Federal Rural do Semi-Árido**  
Campus Pau dos Ferros  
Disciplina: Programação Orientada a Objetos