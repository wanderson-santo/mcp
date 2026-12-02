package br.com.caelus.tools;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

/**
 * Ferramentas expostas pelo servidor MCP.
 *
 * <p>Basta anotar métodos com {@link McpTool} em um bean Spring para que o
 * starter do Spring AI os registre automaticamente no servidor MCP.</p>
 */
@Component
public class CaelusTools {

	@McpTool(name = "current_datetime",
			description = "Retorna a data e a hora atuais no formato ISO-8601, incluindo o offset do fuso horário do sistema.")
	public String currentDateTime() {
		return OffsetDateTime.now().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
	}

	@McpTool(name = "echo",
			description = "Repete a mensagem informada. Útil para validar a integração MCP.")
	public String echo(
			@McpToolParam(description = "Mensagem que será repetida", required = true) String message) {
		return message;
	}

}
