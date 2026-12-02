package br.com.caelus.tools;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.OffsetDateTime;

import org.junit.jupiter.api.Test;

class CaelusToolsTest {

	private final CaelusTools tools = new CaelusTools();

	@Test
	void echoShouldReturnTheSameMessage() {
		assertThat(tools.echo("olá, MCP")).isEqualTo("olá, MCP");
	}

	@Test
	void currentDateTimeShouldReturnAnIsoOffsetDateTime() {
		assertThat(OffsetDateTime.parse(tools.currentDateTime())).isNotNull();
	}

}
