package stepDefinition;

import Web.DriverFactory;
import Web.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.util.List;

public class LoginStepDef {

    LoginPage page = new LoginPage(DriverFactory.getDriver());
    private static final Logger log = LoggerFactory.getLogger(LoginStepDef.class);


    //Create Account -----------------------------------------------------------------------------

    @Given("User is on landing page")
    public void user_is_on_landing_page() {
        log.info("User Landed on Home Page");
    }
    @When("User click on My Account")
    public void user_click_on_my_account() {
        page.clickOnAcceptCookies();
        page.clickOnMyAccount();
        log.info("User clicked on My Account");
    }
    @When("User clicks on create an account button")
    public void user_clicks_on_create_an_account_button() {
        page.clickOnCreateAccount();
    }
    @When("User gives necessary details")
    public void user_gives_necessary_details(List<String> data) {
        page.selectTitle();
        String userEmail = page.passUserDetails(data);
        log.info("User Created Account with "+userEmail);

    }
    @Then("User clicks on Create Account button")
    public void user_clicks_on_create_account_button() {
       // page.clickOnCreateAccountButton();
    }

    //Login into Account -------------------------------------------------------------------------

    @When("User passed valid email {string} and password {string}")
    public void user_passed_valid_email_and_password(String email, String pass) {
        page.setLoginEmailAndPassword(email,pass);
        log.info("User entered valid email address and password");
    }
    @Then("User logs in to the website")
    public void user_logs_in_to_the_website() {
        boolean available = page.verifySignOutButtonAvailable();
        if(available){
            log.info("User Logged into the Website");
        }
    }

    //Login into Account and Search---------------------------------------------------------------

    @When("User click on search bar and type {string}")
    public void user_click_on_search_bar_and_type(String product) {
        boolean verifyProduct = page.searchProductAndVerify(product);
        if(verifyProduct){
            log.info("Product Verified!!");
        }
        else{
            log.error("Product not Verified!!");
            Assert.fail("It is False");
        }
    }

}
