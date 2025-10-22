package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources", // Özellik dosyalarınızın yolu
        glue = "stepdefinitions", // Adım tanımları ve hooks class'inin oldugu paketiniz
        tags = "@run1 or @run2 or @run3 or @mertcan1 or @mertcan2 or @mertcan3 or @us7 or @us8 or @us9", // Çalıştırmak istediğiniz etiketler
        plugin = {"pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json"},
        monochrome = false
)
public class Runner extends AbstractTestNGCucumberTests {
}
