package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "C:\\Users\\91976\\IdeaProjects\\22ndmarBDDCucumber\\src\\test\\java\\Features\\Ex7_OrderssDetailsHooks.feature",
        glue={"Steps","Hooks"}
)

public class Ex_7_OrdersDetailsHooksRunner extends AbstractTestNGCucumberTests
{
}
