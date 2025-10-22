package stepdefinitions;

import io.cucumber.java.en.*;
import utilities.ReusableMethods;
import java.sql.*;
import static org.testng.AssertJUnit.assertTrue;

public class DB_008 {

    @Given("US8 I connect to the database")
    public void us8_i_connect_to_the_database() {
        ReusableMethods.createMyConnection();
        System.out.println("Database connection established successfully.");
    }

    @When("US8 I query users with both financial and installment approval")
    public void us8_i_query_users_with_both_financial_and_installment_approval() throws SQLException {
        String query = "SELECT * FROM users WHERE financial_approval = 1 AND installment_approval = 1;";
        ReusableMethods.resultSet = ReusableMethods.executeMyQuery(query);
        System.out.println("Query executed successfully.");
    }

    @Then("US8 I should get at least one approved user")
    public void us8_i_should_get_at_least_one_approved_user() throws SQLException {
        boolean hasData = ReusableMethods.resultSet.next();
        assertTrue("No approved users found!", hasData);
        System.out.println("Verified: There is at least one user with both approvals.");
        ReusableMethods.closeMyConnection();
    }
}
