
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.sql.Timestamp, java.text.SimpleDateFormat" %>

<%
String cp = request.getContextPath();

Integer orderId = (Integer) request.getAttribute("orderId");
Timestamp orderDate = (Timestamp) request.getAttribute("orderDate");

String date = orderDate == null ? "" :
    new SimpleDateFormat("dd MMM yyyy, hh:mm a").format(orderDate);

String status = (String) request.getAttribute("orderStatus");
String payment = (String) request.getAttribute("paymentMethod");
String paymentStatus = (String) request.getAttribute("paymentStatus");
String address = (String) request.getAttribute("deliveryAddress");

String customerName = (String) request.getAttribute("customerName");
String customerEmail = (String) request.getAttribute("customerEmail");

java.math.BigDecimal total =
    (java.math.BigDecimal) request.getAttribute("totalAmount");

Double subtotal = (Double) request.getAttribute("itemSubtotal");
Double delivery = (Double) request.getAttribute("deliveryCharges");
Integer quantity = (Integer) request.getAttribute("totalQuantity");

List<Map<String,Object>> items =
    (List<Map<String,Object>>) request.getAttribute("orderItems");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation | Fashion Factory</title>

<link rel="stylesheet"
 href="<%=cp%>/assests/css/order-success.css">
</head>

<body>

<div class="container">

    <div class="success-card">
        <div class="success-icon">✓</div>
        <h1>Order Placed Successfully!</h1>
        <p>Thank you for shopping with Fashion Factory.</p>
        <p>Your order has been confirmed.</p>
        <h3>Order ID: #<%=orderId%></h3>
    </div>

    <div class="card">
        <h2>Order Information</h2>

        <div class="grid">
            <p>Order ID<strong>#<%=orderId%></strong></p>
            <p>Order Date<strong><%=date%></strong></p>
            <p>Order Status<strong><%=status%></strong></p>
            <p>Payment Method<strong><%=payment%></strong></p>
            <p>Payment Status<strong><%=paymentStatus%></strong></p>
        </div>
    </div>

    <div class="card">
        <h2>Delivery Details</h2>

        <p>Customer Name<strong><%=customerName%></strong></p>
        <p>Email Address<strong><%=customerEmail%></strong></p>
        <p>Delivery Address<strong><%=address%></strong></p>
    </div>

    <div class="card">
        <h2>Ordered Items</h2>

        <% if (items != null) {
            for (Map<String,Object> item : items) {

                String image = (String)item.get("image");

                if (image == null || image.trim().isEmpty()) {
                    image = cp + "/assests/images/no-image.png";
                } else if (!image.startsWith("http://")
                        && !image.startsWith("https://")) {
                    image = cp + "/" + image.replaceFirst("^/+", "");
                }
        %>

        <div class="product">
            <img src="<%=image%>" alt="Product">

            <div>
                <h3><%=item.get("productName")%></h3>
                <p>Size: <%=item.get("size")%></p>
                <p>Quantity: <%=item.get("quantity")%></p>
                <p>Price: ₹<%=item.get("price")%></p>
                <strong>Subtotal: ₹<%=item.get("subtotal")%></strong>
            </div>
        </div>

        <% } } %>
    </div>

    <div class="card summary">
        <h2>Payment Summary</h2>

        <p>Total Quantity<strong><%=quantity%></strong></p>
        <p>Item Subtotal<strong>₹<%=String.format("%.2f",subtotal)%></strong></p>
        <p>Delivery Charges<strong>₹<%=String.format("%.2f",delivery)%></strong></p>

        <h2 class="total">
            Total Amount: ₹<%=total%>
        </h2>
    </div>

    <div class="actions">
        <a href="<%=cp%>/home">Continue Shopping</a>
    </div>

</div>

<script>
window.onload = function() {
    alert("Order placed successfully! Your Order ID is #<%=orderId%>");
};
</script>

</body>
</html>
