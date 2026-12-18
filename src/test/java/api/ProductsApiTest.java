package api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

public class ProductsApiTest {

    @BeforeClass
    public void setupApi() {
        RestAssured.baseURI = "https://automationexercise.com";
    }

    @Test(groups = {"api", "smoke"}, priority = 1)
    public void verifyGetAllProductsList() {
        Response response = RestAssured
                .given()
                .when()
                .get("/api/productsList")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        List<?> products = jsonPath.getList("products");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(response.getStatusCode(), 200, "HTTP status kodu 200 olmalıdır!");
        softAssert.assertEquals(jsonPath.getInt("responseCode"), 200, "JSON responseCode 200 olmalıdır!");
        softAssert.assertNotNull(products, "'products' siyahısı null olmamalıdır!");
        if (products != null) {
            softAssert.assertFalse(products.isEmpty(), "Məhsullar siyahısı boş olmamalıdır!");
        }
        softAssert.assertAll();
    }

    @Test(groups = {"api", "regression"}, priority = 2)
    public void verifyPostToProductsListNotSupported() {
        Response response = RestAssured
                .given()
                .when()
                .post("/api/productsList")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        String message = jsonPath.getString("message");

        Assert.assertEquals(responseCode, 405, "Dəstəklənməyən POST sorğusu üçün responseCode 405 olmalıdır!");
        Assert.assertTrue(
                message != null && message.toLowerCase().contains("not supported"),
                "Xəta mesajı gözlənilən kimi deyil! Tapılan: " + message
        );
    }

    @Test(groups = {"api", "regression"}, priority = 6)
    public void verifySearchProductApi() {
        Response response = RestAssured
                .given()
                .formParam("search_product", "top")
                .when()
                .post("/api/searchProduct")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        Assert.assertEquals(responseCode, 200, "JSON responseCode 200 olmalıdır!");

        List<?> searchedProducts = jsonPath.getList("products");
        Assert.assertNotNull(searchedProducts, "'products' siyahısı null olmamalıdır!");
        Assert.assertFalse(searchedProducts.isEmpty(), "'top' axtarışı üzrə məhsul siyahısı boş olmamalıdır!");
    }

    @Test(groups = {"api", "regression"}, priority = 7)
    public void verifyGetAllBrandsList() {
        Response response = RestAssured
                .given()
                .when()
                .get("/api/brandsList")
                .then()
                .extract()
                .response();

        Assert.assertEquals(response.getStatusCode(), 200, "HTTP status kodu 200 olmalıdır!");

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        Assert.assertEquals(responseCode, 200, "JSON responseCode 200 olmalıdır!");

        List<?> brands = jsonPath.getList("brands");
        Assert.assertNotNull(brands, "'brands' siyahısı null olmamalıdır!");
        Assert.assertFalse(brands.isEmpty(), "Brendlər siyahısı boş olmamalıdır!");
    }

    @Test(groups = {"api", "regression"}, priority = 8)
    public void verifySearchProductWithoutParameter() {
        Response response = RestAssured
                .given()
                .when()
                .post("/api/searchProduct")
                .then()
                .extract()
                .response();

        JsonPath jsonPath = response.jsonPath();
        int responseCode = jsonPath.getInt("responseCode");
        String message = jsonPath.getString("message");

        Assert.assertEquals(responseCode, 400, "Parametrsiz axtarış üçün responseCode 400 olmalıdır!");
        Assert.assertTrue(
                message != null && message.toLowerCase().contains("missing"),
                "Xəta mesajı gözlənilən kimi deyil! Tapılan: " + message
        );
    }
}