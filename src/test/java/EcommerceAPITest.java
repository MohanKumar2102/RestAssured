import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.LoginRequests;
import pojo.LoginResponse;
import pojo.OrderDetail;
import pojo.Orders;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class EcommerceAPITest {
    public static void main(String []args){
        RequestSpecification req =  new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON).build();

        LoginRequests lr = new LoginRequests();
        lr.setUserEmail("example@example21.com");
        lr.setUserPassword("Mohan@2102");
        RequestSpecification reqSpec = given().spec(req).body(lr);
        LoginResponse loginResponse = reqSpec.when().post("/api/ecom/auth/login").then().log().all().extract().response().as(LoginResponse.class);
        String token = loginResponse.getToken();
        String userId = loginResponse.getUserId();
        System.out.println(loginResponse.getMessage());

        //Add Product
        RequestSpecification addProductBaseReq =  new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization",token).build();
        RequestSpecification addProduct = given().log().all().spec(addProductBaseReq).param("productName","Laptop")
                .param("productAddedBy",userId).param("productCategory","fashion").param("productSubCategory","shirts")
                .param("productPrice","11500").param("productDescription","Lenova").param("productFor","men")
                .multiPart("productImage",new File("C://Users//jchem//OneDrive//Pictures//Screenshots//Screenshot 2024-11-26 190314.png"));

        String addProductResponse = addProduct.when().post("/api/ecom/product/add-product").then().log().all().extract().response().asString();
        JsonPath js = new JsonPath(addProductResponse);
        String productId = js.get("productId");


        //Create Order
        RequestSpecification createProductBaseReq =  new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization",token).setContentType(ContentType.JSON).build();
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setProductOrderedId(productId);
        orderDetail.setCountry("India");
        List<OrderDetail> orderDetailList = new ArrayList<>();
        orderDetailList.add(orderDetail);
        Orders orders = new Orders();
        orders.setOrders(orderDetailList);

        RequestSpecification createOrderReq = given().log().all().spec(createProductBaseReq).body(orders);
        String response = createOrderReq.when().post("/api/ecom/order/create-order").then().log().all().extract().response().asString();
        System.out.println(response);

        //Delete
        RequestSpecification deleteProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization",token).setContentType(ContentType.JSON).build();
        RequestSpecification deleteProductReq = given().log().all().spec(deleteProductBaseReq).pathParam("productId",productId);
        String deleteRes = deleteProductReq.when().delete("/api/ecom/product/delete-product/{productId}").then().log().all().extract().response().asString();
        JsonPath jsonPath = new JsonPath(deleteRes);
        System.out.println(jsonPath);
    }
}
