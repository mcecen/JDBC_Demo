package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.*;
import java.sql.*;

import static org.testng.AssertJUnit.assertEquals;


public class DB_009 {

    private Connection connection;
    private ResultSet resultSet;
    private int meetingCount;

    @Given("US9 the reserve_meetings table is available")
    public void us9_the_reserve_meetings_table_is_available() throws SQLException {
        String url = "jdbc:mysql://195.35.59.18/u201212290_qainstulearn";
        String user = "u201212290_qainstuser";
        String password = "A/s&Yh[qU0";

        connection = DriverManager.getConnection(url, user, password);

    }

    @When("US9 I query for meetings with total paid amount greater than {int}")
    public void us9_ı_query_for_meetings_with_total_paid_amount_greater_than(Integer int1) throws SQLException {
        String query = "SELECT meeting_id FROM reserve_meetings " +
                "GROUP BY meeting_id " +
                "HAVING SUM(paid_amount) > 100";

        Statement statement = connection.createStatement();
        resultSet = statement.executeQuery(query);

        meetingCount = 0;
        while (resultSet.next()) {
            meetingCount++;

        }
    }

    @Then("US9 I should get {int} meetings")
    public void us9_i_should_get_meetings(int expectedCount) {
        assertEquals(expectedCount, meetingCount); // meetingCount DB sorgusundan gelen toplam meeting sayısı
    }
}







