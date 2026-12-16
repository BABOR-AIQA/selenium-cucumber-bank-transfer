package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.TransferPage;

public class TransferSteps {

    private TransferPage transferPage = new TransferPage();

    private double initialSavingsBalance;
    private double updatedSavingsBalance;

    @Given("the user is on the transfer funds page")
    public void userIsOnTransferFundsPage() {
        transferPage.navigateToTransferPage();
        initialSavingsBalance = transferPage.getAccountBalance("Savings");
    }

    @When("they execute a transfer of {string} from {string} to {string}")
    public void executeTransfer(String amount, String fromAccount, String toAccount) {
        transferPage.transferFunds(amount, fromAccount, toAccount);
    }

    @Then("the {string} account balance should increase by {string}")
    public void verifyBalanceIncrease(String account, String amount) {
        updatedSavingsBalance = transferPage.getAccountBalance(account);

        double expectedBalance =
                initialSavingsBalance + Double.parseDouble(amount);

        Assert.assertEquals(expectedBalance, updatedSavingsBalance, 0.01);
    }
}
