
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fashionstore.model.WishlistItem" %>

<%
    List<WishlistItem> wishlistItems =
        (List<WishlistItem>) request.getAttribute("wishlistItems");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Wishlist - Fashion Factory</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/wishlist.css">
          <link rel="stylesheet"
      href="${pageContext.request.contextPath}/assests/css/footer.css">

</head>
<body>

    <!-- Navbar -->
    <jsp:include page="partials/navbar.jsp"/>

    <main class="wishlist-container">

        <div class="wishlist-heading">
            <h1>My Wishlist <span>♡</span></h1>
            <p>Your favourite fashion products, saved in one place.</p>
        </div>

        <% if ("true".equals(request.getParameter("removed"))) { %>
            <div class="wishlist-message">
                Product removed from your wishlist successfully.
            </div>
        <% } %>

        <% if ("true".equals(request.getParameter("notFound"))) { %>
            <div class="wishlist-message">
                This product was not found in your wishlist.
            </div>
        <% } %>

        <% if (wishlistItems != null && !wishlistItems.isEmpty()) { %>

            <div class="wishlist-count">
                <%= wishlistItems.size() %> Saved Product(s)
            </div>

            <div class="wishlist-grid">

                <% for (WishlistItem item : wishlistItems) { %>

                    <div class="wishlist-card">

                        <div class="wishlist-image">

                            <% if (item.getImageUrl() != null &&
                                   !item.getImageUrl().trim().isEmpty()) { %>

                                <img
                                    src="<%= request.getContextPath() + "/" +
                                        item.getImageUrl().replaceFirst("^/", "") %>"
                                    alt="<%= item.getProductName() %>">

                            <% } else { %>

                                <div class="no-image">
                                    No Image Available
                                </div>

                            <% } %>

                        </div>

                        <div class="wishlist-info">

                            <h3><%= item.getProductName() %></h3>

                            <p class="wishlist-description">
                                <%= item.getDescription() == null
                                    ? "" : item.getDescription() %>
                            </p>

                            <div class="wishlist-price">
                                ₹<%= String.format("%.2f", item.getPrice()) %>
                            </div>

                            <div class="wishlist-actions">

                                <form action="<%= request.getContextPath() %>/remove-from-wishlist"
                                      method="post">

                                    <input type="hidden"
                                           name="productId"
                                           value="<%= item.getProductId() %>">

                                    <button type="submit"
                                            class="remove-btn">
                                        Remove ♡
                                    </button>

                                </form>

                            </div>

                        </div>

                    </div>

                <% } %>

            </div>

        <% } else { %>

            <div class="empty-wishlist">

                <div class="empty-heart">♡</div>

                <h2>Your Wishlist is Empty</h2>

                <p>You haven't saved any products yet.</p>

                <a href="<%= request.getContextPath() %>/products"
                   class="shop-btn">
                    Explore Products
                </a>

            </div>

        <% } %>

    </main>

    <!-- Footer -->
    <jsp:include page="partials/footer.jsp"/>

</body>
</html>
