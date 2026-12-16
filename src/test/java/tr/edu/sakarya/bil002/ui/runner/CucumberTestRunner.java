package tr.edu.sakarya.bil002.ui.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Koşucu: "mvn test" bu sınıfı bulur, Cucumber motorunu başlatır.
 * - features klasöründeki tüm .feature dosyalarını çalıştırır,
 * - adım tanımlarını (ve Hooks'u) stepdefs paketinde arar,
 * - konsola okunur çıktı (pretty) ve target/cucumber.html raporu üretir.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "tr.edu.sakarya.bil002.ui.stepdefs")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber.html")
public class CucumberTestRunner {
}
