# spring-ai-caelus-claude-mcp

Servidor [MCP (Model Context Protocol)](https://modelcontextprotocol.io/) via **STDIO**, construído com
[Spring Boot](https://spring.io/projects/spring-boot) e [Spring AI](https://spring.io/projects/spring-ai).

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring AI 2.1.0 (MCP Server Starter)
- JUnit 5 + AssertJ

## Requisitos

- Java 21+
- Maven (ou use o wrapper `./mvnw`)

## Build

```bash
./mvnw clean package
```

O artefato é gerado em `target/spring-ai-caelus-claude-mcp-0.0.1-SNAPSHOT.jar`.

## Testes

```bash
./mvnw test
```

## Executar

```bash
java -jar target/spring-ai-caelus-claude-mcp-0.0.1-SNAPSHOT.jar
```

Como o transporte é STDIO, o processo fica aguardando mensagens JSON-RPC na entrada padrão.
O logging de console é desligado (`logging.level.root: OFF`) porque o `stdout` é reservado ao protocolo.

## Ferramentas expostas

| Nome               | Descrição                                                        |
|--------------------|------------------------------------------------------------------|
| `current_datetime` | Retorna a data/hora atual em ISO-8601 com offset do fuso.        |
| `echo`             | Repete a mensagem recebida (útil para testar a integração).      |

As ferramentas são declaradas em `src/main/java/br/com/caelus/tools/CaelusTools.java` com
`@McpTool` / `@McpToolParam` e registradas automaticamente pelo starter.

## Configuração no Claude Desktop

Adicione em `claude_desktop_config.json`:

```json
{
  "mcpServers": {
    "caelus": {
      "command": "java",
      "args": [
        "-jar",
        "/caminho/absoluto/para/spring-ai-caelus-claude-mcp-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

## Estrutura do projeto

```
src/
├── main/
│   ├── java/br/com/caelus/
│   │   ├── Startup.java
│   │   └── tools/CaelusTools.java
│   └── resources/application.yml
└── test/
    └── java/br/com/caelus/tools/CaelusToolsTest.java
```
