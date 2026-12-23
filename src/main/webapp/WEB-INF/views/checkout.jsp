<
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fashionstore.model.CartItem" %>
<%@ page import="com.fashionstore.model.User" %>

<%
    User user = (User) session.getAttribute("user");

    List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

    Double cartTotal =
        (Double) request.getAttribute("cartTotal");

    Integer totalItems =
        (Integer) request.getAttribute("totalItems");

    String errorMessage =
        (String) request.getAttribute("errorMessage");

    String contextPath = request.getContextPath();

    double total = cartTotal != null ? cartTotal : 0;
    int quantity = totalItems != null ? totalItems : 0;

    String customerAddress =
        user != null && user.getAddress() != null
        ? user.getAddress() : "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Checkout | Fashion Factory</title>

    <link rel="stylesheet"
        href="<%= contextPath %>/assests/css/Style.css">

    <link rel="stylesheet"
        href="<%= contextPath %>/assests/css/checkout.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="checkout-section">

    <div class="checkout-header">
        <h1>Checkout</h1>
        <p>Complete your details and place your order</p>
    </div>

    <% if (errorMessage != null) { %>
        <div class="checkout-error">
            <%= errorMessage %>
        </div>
    <% } %>

    <% if (cartItems != null && !cartItems.isEmpty()) { %>

    <form action="<%= contextPath %>/checkout"
          method="post"
          class="checkout-form">

        <div class="checkout-layout">

            <!-- LEFT SIDE -->
            <div class="checkout-left">

                <!-- Delivery Address -->
                <div class="checkout-card">

                    <h2>Delivery Address</h2>

                    <div class="checkout-field">
                        <label>Customer Name</label>
                        <input type="text"
                               value="<%= user != null ? user.getName() : "" %>"
                               readonly>
                    </div>

                    <div class="checkout-field">
                        <label>Email Address</label>
                        <input type="email"
                               value="<%= user != null ? user.getEmail() : "" %>"
                               readonly>
                    </div>

                    <div class="checkout-field">
                        <label>Delivery Address</label>
                        <textarea name="address"
                                  rows="4"
                                  placeholder="Enter your complete delivery address"
                                  required><%= customerAddress %></textarea>
                    </div>
                    <div class="checkout-field">
    <label>Landmark</label>
    <input type="text"
           name="landmark"
           placeholder="Enter nearby landmark"
           required>
</div>

                </div>

                <!-- Payment Method -->
                <div class="checkout-card">

                    <h2>Payment Method</h2>

                    <label class="payment-option">
                        <input type="radio"
                               name="paymentMethod"
                               value="COD"
                               required>
                        <span>Cash on Delivery</span>
                    </label>

                    <label class="payment-option">
                        <input type="radio"
                               name="paymentMethod"
                               value="UPI">
                        <span>UPI</span>
                    </label>

                    <label class="payment-option">
                        <input type="radio"
                               name="paymentMethod"
                               value="CARD">
                        <span>Credit / Debit Card</span>
                    </label>
                    <label class="payment-option">
    <input type="radio"
           name="paymentMethod"
           value="PHONEPE">
    <span>PhonePe</span>
</label>

<label class="payment-option">
    <input type="radio"
           name="paymentMethod"
           value="GOOGLE_PAY">
    <span>Google Pay</span>
</label>

                    <p class="payment-note">
                        Online payment is not integrated yet.
                        UPI and Card selections are currently for demonstration.
                    </p>

                </div>

            </div>

            <!-- RIGHT SIDE -->
            <div class="checkout-right">

               
<!-- Order Items -->
<div class="checkout-card order-items-card">

    <!-- Heading and Edit Cart Button -->
    <div class="order-heading-row">

        <h2>Your Order</h2>

        <a href="<%= contextPath %>/cart"
           class="edit-cart-btn">
            Edit Cart
        </a>

    </div>

    <% for (CartItem item : cartItems) {

        String image = item.getProductImage();

        if (image == null || image.trim().isEmpty()) {

            image = contextPath + "/assests/images/no-image.png";

        } else if (!image.startsWith("http://")
                && !image.startsWith("https://")) {

            image = contextPath + "/"
                    + image.replaceFirst("^/+", "");
        }

    %>

    <div class="checkout-product">

        <div class="checkout-product-image">
            <img src="<%= image %>" alt="Product Image">
        </div>

        <div class="checkout-product-details">

            <h3><%= item.getProductName() %></h3>

            <p>Size: <%= item.getSize() %></p>

            <p>Quantity: <%= item.getQuantity() %></p>

            <strong>
                ₹<%= String.format("%.2f", item.getTotalPrice()) %>
            </strong>

        </div>

    </div>

    <% } %>

</div>
               

                <!-- Final Summary -->
                <div class="checkout-card checkout-summary">

                    <h2>Order Summary</h2>

                    <div class="checkout-summary-row">
                        <span>Total Quantity</span>
                        <strong><%= quantity %></strong>
                    </div>

                    <div class="checkout-summary-row">
                        <span>Item Subtotal</span>
                        <strong>
                            ₹<%= String.format("%.2f", total) %>
                        </strong>
                    </div>

                    <div class="checkout-summary-row">
                        <span>Delivery Charges</span>
                        <strong>₹0.00</strong>
                    </div>

                    <hr>

                    <div class="checkout-grand-total">
                        <span>Cart Total</span>
                        <strong>
                            ₹<%= String.format("%.2f", total) %>
                        </strong>
                    </div>

                    <button type="submit" class="place-order-btn">
                        Place Order
                    </button>

                    <a href="<%= contextPath %>/cart"
                       class="back-cart-link">
                        Back to Cart
                    </a>

                </div>

            </div>

        </div>

    </form>

    <% } else { %>

        <div class="checkout-empty">
            <h2>Your Cart Is Empty</h2>
            <p>Please add products before proceeding to checkout.</p>

            <a href="<%= contextPath %>/products">
                Browse Products
            </a>
        </div>

    <% } %>

</section>

<jsp:include page="partials/footer.jsp" />

</body>
</html>

