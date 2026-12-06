import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RestApiTest {

    @Test
    @DisplayName("user management -> no users")
    public void userManagementNoUsers() {
        String expected = new JSONObject()
                        .put("users", new JSONArray())
                .toString();
        String url = "/users";

        assertThat(new RestApi().get(url)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user management -> add user")
    public void userManagementAddUser() {
        String expected = new JSONObject()
                        .put("name", "Adam")
                        .put("owes", new JSONObject())
                        .put("owedBy", new JSONObject())
                        .put("balance", 0.0)
                .toString();
        String url = "/add";
        JSONObject payload = new JSONObject()
                        .put("user", "Adam");

        assertThat(new RestApi().post(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user management -> get single user")
    public void userManagementGetSingleUser() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject())
                                        .put("balance", 0.0)))
                .toString();
        String url = "/users";
        JSONObject payload = new JSONObject()
                        .put("users", new JSONArray()
                                .put("Bob"));
        User adam = User.builder().setName("Adam").build();
        User bob = User.builder().setName("Bob").build();

        assertThat(new RestApi(adam, bob).get(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("iou -> both users have 0 balance")
    public void iouBothUsersHave0Balance() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Adam")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject()
                                                .put("Bob", 3.0))
                                        .put("balance", 3.0))
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject()
                                                .put("Adam", 3.0))
                                        .put("owedBy", new JSONObject())
                                        .put("balance", -3.0)))
                .toString();
        String url = "/iou";
        JSONObject payload = new JSONObject()
                        .put("lender", "Adam")
                        .put("borrower", "Bob")
                        .put("amount", 3.0);
        User adam = User.builder().setName("Adam").build();
        User bob = User.builder().setName("Bob").build();

        assertThat(new RestApi(adam, bob).post(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("iou -> borrower has negative balance")
    public void iouBorrowerHasNegativeBalance() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Adam")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject()
                                                .put("Bob", 3.0))
                                        .put("balance", 3.0))
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject()
                                                .put("Adam", 3.0)
                                                .put("Chuck", 3.0))
                                        .put("owedBy", new JSONObject())
                                        .put("balance", -6.0)))
                .toString();
        String url = "/iou";
        JSONObject payload = new JSONObject()
                        .put("lender", "Adam")
                        .put("borrower", "Bob")
                        .put("amount", 3.0);
        User adam = User.builder().setName("Adam").build();
        User bob = User.builder().setName("Bob").owes("Chuck", 3.0).build();
        User chuck = User.builder().setName("Chuck").owedBy("Bob", 3.0).build();

        assertThat(new RestApi(adam, bob, chuck).post(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("iou -> lender has negative balance")
    public void iouLenderHasNegativeBalance() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Adam")
                                        .put("owes", new JSONObject()
                                                .put("Bob", 3.0))
                                        .put("owedBy", new JSONObject())
                                        .put("balance", -3.0))
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject()
                                                .put("Chuck", 3.0))
                                        .put("owedBy", new JSONObject()
                                                .put("Adam", 3.0))
                                        .put("balance", 0.0)))
                .toString();
        String url = "/iou";
        JSONObject payload = new JSONObject()
                        .put("lender", "Bob")
                        .put("borrower", "Adam")
                        .put("amount", 3.0);
        User adam = User.builder().setName("Adam").build();
        User bob = User.builder().setName("Bob").owes("Chuck", 3.0).build();
        User chuck = User.builder().setName("Chuck").owedBy("Bob", 3.0).build();

        assertThat(new RestApi(adam, bob, chuck).post(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("iou -> lender owes borrower")
    public void iouLenderOwesBorrower() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Adam")
                                        .put("owes", new JSONObject()
                                                .put("Bob", 1.0))
                                        .put("owedBy", new JSONObject())
                                        .put("balance", -1.0))
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject()
                                                .put("Adam", 1.0))
                                        .put("balance", 1.0)))
                .toString();
        String url = "/iou";
        JSONObject payload = new JSONObject()
                        .put("lender", "Adam")
                        .put("borrower", "Bob")
                        .put("amount", 2.0);
        User adam = User.builder().setName("Adam").owes("Bob", 3.0).build();
        User bob = User.builder().setName("Bob").owedBy("Adam", 3.0).build();

        assertThat(new RestApi(adam, bob).post(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("iou -> lender owes borrower less than new loan")
    public void iouLenderOwesBorrowerLessThanNewLoan() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Adam")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject()
                                                .put("Bob", 1.0))
                                        .put("balance", 1.0))
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject()
                                                .put("Adam", 1.0))
                                        .put("owedBy", new JSONObject())
                                        .put("balance", -1.0)))
                .toString();
        String url = "/iou";
        JSONObject payload = new JSONObject()
                        .put("lender", "Adam")
                        .put("borrower", "Bob")
                        .put("amount", 4.0);
        User adam = User.builder().setName("Adam").owes("Bob", 3.0).build();
        User bob = User.builder().setName("Bob").owedBy("Adam", 3.0).build();

        assertThat(new RestApi(adam, bob).post(url, payload)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("iou -> lender owes borrower same as new loan")
    public void iouLenderOwesBorrowerSameAsNewLoan() {
        String expected = new JSONObject()
                        .put("users", new JSONArray()
                                .put(new JSONObject()
                                        .put("name", "Adam")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject())
                                        .put("balance", 0.0))
                                .put(new JSONObject()
                                        .put("name", "Bob")
                                        .put("owes", new JSONObject())
                                        .put("owedBy", new JSONObject())
                                        .put("balance", 0.0)))
                .toString();
        String url = "/iou";
        JSONObject payload = new JSONObject()
                        .put("lender", "Adam")
                        .put("borrower", "Bob")
                        .put("amount", 3.0);
        User adam = User.builder().setName("Adam").owes("Bob", 3.0).build();
        User bob = User.builder().setName("Bob").owedBy("Adam", 3.0).build();

        assertThat(new RestApi(adam, bob).post(url, payload)).isEqualTo(expected);
    }

}
