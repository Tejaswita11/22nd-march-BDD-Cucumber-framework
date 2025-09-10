package Steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Ex_3_PassinputTdFromSDclass
{
    @When("user enter UN as {string}")
    public void user_enter_un_as(String string) {
        System.out.println("Enter UN: "+string);
    }

    @When("user enter PWD as {string}")
    public void user_enter_pwd_as(String string) {
        System.out.println("Enter PWD: "+string);
    }

    @Then("home should be visible with logo text {string}")
    public void home_should_be_visible_with_logo_text(String abcd) {
        System.out.println("home page visible with logo text: "+abcd);
    }



}
