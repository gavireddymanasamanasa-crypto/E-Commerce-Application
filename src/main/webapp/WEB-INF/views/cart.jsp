<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fashionstore.model.CartItem" %>

<%
    List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

    Integer totalItems =
        (Integer) request.getAttribute("totalItems");

    Double cartTotal =
        (Double) request.getAttribute("cartTotal");

    if (totalItems == null) totalItems = 0;
    if (cartTotal == null) cartTotal = 0.0;
    if (cartItems == null) cartItems = new java.util.ArrayList<>();

    String contextPath = request.getContextPath();

    double deliveryCharges = cartItems.isEmpty() ? 0.0 : 40.0;
    double finalTotal = cartTotal + deliveryCharges;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>My Cart | Fashion Factory</title>

    <link rel="stylesheet"
        href="<%= contextPath %>/assests/css/Style.css">

    <link rel="stylesheet"
        href="<%= contextPath %>/assests/css/cart.css?v=2">

    <style>
        .cart-layout {
            display: grid;
            grid-template-columns: minmax(0, 1fr) 320px;
            gap: 30px;
            align-items: start;
        }

        .cart-items-container {
            min-width: 0;
        }

        .cart-item {
            display: grid;
            grid-template-columns: 180px minmax(0, 1fr) 100px;
            align-items: center;
            gap: 20px;
            padding: 20px;
            margin-bottom: 20px;
            box-sizing: border-box;
        }

        .cart-product-image {
            width: 180px;
            height: 180px;
            padding: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            background: #ffffff;
            border-radius: 10px;
            overflow: hidden;
            box-sizing: border-box;
        }

        .cart-product-image img {
            width: 100%;
            height: 100%;
            object-fit: contain;
            object-position: center;
            display: block;
        }

        .cart-product-details {
            min-width: 0;
        }

        .cart-item-right {
            text-align: right;
        }

        .add-more-products {
            display: inline-block;
            margin-top: 15px;
            padding: 13px 25px;
            background: var(--cyan);
            color: #20202b;
            text-decoration: none;
            font-weight: 600;
            border-radius: 25px;
            transition: 0.3s ease;
        }

        .add-more-products:hover {
            filter: brightness(1.1);
            transform: translateY(-2px);
        }

        .order-summary {
            width: 100%;
            box-sizing: border-box;
            position: sticky;
            top: 20px;
            align-self: start;
        }

        .summary-row {
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 10px;
            margin-bottom: 18px;
        }

        .summary-total {
            display: flex;
            justify-content: space-between;
            align-items: center;
            font-size: 18px;
            font-weight: 700;
            margin-top: 18px;
        }

        .checkout-btn {
            display: block;
            width: 100%;
            text-align: center;
            box-sizing: border-box;
            margin-top: 22px;
        }

        @media (max-width: 900px) {
            .cart-layout {
                grid-template-columns: 1fr;
            }

            .order-summary {
                position: static;
            }
        }

        @media (max-width: 600px) {
            .cart-item {
                grid-template-columns: 1fr;
                justify-items: center;
                text-align: center;
            }

            .cart-product-image {
                width: 100%;
                max-width: 220px;
                height: 220px;
            }

            .cart-item-right {
                text-align: center;
            }
        }
    </style>
</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <section class="cart-section">

        <div class="cart-heading">
            <h1>My Shopping Cart</h1>
            <p>Review your selected products before checkout.</p>
        </div>

        <div class="cart-layout">

            <!-- LEFT SIDE: CART PRODUCTS -->

            <div class="cart-items-container">

                <div class="cart-items-heading">
                    <h2>Shopping Items</h2>
                    <span><span id="headingItems"><%= totalItems %></span> Items</span>
                </div>

                <% if (cartItems.isEmpty()) { %>

                    <div class="empty-cart">
                        <div class="empty-cart-icon">🛍️</div>
                        <h2>Your Cart is Empty</h2>
                        <p>You haven't added any products yet.</p>

                        <a href="<%= contextPath %>/products"
                           class="shop-btn">
                            Start Shopping
                        </a>
                    </div>

                <% } else { %>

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

                    <div class="cart-item" data-price="<%= item.getPrice() %>">

                        <div class="cart-product-image">
                            <img src="<%= image %>"
                                 alt="<%= item.getProductName() %>">
                        </div>

                        <div class="cart-product-details">

                            <h3><%= item.getProductName() %></h3>

                            <p class="product-size">
                                Size:
                                <strong>
                                    <%= item.getSize() == null
                                        ? "Not selected" : item.getSize() %>
                                </strong>
                            </p>

                            <p class="product-price">
                                ₹<%= String.format("%.2f", item.getPrice()) %>
                            </p>

                            <form action="<%= contextPath %>/cart"
                                  method="post"
                                  class="quantity-form">

                                <input type="hidden"
                                       name="action"
                                       value="update">

                                <input type="hidden"
                                       name="cartItemId"
                                       value="<%= item.getCartItemId() %>">

                                <label>Quantity:</label>

                                <input type="number"
                                       class="qty-input"
                                       name="quantity"
                                       value="<%= item.getQuantity() %>"
                                       min="1"
                                       max="99"
                                       required>

                                <button type="submit" class="update-btn">
                                    Update
                                </button>

                            </form>

                        </div>

                        <div class="cart-item-right">

                            <p class="item-total">
                                ₹<span class="item-total-value"><%= String.format("%.2f",
                                    item.getTotalPrice()) %></span>
                            </p>

                            <form action="<%= contextPath %>/cart"
                                  method="post">

                                <input type="hidden"
                                       name="action"
                                       value="remove">

                                <input type="hidden"
                                       name="cartItemId"
                                       value="<%= item.getCartItemId() %>">

                                <button type="submit" class="remove-btn">
                                    Remove
                                </button>

                            </form>

                        </div>

                    </div>

                    <% } %>

                    <!-- ADD MORE PRODUCTS -->

                    <a href="<%= contextPath %>/products"
                       class="add-more-products">
                        + Add More Products
                    </a>

                <% } %>

            </div>

            <!-- RIGHT SIDE: ORDER SUMMARY -->

            <% if (!cartItems.isEmpty()) { %>

            <aside class="order-summary">

                <h2>Order Summary</h2>

                <div class="summary-row">
                    <span>Total Quantity</span>
                    <strong id="sumQty"><%= totalItems %></strong>
                </div>

                <div class="summary-row">
                    <span>Item Subtotal</span>
                    <strong>
                        ₹<span id="sumSubtotal"><%= String.format("%.2f", cartTotal) %></span>
                    </strong>
                </div>

                <div class="summary-row">
                    <span>Delivery Charges</span>
                    <strong>
                        ₹<%= String.format("%.2f", deliveryCharges) %>
                    </strong>
                </div>

                <div class="summary-divider"></div>

                <div class="summary-total">
                    <span>Cart Total</span>
                    <span>
                        ₹<span id="sumTotal"><%= String.format("%.2f", finalTotal) %></span>
                    </span>
                </div>

                <a href="<%= contextPath %>/checkout"
                   class="checkout-btn">
                    Proceed to Checkout
                </a>

                <p class="secure-message">
                    Secure shopping experience
                </p>

            </aside>

            <% } %>

        </div>

    </section>

    <%@ include file="partials/footer.jsp" %>

    <% if (!cartItems.isEmpty()) { %>
    <script>
        var DELIVERY_CHARGES = <%= deliveryCharges %>;

        // Recalculate item totals and order summary instantly
        function recalcCart() {
            var qtyTotal = 0;
            var subtotal = 0;

            document.querySelectorAll('.cart-item').forEach(function (item) {
                var price = parseFloat(item.getAttribute('data-price')) || 0;
                var qty = parseInt(item.querySelector('.qty-input').value, 10);

                if (isNaN(qty) || qty < 1) {
                    qty = 0;
                }

                var lineTotal = price * qty;

                item.querySelector('.item-total-value').textContent =
                    lineTotal.toFixed(2);

                qtyTotal += qty;
                subtotal += lineTotal;
            });

            document.getElementById('sumQty').textContent = qtyTotal;
            document.getElementById('headingItems').textContent = qtyTotal;
            document.getElementById('sumSubtotal').textContent =
                subtotal.toFixed(2);
            document.getElementById('sumTotal').textContent =
                (subtotal + DELIVERY_CHARGES).toFixed(2);
        }

        document.querySelectorAll('.qty-input').forEach(function (input) {

            // Update prices while typing or using the arrows
            input.addEventListener('input', recalcCart);

            // Save the new quantity automatically
            input.addEventListener('change', function () {
                var qty = parseInt(input.value, 10);

                if (!isNaN(qty) && qty >= 1 && qty <= 99) {
                    input.form.requestSubmit();
                }
            });
        });
    </script>
    <% } %>

</body>
</html>