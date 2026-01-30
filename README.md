<p align="center">
  <img src="https://img.shields.io/badge/Java-17-blue?style=for-the-badge&logo=java&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/License-MIT-green?style=for-the-badge" alt="License">
  <img src="https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge" alt="Build">
</p>

<h1 align="center">📊 Gestor de Ativos Financeiros</h1>

<p align="center">
  <strong>Sistema profissional para gestão de carteira de investimentos com cálculos precisos e relatórios detalhados.</strong>
</p>

---

## 📖 Sumário
- [🚀 Funcionalidades](#-funcionalidades)
- [🛠️ Tecnologias](#️-tecnologias)
- [📁 Estrutura do Projeto](#-estrutura-do-projeto)
- [🧮 Fórmulas Implementadas](#-fórmulas-implementadas)
- [🚦 Como Executar](#-como-executar)
- [🎯 Padrões de Projeto](#-padrões-de-projeto)
- [📊 Próximas Funcionalidades](#-próximas-funcionalidades)
- [🤝 Contribuição](#-contribuição)
- [📄 Licença](#-licença)

---

## 🚀 Funcionalidades

| Recurso | Descrição |
| :--- | :--- |
| ✅ **Registro** | Compra e venda de ativos com validação. |
| 📊 **Cálculo** | Preço médio ponderado automático. |
| 💰 **Performance** | ROI e lucro/prejuízo em tempo real. |
| 📈 **Diversificação** | Composição percentual da carteira. |
| 💾 **Persistência** | Armazenamento seguro em JSON. |
| 🔒 **Validação** | Prevenção de erros e exceções customizadas. |

---

## 🛠️ Tecnologias

- **Java 17+**: Linguagem base.
- **BigDecimal**: Cálculos monetários de alta precisão.
- **Java Time API**: Manipulação profissional de datas.
- **Streams API**: Processamento eficiente de coleções.
- **GSON**: Serialização e desserialização JSON.
- **JUnit 5**: Garantia de qualidade via testes unitários.

---

## 📁 Estrutura do Projeto

```text
gestor-ativos/
├── src/main/java/br/com/gestorativos/
│   ├── model/       # Entidades do domínio
│   ├── service/     # Lógica de negócio
│   ├── repository/  # Persistência de dados
│   ├── exception/   # Exceções customizadas
│   └── util/        # Utilitários
└── src/test/java/   # Testes unitários
```

---

## 🧮 Fórmulas Implementadas

### Preço Médio Ponderado
Utilizado para calcular o custo médio de aquisição de um ativo.
$$PM = \frac{\sum (Quantidade_i \times Preço_i)}{\sum Quantidade_i}$$

### Return on Investment (ROI)
Métrica de performance do investimento.
$$ROI = \left( \frac{\text{Valor Atual} - \text{Valor Investido}}{\text{Valor Investido}} \right) \times 100$$

---

## 🚦 Como Executar

### 1. Clone o repositório
```bash
git clone https://github.com/seu-usuario/gestor-ativos.git
cd gestor-ativos
```

### 2. Compile o projeto
```bash
mvn clean compile
```

### 3. Execute a aplicação
```bash
mvn exec:java -Dexec.mainClass="br.com.gestorativos.MainApp"
```

### 4. Testes
```bash
mvn test
```

### 💡 Exemplo de Uso
```java
// Registrar uma compra
GestorCarteira gestor = new GestorCarteira(repository);
Transacao compra = gestor.registrarTransacao(
    "PETR4", 
    TipoTransacao.COMPRA, 
    new BigDecimal("100"), 
    new BigDecimal("25.50")
);

// Gerar relatório de performance
Map<String, Object> relatorio = gestor.gerarRelatorioPerformance(
    new BigDecimal("30.00")
);
```

---

## 🎯 Padrões de Projeto

- **Repository Pattern**: Separação clara da camada de persistência.
- **Service Layer**: Centralização da lógica de negócio e regras.
- **Custom Exceptions**: Tratamento de erros robusto e semântico.
- **Immutable Objects**: Garantia de integridade para objetos de valor.

---

## 📊 Próximas Funcionalidades

- [ ] Importação de transações via CSV.
- [ ] API REST para integração com outros sistemas.
- [ ] Dashboard web responsivo.
- [ ] Notificações de preço em tempo real.
- [ ] Relatórios gráficos detalhados.

---

## 🤝 Contribuição

1. Faça um **Fork** do projeto.
2. Crie uma **Branch** (`git checkout -b feature/nova-funcionalidade`).
3. Faça o **Commit** (`git commit -m 'Add nova funcionalidade'`).
4. Faça o **Push** (`git push origin feature/nova-funcionalidade`).
5. Abra um **Pull Request**.

---

## 📄 Licença

Este projeto está licenciado sob a licença **MIT**. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

<p align="center">
  Desenvolvido com esforço para a comunidade de investidores e desenvolvedores Java.
</p>

---

## 🔧 Configurações (pom.xml)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>br.com.gestorativos</groupId>
    <artifactId>gestor-ativos</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.10.1</version>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>5.9.2</version>
            <scope>test</scope>
        </dependency>
    </dependencies>
</project>
```