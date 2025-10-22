package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.mertcanDB_Utilities;


import java.util.List;
import java.util.Map;
public class mertcanDB_StepDef {

    private String email;
    private int totalMinutes;
    private Map<String, Integer> statusCounts;
    private int totalMeetings;
    private List<Map<String, Object>> orderGifts;

    @Given("Kullanıcının email'i {string}")
    public void kullanicinin_email_i(String email) {
        this.email = email;
    }

    @When("Kullanıcının toplantı süreleri toplanır")
    public void kullanicinin_toplanti_sureleri_toplanir() {
        String query = "SELECT SUM(TIMESTAMPDIFF(MINUTE, start_at, end_at)) AS toplam_dakika " +
                "FROM reserve_meetings r " +
                "JOIN users u ON r.user_id = u.id " +
                "WHERE u.email = '" + email + "'";

        totalMinutes = mertcanDB_Utilities.getIntValue(query, "toplam_dakika");
    }

    @Then("Toplam toplantı süresi dakika cinsinden ekranda gösterilir")
    public void toplam_toplanti_suresi_dakika_cinsinden_ekranda_gosterilir() {
        System.out.println(email + " kullanıcısının toplam toplantı süresi: " + totalMinutes + " dakika");
    }

    @When("Toplantı durum özetleri hesaplanır")
    public void toplantı_durum_ozetleri_hesaplanır() {
        // Sorgu: status bazlı toplantı sayıları
        String query = "SELECT status, COUNT(*) AS count " +
                "FROM reserve_meetings " +
                "GROUP BY status";

        statusCounts = mertcanDB_Utilities.getStatusCounts(query);
        totalMeetings = statusCounts.values().stream().mapToInt(Integer::intValue).sum();
    }

    @Then("Toplam sayılar ve oranlar ekranda gösterilir")
    public void toplam_sayılar_ve_oranlar_ekranda_gösterilir() {
        System.out.println("Toplam Toplantı Sayısı: " + totalMeetings);
        for (String status : statusCounts.keySet()) {
            int count = statusCounts.get(status);
            double ratio = ((double) count / totalMeetings) * 100;
            System.out.printf("%s: %d toplantı (%.2f%%)%n", status, count, ratio);
        }
    }

    @When("Siparişlere ait hediye bilgileri çekilir")
    public void siparişlere_ait_hediye_bilgileri_çekilir() {
        String query = "SELECT " +
                "po.id AS order_id, " +
                "po.product_id, " +
                "po.buyer_id, " +
                "po.quantity, " +
                "po.status AS order_status, " +
                "g.id AS gift_id, " +
                "g.name AS gift_name, " +
                "g.status AS gift_status, " +
                "g.email AS gift_email " +
                "FROM product_orders po " +
                "LEFT JOIN gifts g ON po.gift_id = g.id";

        orderGifts = mertcanDB_Utilities.getQueryResults(query);
    }

    @Then("Sipariş ve hediye bilgileri ekranda gösterilir")
    public void sipariş_ve_hediye_bilgileri_ekranda_gösterilir() {
        for (Map<String, Object> row : orderGifts) {
            System.out.println("Order ID: " + row.get("order_id") +
                    ", Product ID: " + row.get("product_id") +
                    ", Buyer ID: " + row.get("buyer_id") +
                    ", Quantity: " + row.get("quantity") +
                    ", Order Status: " + row.get("order_status") +
                    ", Gift ID: " + row.get("gift_id") +
                    ", Gift Name: " + row.get("gift_name") +
                    ", Gift Status: " + row.get("gift_status") +
                    ", Gift Email: " + row.get("gift_email"));
        }

    }
}