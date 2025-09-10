package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "C:\\Users\\91976\\IdeaProjects\\22ndmarBDDCucumber\\src\\test\\java\\Features\\Ex6_ScenarioOutline_And_Scenario_inSingleFeaturefile.feature",
        glue = "Steps"
)

public class Ex6_ScenarioOutlineAndScenarioInSameFileRunner extends AbstractTestNGCucumberTests {
}












//no need of step definition class as we already have step defintion class for scenario outline