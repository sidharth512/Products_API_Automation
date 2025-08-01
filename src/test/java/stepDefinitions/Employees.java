package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;

import static org.testng.Assert.assertEquals;

public class Employees {
    public int StatusCode;
    public RequestSpecification httpRequest;
    public static Response response;
    public int ResponseCode;
    public ResponseBody body;
    public JSONObject requestParams;

    @Given("Enter the url of Products api")
    public void EnterTheURI() {
        RestAssured.baseURI = "https://fakestoreapi.com";
    }

    @When("Enter the end path pram for the Products")
    public void GetEmployees() {
        httpRequest = RestAssured.given();
        response = httpRequest.get("/products");
    }
    @When("Enter the end path pram for get the product data")
    public void GetEmployee() {
        httpRequest = RestAssured.given();
        response = httpRequest.get("/products/1");
    }

    @Then("validate the response code as {int}")
    public void ValidateResponse(Integer int1) {
        ResponseCode = response.getStatusCode();
        assertEquals(ResponseCode, 200);
    }

    @Then("Validate the Name of first product {}")
    public void ValidateEmpName(String rate) {
       ResponseBody msg= response.getBody();
       String res=msg.asPrettyString();
       System.out.println(res);
        JsonPath jsnpath = response.jsonPath();
        String s = jsnpath.getJsonObject("title").toString();
        assertEquals(rate, s);
    }

    //POST Method



    @And("Enter the request body of product {} {} {} {}")
    public void CreateProdct(String ProductTitle,String ProductPrice, String description, String category) {
        requestParams = new JSONObject();
        requestParams.put("title", ProductTitle);
        requestParams.put("price", ProductPrice);
        requestParams.put("description", description);
        requestParams.put("category", category);
        httpRequest.body(requestParams.toJSONString());
        response = httpRequest.post("products");
    }
    @Then("validate the response code For the post product api {int}")
    public void ValidateStatusCodePost(Integer int1) {
        ResponseCode = response.getStatusCode();
        assertEquals(ResponseCode, int1);
    }
    @Then("validate the product id")
    public void ValidateTheID() {
        ResponseBody body = response.getBody();
        JsonPath jsnpath = response.jsonPath();
        String s = jsnpath.getString("id").toString();
        assertEquals("21", s);
        System.out.println(body.asPrettyString());
    }

}

