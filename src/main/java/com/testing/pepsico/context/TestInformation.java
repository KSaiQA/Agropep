package com.testing.pepsico.context;

import lombok.Data;

@Data
public class TestInformation {

	private String featureName;
	private String scenarioName;
	private String project;

	public String getFeatureName() {
		return featureName;
	}

	public void setFeatureName(String featureName) {
		this.featureName = featureName;
	}


	public String getScenarioName() {
		return scenarioName;
	}

	public void setScenarioName(String scenarioName) {
		this.scenarioName = featureName;
	}


	public String getProject() {
		return project;
	}

	public void setProject(String project) {
		this.project = project;
	}


}
