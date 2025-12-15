package com.beymen.runner;

import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@Execution(ExecutionMode.CONCURRENT)
@SelectDirectories("src/test/resources/features")
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "com.beymen.steps, com.beymen.steps.hooks"
)
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-reports.html, json:target/cucumber/cucumber.json"
)
public class RunCucumberTest {
}