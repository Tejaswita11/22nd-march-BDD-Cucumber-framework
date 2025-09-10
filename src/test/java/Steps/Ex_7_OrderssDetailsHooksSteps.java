package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Ex_7_OrderssDetailsHooksSteps

{

    @Given("user should get logged In")
    public void user_should_get_logged_in() {
        System.out.println("At login page");
    }

    @Given("user should be at orders Page")
    public void user_should_be_at_orders_page() {
        System.out.println("At orders page");
    }

    @When("user click on current Orders")
    public void user_click_on_current_orders() {
        System.out.println("click on current orders");
    }

    @Then("user should see currently placed Order")
    public void user_should_see_currently_placed_order() {
        System.out.println("currently placed order visible");
    }

    @When("user click on past Orders")
    public void user_click_on_past_orders() {
        System.out.println("click on past orders");
    }

    @Then("user should see previously placed Order")
    public void user_should_see_previously_placed_order() {
        System.out.println("previously placed order visible");

    }

    @When("user click on cancel Orders")
    public void user_click_on_cancel_orders() {
        System.out.println("click on cancel orders");

    }

    @Then("user should see canceled order Info")
    public void user_should_see_canceled_order_info() {
        System.out.println("canceled order visible");
    }


}
