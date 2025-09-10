package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Ex5_ScenarioOutlineSteps
{

    @Given("user in at signup page")
    public void user_in_at_signup_page() {

        System.out.println("at signup page");

    }

    @When("user enters {string} inside form")
    public void user_enters_inside_form(String name) {
        System.out.println("User entered Name: "+name);
    }

    @When("user enters age as {int}")
    public void user_enters_age_as(Integer age) {
        System.out.println("User entered age: "+age);
    }

    @When("user confirm gender as {string}")
    public void user_confirm_gender_as(String gender) {
        System.out.println("User select gender: "+gender);
    }

    @Then("user gets created")
    public void user_gets_created() {
        System.out.println("------User created------");
    }





}
