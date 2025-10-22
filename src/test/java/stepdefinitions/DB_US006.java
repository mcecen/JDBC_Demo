package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ReusableMethods;

import java.sql.ResultSet;
import java.sql.SQLException;

import static org.testng.AssertJUnit.assertEquals;


public class DB_US006 {

    @When("I insert two support records with valid user, webinar, and department IDs")
    public void i_insert_two_support_records_with_valid_user_webinar_and_department_ids() {
        String insertQuery = "INSERT INTO supports (user_id, webinar_id, department_id, title, created_at, updated_at) " +
                "VALUES " +
                "(1798, 3136, 12, 'Support entry for Atilla 3', UNIX_TIMESTAMP(NOW()), UNIX_TIMESTAMP(NOW())), " +
                "(1781, 3137, 14, 'Support entry for Atilla 4', UNIX_TIMESTAMP(NOW()), UNIX_TIMESTAMP(NOW()));";
        ReusableMethods.executeInsertQuery(insertQuery);
    }

    @Then("I should verify that both support records were inserted successfully")
    public void i_should_verify_that_both_support_records_were_inserted_successfully() {
        String selectQuery = "SELECT * FROM supports WHERE user_id IN (1798, 1781) " +
                "AND webinar_id IN (3136, 3137) " +
                "AND department_id IN (12, 14);";
        ReusableMethods.executeMyQuery(selectQuery);

        int rowCount = 0;
        try {
            ResultSet rs = ReusableMethods.resultSet;
            rs.beforeFirst();
            while (rs.next()) {
                rowCount++;
                System.out.println("Support record → ID: " + rs.getInt("id") +
                        ", User ID: " + rs.getInt("user_id") +
                        ", Webinar ID: " + rs.getInt("webinar_id") +
                        ", Department ID: " + rs.getInt("department_id") +
                        ", Title: " + rs.getString("title"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        assertEquals("Exactly 2 support records should be inserted", 2, rowCount);
        ReusableMethods.closeMyConnection();
    }

}
