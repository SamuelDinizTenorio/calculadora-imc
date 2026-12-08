# Calculadora de IMC (CLI em Java)

Aplicação de linha de comando (CLI) desenvolvida em Java 17 para o cálculo e classificação do Índice de Massa Corporal (IMC), com foco em boas práticas de orientação a objetos, validação de entradas, testes automatizados (unitários e de integração) e cobertura de código.

---

## 📋 Funcionalidades

- Menu interativo via terminal para calcular o IMC ou encerrar a aplicação.
- Validação de dados de entrada (nome não pode ser em branco; peso e altura devem ser números finitos e maiores que zero).
- Cálculo do IMC utilizando a fórmula: $\text{IMC} = \frac{\text{peso}}{\text{altura}^2}$.
- Classificação automática do resultado de acordo com a tabela padrão:

| Faixa de IMC | Classificação |
|---|---|
| Abaixo de 18,5 | Abaixo do peso |
| 18,5 a 24,99 | Peso normal |
| 25,0 a 29,99 | Sobrepeso |
| 30,0 a 34,99 | Obesidade Grau I |
| 35,0 a 39,99 | Obesidade Grau II (Severa) |
| 40,0 ou mais | Obesidade III (Mórbida) |

---

## 🛠️ Tecnologias e Ferramentas

- **Java 17**
- **Maven** (gerenciamento de dependências e build)
- **JUnit 5** (testes unitários e parametrizados)
- **AssertJ** (asserções fluentes)
- **Mockito** (mocks para testes unitários)
- **Maven Surefire Plugin** (execução de testes unitários)
- **Maven Failsafe Plugin** (execução de testes de integração)
- **JaCoCo** (relatório de cobertura de código)
- **GitHub Actions** (CI/CD para build, testes e cobertura)

---

## 📁 Estrutura do Projeto

```text
calculadora-imc/
├── .github/
│   └── workflows/
│       └── ci.yml                 # Pipeline de CI no GitHub Actions
├── src/
│   ├── main/java/com/samuel/
│   │   ├── App.java               # Ponto de entrada da aplicação
│   │   ├── cli/IMCCli.java        # Interface de linha de comando e leitura de entradas
│   │   ├── enums/IMCClassification.java
│   │   ├── exception/InvalidDataException.java
│   │   ├── model/Person.java      # Modelo de domínio com validações
│   │   └── service/CalculateIMC.java
│   └── test/java/com/samuel/
│       ├── AppTest.java
│       ├── integration/cli/IMCCliIT.java  # Testes de integração ponta a ponta
│       └── unit/                          # Testes unitários (cli, model, service)
└── pom.xml
```

---

## 🚀 Como Executar

### Pré-requisitos
- **JDK 17** ou superior instalado
- **Maven** instalado

### Compilar e executar a aplicação

```bash
mvn compile exec:java -Dexec.mainClass="com.samuel.App"
```

Ou empacotando e executando o `.jar`:

```bash
mvn package
java -cp target/calculadora-imc-1.0-SNAPSHOT.jar com.samuel.App
```

---

## 🧪 Testes e Cobertura de Código

### Executar apenas os testes unitários
```bash
mvn test
```

### Executar testes unitários, de integração e gerar relatório JaCoCo
```bash
mvn clean verify
```

Após a execução, o relatório HTML de cobertura do JaCoCo estará disponível em:
```text
target/site/jacoco/index.html
```

---

## 🔄 Integração Contínua (CI)

O repositório conta com uma pipeline configurada no GitHub Actions (`.github/workflows/ci.yml`) que é acionada automaticamente em eventos de `push` e `pull_request` para a branch `main` (ou manualmente via `workflow_dispatch`).

A pipeline executa:
1. Build com JDK 17 (Temurin) e cache do Maven.
2. Execução completa de testes unitários e de integração (`mvn -B clean verify`).
3. Publicação de um resumo da cobertura JaCoCo no *Step Summary* da execução.
4. Upload dos artefatos de relatório do JaCoCo e dos relatórios do Surefire/Failsafe.
