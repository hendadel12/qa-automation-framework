package com.lab.swag.api;




import com.lab.swag.objects.User;
import static com.lab.swag.utils.UserUtils.generateRandomUser;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.response.Response;




import java.util.List;




import static io.restassured.RestAssured.given;




public class RegisterApi {

    private static List<Cookie> restAssuredCookies;
    private static String nopCustomer;
    private static String aRRAffinity;
    private static String aRRAffinitySameSite;

    public String getNop() {
        return nopCustomer;
    }

    public String getaRRAffinity() {
        return aRRAffinity;
    }

    public String getaRRAffinitySameSite() {
        return aRRAffinitySameSite;
    }

    public List<Cookie> getCookies() {
        return restAssuredCookies;
    }

    public void register() {
        User user = generateRandomUser();

        Response response =
                given()
                        .baseUri("https://demowebshop.tricentis.com")
                        .header("Content-Type", "application/x-www-form-urlencoded")
                        .formParam("Gender", "M")
                        .formParam("FirstName", user.getFirstName())
                        .formParam("LastName", user.getLastName())
                        .formParam("Email", user.getEmail())
                        .formParam("Password", user.getPassword())
                        .formParam("ConfirmPassword", user.getConfirmPassword())
                        .when()
                        .post("/register")
                        .then()
                        .extract()
                        .response();

        if (response.statusCode() != 302 && response.statusCode() != 200) {
            throw new RuntimeException("Something went wrong with the request. Status code: " + response.statusCode());
        }

        // خزن الكوكيز كـ List<Cookie>
        Cookies cookies = response.detailedCookies();
        restAssuredCookies = cookies.asList();

        nopCustomer = response.getCookie("Nop.customer");
        aRRAffinity = response.getCookie("ARRAffinity");
        aRRAffinitySameSite = response.getCookie("ARRAffinitySameSite");
    }}