package StepDefinitions;

import common.APIResources;
import common.TestBuildData;
import common.util;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseLogSpecification;
import org.junit.Assert;

import java.io.IOException;

import static io.restassured.RestAssured.given;

public class stepDefinition extends util {
    RequestSpecification reqs;
    RequestSpecification reqs1;
    ResponseLogSpecification res;
    Response resp;
    TestBuildData data = new TestBuildData();
    APIResources src;
    static String bookId;

    @Given("I want to build the request")
    public void iWantToBuildTheRequest() throws IOException {
//        reqs = getUrl().body(data.addBook());

    }

    @Given("I want to build the request with {string} {string}")
    public void iWantToBuildTheRequestWith(String arg0, String arg1) throws IOException {
        reqs = getUrl().body(data.addBook(arg0, arg1));

    }

    @When("user calls {string} with {string}")
    public void userCallsWith(String arg0, String arg1) {
        APIResources src = APIResources.valueOf(arg0);
        String path = src.getResources();
        switch (arg1) {
            case "POST" -> resp = reqs.when().post(path);
            case "GET" -> resp = reqs.when().get(path);
            case "DELETE" -> resp = reqs.when().delete(path);
        }

    }

    @Then("the API call success with status code is {int}")
    public void the_api_call_success_with_status_code_is(Integer int1) {
        Assert.assertEquals(200, resp.statusCode());
    }

    @Then("the {string}  in response body is {string}")
    public void the_in_response_body_is(String string, String string2) {
        Assert.assertEquals(string2, getJsonPath(resp, string));
    }


    @And("Verify Book Name created {string} matches using {string}")
    public void verifyBookNameCreatedMatchesUsing(String arg0, String arg1) throws IOException {
        bookId = getJsonPath(resp, "ID");
        System.out.println(bookId);
        reqs = getUrl().queryParam("ID", bookId);
        userCallsWith(arg1, "GET");
        String actualResp = getJsonPath(resp, "[0].book_name");
        System.out.println(actualResp + "Nerfed");
        Assert.assertEquals(arg0, actualResp);

    }

    @Given("I want to Build Request with Delete Payload")
    public void iWantToBuildRequestWithDeletePayload() throws IOException {
        reqs = getUrl().body("{\n" + "    \"ID\": \""+bookId+"\"\n" + "}");
    }
}
