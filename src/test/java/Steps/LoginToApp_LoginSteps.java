package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginToApp_LoginSteps
{
    @Given("user is at login page")
    public void user_is_at_login_page() {
        System.out.println("user is at login page");
    }

    @When("user enter UN")
    public void user_enter_un() {
        System.out.println("user enter UN");
    }

    @When("user enter pwd")
    public void user_enter_pwd() {
        System.out.println("user enter pwd");
    }

    @When("user click on login btn")
    public void user_click_on_login_btn() {
        System.out.println("user click on login button");

    }


}
