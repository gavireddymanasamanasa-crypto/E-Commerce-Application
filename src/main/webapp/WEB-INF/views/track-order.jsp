
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.fashionstore.model.Order" %>

<%
    Order order = (Order) request.getAttribute("order");

    if (order == null) {
        response.sendRedirect(request.getContextPath() + "/my-orders");
        return;
    }

    String status = order.getOrderStatus() == null
            ? "" : order.getOrderStatus().trim().toUpperCase();

    boolean placed = true;
    boolean confirmed = status.equals("CONFIRMED")
            || status.equals("SHIPPED")
            || status.equals("OUT FOR DELIVERY")
            || status.equals("DELIVERED");

    boolean shipped = status.equals("SHIPPED")
            || status.equals("OUT FOR DELIVERY")
            || status.equals("DELIVERED");

    boolean outForDelivery = status.equals("OUT FOR DELIVERY")
            || status.equals("DELIVERED");

    boolean delivered = status.equals("DELIVERED");

    boolean cancelled = status.equals("CANCELLED");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Track Order - Fashion Factory</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assests/css/footer.css">

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            background: #252231;
            color: white;
            font-family: Arial, sans-serif;
        }

        .tracking-container {
            max-width: 850px;
            margin: 55px auto;
            padding: 25px;
        }

        .tracking-card {
            background: #302B3D;
            padding: 30px;
            border-radius: 14px;
            margin-bottom: 25px;
        }

        h1 {
            margin-bottom: 25px;
        }

        h2 {
            color: #19C5D1;
            margin-bottom: 20px;
        }

        .order-info {
            display: flex;
            justify-content: space-between;
            padding: 13px 0;
            border-bottom: 1px solid #454052;
            gap: 15px;
        }

        .timeline {
            margin-top: 30px;
        }

        .step {
            display: flex;
            gap: 20px;
            min-height: 95px;
            position: relative;
        }

        .step:not(:last-child)::after {
            content: "";
            position: absolute;
            left: 17px;
            top: 38px;
            height: 55px;
            width: 3px;
            background: #555064;
        }

        .circle {
            width: 36px;
            height: 36px;
            min-width: 36px;
            border-radius: 50%;
            background: #555064;
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: bold;
        }

        .completed .circle {
            background: #19C5D1;
            color: #252231;
        }

        .completed:not(:last-child)::after {
            background: #19C5D1;
        }

        .step-content h3 {
            margin: 5px 0;
        }

        .step-content p {
            color: #c8c3d2;
            margin-top: 5px;
            font-size: 14px;
        }

        .cancelled-message {
            color: #ff7777;
            font-weight: bold;
            padding: 18px;
            background: #472d3a;
            border-radius: 8px;
        }

        .back-btn {
            display: inline-block;
            padding: 12px 22px;
            background: #19C5D1;
            color: #252231;
            text-decoration: none;
            font-weight: bold;
            border-radius: 7px;
        }

        @media(max-width:600px) {
            .tracking-container {
                padding: 15px;
            }

            .order-info {
                flex-direction: column;
            }
        }
    </style>
</head>

<body>

<jsp:include page="partials/navbar.jsp"/>

<div class="tracking-container">

    <h1>Track Your Order</h1>

    <div class="tracking-card">

        <h2>Order Information</h2>

        <div class="order-info">
            <strong>Order ID</strong>
            <span>#<%= order.getOrderId() %></span>
        </div>

        <div class="order-info">
            <strong>Order Date</strong>
            <span><%= order.getOrderDate() %></span>
        </div>

        <div class="order-info">
            <strong>Current Status</strong>
            <strong><%= order.getOrderStatus() %></strong>
        </div>

        <div class="order-info">
            <strong>Payment Status</strong>
            <span><%= order.getPaymentStatus() %></span>
        </div>

    </div>

    <div class="tracking-card">

        <h2>Delivery Progress</h2>

        <% if (cancelled) { %>

            <div class="cancelled-message">
                Your order has been cancelled.
            </div>

        <% } else { %>

        <div class="timeline">

            <div class="step completed">
                <div class="circle">✓</div>
                <div class="step-content">
                    <h3>Order Placed</h3>
                    <p>Your order has been successfully placed.</p>
                </div>
            </div>

            <div class="step <%= confirmed ? "completed" : "" %>">
                <div class="circle"><%= confirmed ? "✓" : "2" %></div>
                <div class="step-content">
                    <h3>Order Confirmed</h3>
                    <p>Your order has been confirmed.</p>
                </div>
            </div>

            <div class="step <%= shipped ? "completed" : "" %>">
                <div class="circle"><%= shipped ? "✓" : "3" %></div>
                <div class="step-content">
                    <h3>Shipped</h3>
                    <p>Your package is on its way.</p>
                </div>
            </div>

            <div class="step <%= outForDelivery ? "completed" : "" %>">
                <div class="circle"><%= outForDelivery ? "✓" : "4" %></div>
                <div class="step-content">
                    <h3>Out for Delivery</h3>
                    <p>Your package is on its way to your address.</p>
                </div>
            </div>

            <div class="step <%= delivered ? "completed" : "" %>">
                <div class="circle"><%= delivered ? "✓" : "5" %></div>
                <div class="step-content">
                    <h3>Delivered</h3>
                    <p>Your order has been delivered successfully.</p>
                </div>
            </div>

        </div>

        <% } %>

    </div>

    <a class="back-btn"
       href="<%= request.getContextPath() %>/my-orders">
        Back to My Orders
    </a>

</div>

<jsp:include page="partials/footer.jsp"/>

</body>
</html>
