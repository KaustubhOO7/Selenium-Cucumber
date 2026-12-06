package Web;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;



import java.util.List;

public class LoginPage extends BaseClass {
    public LoginPage(WebDriver driver){
        super(driver);
    }

    @FindBy(id = "onetrust-accept-btn-handler")
    private WebElement cookie;

    @FindBy(xpath = "//a[@href='/login']")
    private WebElement myAccount;

    @FindBy(xpath = "//button[contains(text(),'Create an Account')]")
    private WebElement createAccount;

    @FindBy(id = "register.title")
    private WebElement dropDown;

    @FindBy(id = "register.firstName")
    private WebElement firstName;

    @FindBy(id = "register.lastName")
    private WebElement lastName;

    @FindBy(id = "register.email")
    private WebElement email;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "register.checkPwd")
    private WebElement checkPwd;

    @FindBy(id = "emailConsentForm.consentGiven1")
    private WebElement emailConsent;

    @FindBy(id = "registerChkTermsConditions")
    private WebElement termsConditions;

    @FindBy(id = "registerSubmitButton")
    private WebElement createAccountButton;

    @FindBy(id = "j_username")
    private WebElement loginEmail;

    @FindBy(id = "j_password")
    private WebElement loginPass;

    @FindBy(id = "loginSubmitButton")
    private WebElement loginButton;

    @FindBy(id = "logout")
    private WebElement signoutButton;

    @FindBy(className = "dismiss-popup")
    private WebElement popupClose;

    @FindBy(css = ".search-bar")
    private WebElement searchBar;

    @FindBy(css = ".productTileBrand")
    private List<WebElement> products;


    public void clickOnAcceptCookies(){
        wait.until(ExpectedConditions.visibilityOf(cookie));
        cookie.click();
    }

    public void clickOnMyAccount(){
        wait.until(ExpectedConditions.visibilityOf(myAccount));
        myAccount.click();
    }

    public void clickOnCreateAccount(){
        wait.until(ExpectedConditions.visibilityOf(myAccount));
        createAccount.click();
    }

    public void selectTitle(){
        Select select = new Select(dropDown);
        select.selectByIndex(3);
    }

    public String passUserDetails(List<String> data){
        firstName.sendKeys(data.get(0));
        lastName.sendKeys(data.get(1));

        String userEmail = data.get(2);
        String[] array = userEmail.split("@");
        int val = (int)(Math.random()*1000);
        userEmail = array[0]+"+"+val+"@"+array[1];

        email.sendKeys(userEmail);
        password.sendKeys(data.get(3));
        checkPwd.sendKeys(data.get(3));

        if(!emailConsent.isSelected()){
            emailConsent.click();
        }
        if(!termsConditions.isSelected()){
            termsConditions.click();
        }
        return userEmail;
    }

    public void clickOnCreateAccountButton(){
        wait.until(ExpectedConditions.elementToBeClickable(createAccountButton));
        createAccountButton.click();
    }

    public void setLoginEmailAndPassword(String email,String pwd){
        wait.until(ExpectedConditions.elementToBeClickable(popupClose));
        popupClose.click();

        loginEmail.sendKeys(email);
        loginPass.sendKeys(pwd);
        loginButton.click();
    }

    public boolean verifySignOutButtonAvailable(){
        return signoutButton.isDisplayed();
    }

    public boolean searchProductAndVerify(String product){
        wait.until(ExpectedConditions.elementToBeClickable(searchBar)).click();
        searchBar.sendKeys(product);
        searchBar.sendKeys(Keys.ENTER);

        WebElement firstElement = products.get(0);
        wait.until(ExpectedConditions.visibilityOf(firstElement));
        String name = firstElement.getText();
        return name.equalsIgnoreCase(product);
    }


}

