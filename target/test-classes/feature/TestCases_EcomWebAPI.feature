Feature: Login with Credentialss
Scenario: Validate Login functionality with UserName and Password
Given LoginAPI Request payload
When user calls "LoginAPI" with the "POST" http method request 
Then Validate "message" should be "Login Successfully"
Scenario: Validate Create Product functionality for placing the Order
Given CreateProductAPI Request payload and AuthorizationToken
When user calls "CreateProductAPI" with the "POST" http method request 
Then Validate "message" should be "Product Added Successfully"
Scenario: Validate Create Order Functionality 
Given CreateOrderAPI Request payload and AuthorizationToken
When user calls "CreateOrderAPI" with the "POST" http method request 
Then Validate "message" should be "Order Placed Successfully"
Scenario: View the created Order
Given ViewOrderAPI Request payload and AuthorizationToken
When user calls "ViewOrderAPI" with the "GET" http method request 
Then Validate "message" should be "Orders fetched for customer Successfully"
Scenario: Delete createdOrder
Given DeleteProductAPI AuthorizationToken and ProductID
When user calls "DeleteProductAPI" with the "DELETE" http method request 
Then Validate "message" should be "Product Deleted Successfully"
Scenario: Delete Order
Given DeleteOrderAPI AuthorizationToken and OrderID
When user calls "DeleteOrderAPI" with the "DELETE" http method request 
Then Validate "message" should be "Orders Deleted Successfully"


