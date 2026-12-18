package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestDataUtil;

public class AuthApiTest {

    @BeforeClass
    public void setupApi() {
        RestAssured.baseURI = "https://automationexercise.com";
    }

    @Test(groups = {"api", "smoke"}, priority = 3)
    public void verifyLoginWithValidCredentialsApi() {
        String email = TestDataUtil.generateUniqueEmail();
        String password = "Password123";

        // yeni istifadeci createe edirik
        RestAssured
                .given()
                .formParam("name", "ApiUser")
                .formParam("email", email)
                .formParam("password", password)
                .formParam("title", "Mr")
                .formParam("birth_date", "17")
                .formParam("birth_month", "May")
                .formParam("birth_year", "2005")
                .formParam("firstname", "Api")
                .formParam("lastname", "User")
                .formParam("company", "TestCompany")
                .formParam("address1", "Nizami street 10")
                .formParam("address2", "")
                .formParam("country", "Canada")
                .formParam("zipcode", "M5H 2N2")
                .formParam("state", "Ontario")
                .formParam("city", "Toronto")
                .formParam("mobile_number", "+14165550199")
                .when()
                .post("/api/createAccount")
                .then()
                .statusCode(200);

        // duzgun email sifreni yoxlayiriq
        Response response = RestAssured
                .given()
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .post("/api/verifyLogin")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        String message = jsonPath.getString("message");

        Assert.assertEquals(responseCode, 200, "JSON responseCode 200 olmalıdır!");
        Assert.assertEquals(message, "User exists!", "Mesaj 'User exists!' olmalıdır!");
    }


    @Test(groups = {"api", "smoke"}, priority = 4)
    public void verifyCreateAccountApi() {
        String email = TestDataUtil.generateUniqueEmail();
        String password = "Password123";

        Response response = RestAssured
                .given()
                .formParam("name", "CreateApiUser")
                .formParam("email", email)
                .formParam("password", password)
                .formParam("title", "Mrs")
                .formParam("birth_date", "30")
                .formParam("birth_month", "June")
                .formParam("birth_year", "2005")
                .formParam("firstname", "Create")
                .formParam("lastname", "User")
                .formParam("company", "DemoCompany")
                .formParam("address1", "28 May street 15")
                .formParam("address2", "Apt 4")
                .formParam("country", "Canada")
                .formParam("zipcode", "M5V 2T6")
                .formParam("state", "Ontario")
                .formParam("city", "Toronto")
                .formParam("mobile_number", "+14165550144")
                .when()
                .post("/api/createAccount")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        String message = jsonPath.getString("message");

        Assert.assertEquals(responseCode, 201, "JSON responseCode 201 olmalıdır!");
        Assert.assertEquals(message, "User created!", "Mesaj 'User created!' olmalıdır!");
    }

    @Test(groups = {"api", "regression"}, priority = 5)
    public void verifyDeleteAccountApi() {
        String email = TestDataUtil.generateUniqueEmail();
        String password = "Password123";

        RestAssured
                .given()
                .formParam("name", "DeleteApiUser")
                .formParam("email", email)
                .formParam("password", password)
                .formParam("title", "Mr")
                .formParam("birth_date", "17")
                .formParam("birth_month", "May")
                .formParam("birth_year", "2005")
                .formParam("firstname", "Delete")
                .formParam("lastname", "User")
                .formParam("company", "TestCompany")
                .formParam("address1", "Nizami street 10")
                .formParam("address2", "")
                .formParam("country", "Canada")
                .formParam("zipcode", "M5H 2N2")
                .formParam("state", "Ontario")
                .formParam("city", "Toronto")
                .formParam("mobile_number", "+14165550199")
                .when()
                .post("/api/createAccount")
                .then()
                .statusCode(200);

        Response response = RestAssured
                .given()
                .formParam("email", email)
                .formParam("password", password)
                .when()
                .delete("/api/deleteAccount")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        String message = jsonPath.getString("message");

        Assert.assertEquals(responseCode, 200, "JSON responseCode 200 olmalıdır!");
        Assert.assertEquals(message, "Account deleted!", "Mesaj 'Account deleted!' olmalıdır!");
    }

    @Test(groups = {"api", "regression"}, priority = 9)
    public void verifyLoginWithInvalidCredentialsApi() {
        Response response = RestAssured
                .given()
                .formParam("email", "nonexistent_user_999@test.com")
                .formParam("password", "WrongPass999")
                .when()
                .post("/api/verifyLogin")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        String message = jsonPath.getString("message");

        Assert.assertEquals(responseCode, 404, "Mövcud olmayan istifadəçi üçün responseCode 404 olmalıdır!");
        Assert.assertTrue(
                message != null && message.toLowerCase().contains("not found"),
                "Xəta mesajı gözlənilən kimi deyil! Tapılan: " + message
        );
    }
}