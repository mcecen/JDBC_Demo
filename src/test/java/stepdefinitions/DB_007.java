package stepdefinitions;

import io.cucumber.java.en.*;
import utilities.ReusableMethods;
import java.sql.*;
import static org.testng.AssertJUnit.assertEquals;


public class DB_007 {

    private int webinarId;

    @Given("I connect to the MySQL database")
    public void connect_to_mysql_database() {
        ReusableMethods.createMyConnection();
    }

    @When("I query the webinars table for start_date {long}")
    public void query_webinars_table(long startDate) throws SQLException {
        Connection conn = ReusableMethods.getMyConnection();

        // start_date INT veya DATETIME olabilir, her iki olasılığı da kapsayalım
        String query = "SELECT id FROM webinars WHERE start_date = ? OR start_date = FROM_UNIXTIME(?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setLong(1, startDate);
        ps.setLong(2, startDate);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            webinarId = rs.getInt("id");
        } else {
            throw new AssertionError("No webinar found for start_date: " + startDate);
        }

        rs.close();
        ps.close();
    }

    @Then("The webinar ID should be {int}")
    public void verify_webinar_id(int expectedId) {
        assertEquals("Webinar ID does not match!", expectedId, webinarId);
        ReusableMethods.closeMyConnection();
    }
}

