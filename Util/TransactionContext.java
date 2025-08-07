package com.example.Student.Util;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionContext {

	private String correlationId;

	private String ApplicationLabel;

	public String getCorrelationId() {
		return this.correlationId;
	}

	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}

	public String getApplicationLabel() {
		return this.ApplicationLabel;
	}

	public void setApplicationLabel(String applicationLabel) {
		this.ApplicationLabel = applicationLabel;
	}

	public String toString() {
		return "TransactionContext [correlationId=" + this.correlationId + ", ApplicationLabel=" + this.ApplicationLabel
				+ "]";
	}

}

