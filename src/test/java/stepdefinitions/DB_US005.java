package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.ReusableMethods;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

import static org.testng.AssertJUnit.assertFalse;
import static org.testng.AssertJUnit.assertNotNull;

public class DB_US005 {

    Set<Integer> quizIdsWithQuestions = new HashSet<>();

    @When("I execute the query to join quizzes and quizzes_questions tables")
    public void i_execute_the_query_to_join_quizzes_and_quizzes_questions_tables() {
        System.out.println("Preparing to join quizzes and quizzes_questions tables...");
        // Bu adım sadece bilgilendirme amaçlı, sorgu bir sonraki adımda çalıştırılıyor
    }

    @When("I filter quizzes where pass_mark equals {int}")
    public void i_filter_quizzes_where_pass_mark_equals(Integer passMark) {
        String query = "SELECT q.id AS quiz_id, qq.id AS question_row_id " +
                "FROM quizzes q " +
                "JOIN quizzes_questions qq ON q.id = qq.quiz_id " +
                "WHERE q.pass_mark = " + passMark;
        ReusableMethods.executeMyQuery(query);
    }

    @Then("I should see the list of quiz IDs with pass_mark {int}")
    public void i_should_see_the_list_of_quiz_ı_ds_with_pass_mark(Integer passMark) {
        try {
            ResultSet rs = ReusableMethods.resultSet;
            rs.beforeFirst();
            boolean found = false;
            while (rs.next()) {
                found = true;
                int quizId = rs.getInt("quiz_id");
                int questionRowId = rs.getInt("question_row_id");
                quizIdsWithQuestions.add(quizId);
                System.out.println("Quiz ID: " + quizId + " → Question Row ID: " + questionRowId);
            }
            if (!found) {
                System.out.println("No quizzes found with pass_mark = " + passMark);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Then("I should verify that each quiz ID has associated questions")
    public void i_should_verify_that_each_quiz_ıd_has_associated_questions() {
        assertFalse("No quizzes with pass_mark = 100 have associated questions", quizIdsWithQuestions.isEmpty());
        for (Integer quizId : quizIdsWithQuestions) {
            assertNotNull("Quiz ID " + quizId + " should have questions", quizId);
        }
        ReusableMethods.closeMyConnection();
    }
}