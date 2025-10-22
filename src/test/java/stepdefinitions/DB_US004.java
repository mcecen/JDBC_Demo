package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import utilities.ReusableMethods;

import java.sql.ResultSet;
import java.sql.SQLException;


import static org.testng.AssertJUnit.assertNotNull;
import static org.testng.AssertJUnit.assertTrue;

public class DB_US004 {

    @Given("The database connection is established")
    public void the_database_connection_is_established() {
        ReusableMethods.createMyConnection();
    }

    @When("I execute the query to select a limited number of questions from the quizzes table")
    public void i_execute_the_query_to_select_a_limited_number_of_questions_from_the_quizzes_table() {
        String query = "SELECT id, display_limited_questions, display_number_of_questions " +
                "FROM quizzes WHERE display_limited_questions = 1";
        ReusableMethods.executeMyQuery(query);
    }

    @Then("I should see the questions with their corresponding ids")
    public void i_should_see_the_questions_with_their_corresponding_ids() {
        boolean condition = false;
        try {
            ResultSet rs = ReusableMethods.resultSet;
            rs.beforeFirst(); // reset cursor
            boolean found = false;
            while (rs.next()) {
                found = true;
                int id = rs.getInt("id");
                int limited = rs.getInt("display_limited_questions");
                Integer numberOfQuestions = rs.getObject("display_number_of_questions", Integer.class);

                System.out.println("Quiz ID: " + id +
                        " | Limited: " + limited +
                        " | Question Count: " + numberOfQuestions);
            }
            if (!found) {
                System.out.println("Sınırlı sayıda soru içeren quiz bulunamadı. Test PASS");
                condition = true;
                assertTrue(condition);

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
        if (condition == false) {
            ReusableMethods.closeMyConnection();
            Assert.fail("Sınırlı sayıda soru içeren quiz bulundu. Test FAIL");
        }
    }

    @Then("I should verify that the ids are correct for the limited questions displayed")
    public void i_should_verify_that_the_ids_are_correct_for_the_limited_questions_displayed() {
        try {
            ResultSet rs = ReusableMethods.resultSet;
            rs.beforeFirst(); // reset cursor
            while (rs.next()) {
                int id = rs.getInt("id");
                Integer numberOfQuestions = rs.getObject("display_number_of_questions", Integer.class);

                assertNotNull("Quiz ID " + id + " has NULL question count", numberOfQuestions);
                assertTrue("Quiz ID " + id + " has invalid question count: " + numberOfQuestions,
                        numberOfQuestions > 0);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ReusableMethods.closeMyConnection();
        }
    }
}