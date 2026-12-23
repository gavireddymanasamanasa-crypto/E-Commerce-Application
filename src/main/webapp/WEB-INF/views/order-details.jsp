
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map" %>
<%@ page import="com.fashionstore.model.Order" %>

<%
    Order order = (Order) request.getAttribute("order");
    List<Map<String, Object>> orderItems =
        (List<Map<String, Object>>) request.getAttribute("orderItems");

    if (order == null) {
        response.sendRedirect(request.getContextPath() + "/my-orders");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Details - Fashion Factory</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assests/css/orders.css">
    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assests/css/footer.css">

    <style>
        .details-container {
            max-width: 1000px;
            margin: 50px auto;
            padding: 25px;
            color: white;
        }

        .details-card {
            background: #302B3D;
            padding: 25px;
            border-radius: 12px;
            margin-bottom: 25px;
        }

        .details-card h2 {
            color: #19C5D1;
            margin-bottom: 20px;
        }

        .detail-row {
            display: flex;
            justify-content: space-between;
            gap: 15px;
            padding: 12px 0;
            border-bottom: 1px solid #454052;
        }

        .item-card {
            display: flex;
            align-items: center;
            gap: 20px;
            background: #302B3D;
            padding: 18px;
            border-radius: 12px;
            margin-bottom: 15px;
        }

        .item-card img {
            width: 100px;
            height: 110px;
            object-fit: cover;
            border-radius: 8px;
        }

        .item-info {
            flex: 1;
        }

        .item-info h3 {
            margin-bottom: 8px;
        }

        .track-btn, .back-btn {
            display: inline-block;
            padding: 12px 22px;
            background: #19C5D1;
            color: #252231;
            text-decoration: none;
            font-weight: bold;
            border-radius: 7px;
            margin: 10px 10px 0 0;
        }

        @media(max-width:600px) {
            .detail-row {
                flex-direction: column;
            }

            .item-card {
                align-items: flex-start;
            }
        }
    </style>
</head>

<body>

<jsp:include page="partials/navbar.jsp"/>

<div class="details-container">

    <h1>Order Details</h1>

    <div class="details-card">
        <h2>Order Information</h2>

        <div class="detail-row">
            <strong>Order ID</strong>
            <span>#<%= order.getOrderId() %></span>
        </div>

        <div class="detail-row">
            <strong>Order Date</strong>
            <span><%= order.getOrderDate() %></span>
        </div>

        <div class="detail-row">
            <strong>Order Status</strong>
            <span><%= order.getOrderStatus() %></span>
        </div>

        <div class="detail-row">
            <strong>Payment Method</strong>
            <span><%= order.getPaymentMethod() %></span>
        </div>

        <div class="detail-row">
            <strong>Payment Status</strong>
            <span><%= order.getPaymentStatus() %></span>
        </div>

        <div class="detail-row">
            <strong>Delivery Address</strong>
            <span><%= order.getAddress() %></span>
        </div>

        <div class="detail-row">
            <strong>Total Amount</strong>
            <strong>₹<%= String.format("%.2f", order.getTotalAmount()) %></strong>
        </div>
    </div>

    <div class="details-card">
        <h2>Products Ordered</h2>

        <% if (orderItems != null && !orderItems.isEmpty()) {
            for (Map<String, Object> item : orderItems) {
                String imageUrl = (String) item.get("imageUrl");
        %>

        <div class="item-card">

            <% if (imageUrl != null && !imageUrl.trim().isEmpty()) { %>
                <img src="<%= request.getContextPath() + "/" + imageUrl %>"
                     alt="Product">
            <% } %>

            <div class="item-info">
                <h3><%= item.get("productName") %></h3>
                <p>Size: <%= item.get("size") %></p>
                <p>Quantity: <%= item.get("quantity") %></p>
                <p>Price: ₹<%= item.get("price") %></p>
                <strong>Subtotal: ₹<%= item.get("subtotal") %></strong>
            </div>

        </div>

        <% } } else { %>
            <p>No products found for this order.</p>
        <% } %>
    </div>

    <a class="track-btn"
       href="<%= request.getContextPath() %>/track-order?orderId=<%= order.getOrderId() %>">
        Track Order
    </a>

    <a class="back-btn"
       href="<%= request.getContextPath() %>/my-orders">
        Back to My Orders
    </a>

</div>

<jsp:include page="partials/footer.jsp"/>

</body>
</html>
