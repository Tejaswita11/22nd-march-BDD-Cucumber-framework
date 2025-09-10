package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultiplrScenarios_LoginSteps2
{
    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("user is at login page");
    }

    @When("user enter PWD")
    public void user_enter_pwd() {
        System.out.println("user enter pwd");

    }

    @When("user click on login button")
    public void user_click_on_login_button() {
        System.out.println("user click on login btn");


    }

    @Then("the user is redirected to the home page")
    public void the_user_is_redirected_to_the_home_page() {
        System.out.println("redirected to home page");

    }

    @Then("title of page should be visible")
    public void title_of_page_should_be_visible() {
        System.out.println("title verified");
    }



}
