package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\91976\\IdeaProjects\\22ndmarBDDCucumber\\src\\test\\java\\Features\\Ex5_ScenarioOutline.feature",
        glue = "Steps"

)

public class Ex5_ScenarioOutlineRunner extends AbstractTestNGCucumberTests
{
}
