package com.testing.pepsico.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

@JsonInclude(NON_NULL)
@Data
public class Timeouts {

	@JsonProperty
	private Long explicit;

	@JsonProperty
	private Long implicit;

	@JsonProperty
	private Long pageLoad;

	@JsonProperty
	private Long script;

	@JsonProperty
	private Long polling;

	public Long getExplicit() {
		return explicit;
	}

	public long getPolling() {
		return polling;
	}

	public void setPolling(long polling) {
		this.polling = polling;
	}
}
