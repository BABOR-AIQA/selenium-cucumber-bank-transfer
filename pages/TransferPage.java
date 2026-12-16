package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import utils.DriverFactory;

public class TransferPage {

    private WebDriver driver;

    public TransferPage() {
        this.driver = DriverFactory.getDriver();
    }

    private By amountField = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccount");
    private By toAccountDropdown = By.id("toAccount");
    private By transferButton = By.id("transferBtn");
    private By savingsBalance = By.id("savingsBalance");

    public void navigateToTransferPage() {
        driver.get("https://yourbankapp.com/transfer");
    }

    public void transferFunds(String amount, String fromAccount, String toAccount) {
        driver.findElement(amountField).sendKeys(amount);

        Select from = new Select(driver.findElement(fromAccountDropdown));
        from.selectByVisibleText(fromAccount);

        Select to = new Select(driver.findElement(toAccountDropdown));
        to.selectByVisibleText(toAccount);

        driver.findElement(transferButton).click();
    }

    public double getAccountBalance(String account) {
        if (account.equalsIgnoreCase("Savings")) {
            String balanceText = driver.findElement(savingsBalance)
                    .getText()
                    .replace("$", "")
                    .replace(",", "");
            return Double.parseDouble(balanceText);
        }
        throw new RuntimeException("Account not found: " + account);
    }
}
