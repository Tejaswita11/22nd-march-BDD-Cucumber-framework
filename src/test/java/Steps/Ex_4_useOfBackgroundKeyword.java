package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Ex_4_useOfBackgroundKeyword {

    @Then("title of the home page is validated")
    public void title_of_the_home_page_is_validated() {
        System.out.println("verified title of home page");
    }

    @Then("click on logout button")
    public void click_on_logout_button() {
        System.out.println("click on logout button");
    }

    @Then("verify user is logged out from app")
    public void verify_user_is_logged_out_from_app() {
        System.out.println("verified app logged from app");
    }


    public static class OrdersDetailsHooksSteps {


        @Given("user should get logged in")
        public void user_should_get_logged_in() {
            System.out.println("At login page");

        }

        @Given("user should be at orders page")
        public void user_should_be_at_orders_page() {
            System.out.println("At orders page");

        }

        @When("user click on current orders")
        public void user_click_on_current_orders() {
            System.out.println("click on current orders");
        }

        @Then("user should see currently placed order")
        public void user_should_see_currently_placed_order() {
            System.out.println("currently placed order visible");
        }

        @When("user click on past orders")
        public void user_click_on_past_orders() {
            System.out.println("click on past orders");

        }

        @Then("user should see previously placed order")
        public void user_should_see_previously_placed_order() {
            System.out.println("previously placed order visible");

        }

        @When("user click on cancel orders")
        public void user_click_on_cancel_orders() {
            System.out.println("click on cancel orders");
        }

        @Then("user should see canceled order info")
        public void user_should_see_canceled_order_info() {
            System.out.println("canceled order visible");
        }

    }
}
