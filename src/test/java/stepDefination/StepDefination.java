package stepDefination;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import payload.RequestPayload;
import resources.APIResource;
import resources.Utility;

public class StepDefination extends RequestPayload {
	public RequestSpecification req;
	public Response res;
	public static String Token;
	public static String UserID;
	public static String productId;
	public static String orderID;

	@Given("LoginAPI Request payload")
	public void login_api_request_payload() throws IOException {

		req = given().spec(Utility.getRequestSpecification("JsonType", "")).body(RequestPayload.LoginAPIPayload());
	}

	@When("user calls {string} with the {string} http method request")
	public void user_calls_with_the_http_method_request(String stringAPIName, String APIMethod) {

		APIResource apiResource = APIResource.valueOf(stringAPIName);
		if (APIMethod.equalsIgnoreCase("POST"))
			res = req.when().post(apiResource.getResource());
		else if (APIMethod.equalsIgnoreCase("GET"))
			res = req.when().get(apiResource.getResource());
		else if (APIMethod.equalsIgnoreCase("DELETE"))
			res = req.when().delete(apiResource.getResource());
	}

	@Then("Validate {string} should be {string}")
	public void validate_should_be(String Key, String value) {
		assertEquals(Utility.getJsonPathData(res, Key), value);

		if (Utility.getJsonPathData(res, "token") != null) {
			Token = Utility.getJsonPathData(res, "token");
			UserID = Utility.getJsonPathData(res, "userId");
		}

		if (Utility.getJsonPathData(res, "productId") != null) {
			productId = Utility.getJsonPathData(res, "productId");
		}
		String order = Utility.getJsonPathData(res, "orders[0]");
		if (order != null && !order.isEmpty()) {
		    orderID = order;
		}
		
	}

	@Given("CreateProductAPI Request payload and AuthorizationToken")
	public void create_product_api_request_payload() throws IOException {
		req = given().spec(Utility.getRequestSpecification("FormType", Token))
				.formParam("productName", Utility.getGlobalData("productName")).formParam("productAddedBy", UserID)
				.formParam("productCategory", Utility.getGlobalData("productCategory"))
				.formParam("productSubCategory", Utility.getGlobalData("productSubCategory"))
				.formParam("productPrice", Utility.getGlobalData("productPrice"))
				.formParam("productDescription", Utility.getGlobalData("productDescription"))
				.formParam("productFor", Utility.getGlobalData("productFor"))
				.multiPart("productImage", new File(".\\Laptop.png"));

	}

	@Given("CreateOrderAPI Request payload and AuthorizationToken")
	public void create_order_api_request_payload_and_authorization_token() throws IOException {

		req = given().spec(Utility.getRequestSpecification("JSONType", "").headers("Authorization", Token)
				.body(RequestPayload.CreateOrderAPIPayload(productId)));
	}

	@Given("ViewOrderAPI Request payload and AuthorizationToken")
	public void view_order_api_request_payload_and_authorization_token() throws IOException {
		req = given().spec(Utility.getRequestSpecification("JSONType", "")).headers("Authorization", Token)
				.queryParam("id", orderID);
	}

	@Given("DeleteProductAPI AuthorizationToken and ProductID")
	public void delete_order_api_authorization_token_and_order_id() throws IOException {
		req = given().spec(Utility.getRequestSpecification("JSONType", "")).headers("Authorization", Token)
				.pathParam("productId", productId);

	}

	@Given("DeleteOrderAPI AuthorizationToken and OrderID")
	public void delete_product_api_authorization_token_and_order_id() throws IOException {
		req = given().spec(Utility.getRequestSpecification("JSONType", "")).headers("Authorization", Token)
				.pathParam("orderID", orderID);
	}

}
