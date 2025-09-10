package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

   features = "C:\\Users\\91976\\IdeaProjects\\22ndmarBDDCucumber\\src\\test\\java\\Features\\Ex3_PassInputTDFromFeatureFileIntoStepDefinitionclass.feature",
              glue = "Steps"
        )

public class Ex3_PassInputTDFromFeatureFileIntoSDClassRunner extends AbstractTestNGCucumberTests
{
}
