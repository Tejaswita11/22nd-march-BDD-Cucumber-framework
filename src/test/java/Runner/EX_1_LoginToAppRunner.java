package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "C:\\Users\\91976\\IdeaProjects\\22ndmarBDDCucumber\\src\\test\\java\\Features\\Ex_1 LoginToAppWithoutTestData.feature",
        glue = "Steps",
        publish = true

)
public class EX_1_LoginToAppRunner extends AbstractTestNGCucumberTests
{
}
