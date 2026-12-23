
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.fashionstore.model.Order" %>

<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");

    SimpleDateFormat dateFormat =
        new SimpleDateFormat("dd MMM yyyy, hh:mm a");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Orders | Fashion Factory</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/orders.css">
          
          <link rel="stylesheet"
      href="${pageContext.request.contextPath}/assests/css/footer.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp"/>

<section class="orders-section">

    <div class="orders-container">

        <div class="orders-heading">
            <h1>My Orders</h1>
            <p>View and manage all your Fashion Factory orders.</p>
        </div>

        <% if (orders == null || orders.isEmpty()) { %>

            <div class="empty-orders">
                <h2>No Orders Yet!</h2>
                <p>You haven't placed any orders yet.</p>

                <a href="<%= request.getContextPath() %>/products"
                   class="shop-btn">
                    Start Shopping
                </a>
            </div>

        <% } else { %>

            <div class="orders-list">

                <% for (Order order : orders) { %>

                    <div class="order-card">

                        <div class="order-card-header">

                            <div>
                                <h3>
                                    Order #<%= order.getOrderId() %>
                                </h3>

                                <p>
                                    <%= order.getOrderDate() != null
                                        ? dateFormat.format(order.getOrderDate())
                                        : "Date unavailable" %>
                                </p>
                            </div>

                            <span class="order-status">
                                <%= order.getOrderStatus() %>
                            </span>

                        </div>

                        <div class="order-card-body">

                            <div class="order-info">
                                <span>Payment Method</span>
                                <strong>
                                    <%= order.getPaymentMethod() %>
                                </strong>
                            </div>

                            <div class="order-info">
                                <span>Payment Status</span>
                                <strong>
                                    <%= order.getPaymentStatus() %>
                                </strong>
                            </div>

                            <div class="order-info">
                                <span>Total Amount</span>
                                <strong class="order-amount">
                                    ₹<%= String.format("%.2f",
                                        order.getTotalAmount()) %>
                                </strong>
                            </div>

                        </div>

                        <div class="order-card-footer">

                            <span>Order #<%= order.getOrderId() %></span>

                            <a href="<%= request.getContextPath() %>/order-details?orderId=<%= order.getOrderId() %>"
                               class="view-order-btn">
                                View Order
                            </a>

                        </div>

                    </div>

                <% } %>

            </div>

        <% } %>

    </div>

</section>

<jsp:include page="partials/footer.jsp"/>

</body>
</html>
