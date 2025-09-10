package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\91976\\IdeaProjects\\22ndmarBDDCucumber\\src\\test\\java\\Features\\Ex4_useOfBackgroundKeyword.feature",
        glue = "Steps",
        publish = true
)

public class Ex_4_PublishReportRunner extends AbstractTestNGCucumberTests {



}
