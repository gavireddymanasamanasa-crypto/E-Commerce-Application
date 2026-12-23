
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.fashionstore.model.Product" %>
<%@ page import="com.fashionstore.model.ProductVariant" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Product Details | Fashion Factory</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assests/css/Style.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/assests/css/product-details.css">

    <style>
        /* Product Action Buttons */
        .product-action-buttons {
            display: flex;
            align-items: center;
            gap: 12px;
            flex-wrap: wrap;
            margin-top: 20px;
        }

        /* Wishlist Heart Button */
        .wishlist-btn {
            width: 50px;
            height: 48px;
            min-width: 50px;
            display: flex;
            align-items: center;
            justify-content: center;
            background: #252231;
            color: #FF8296;
            border: 1px solid #FF8296;
            border-radius: 8px;
            font-size: 29px;
            cursor: pointer;
            transition: 0.3s ease;
        }

        .wishlist-btn:hover {
            background: #FF8296;
            color: #252231;
            transform: scale(1.06);
        }

        .wishlist-btn:active {
            transform: scale(0.95);
        }
    </style>
</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <%
        Product product =
            (Product) request.getAttribute("product");

        List<Product> relatedProducts =
            (List<Product>) request.getAttribute("relatedProducts");

        List<ProductVariant> variants =
            (List<ProductVariant>) request.getAttribute("variants");

        String successMessage =
            (String) request.getAttribute("successMessage");

        // Existing out-of-stock products
        boolean isOutOfStockProduct =
            product != null &&
            (product.getProductId() == 3 ||
             product.getProductId() == 5);
    %>

    <section class="product-details-section">

        <% if (product != null) { %>

        <!-- PRODUCT DETAILS CONTAINER -->
        <div class="product-details-container">

            <!-- Product Image -->
            <div class="product-details-image">

                <img
                    src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>"
                    alt="<%= product.getProductName() %>">

            </div>

            <!-- Product Information -->
            <div class="product-details-info">

                <p class="product-category">
                    Fashion Factory Collection
                </p>

                <h1>
                    <%= product.getProductName() %>
                </h1>

                <h2 class="product-details-price">
                    ₹<%= product.getPrice() %>
                </h2>

                <!-- Product Description -->
                <div class="product-description">

                    <h3>Product Description</h3>

                    <p>
                        <%= product.getDescription() %>
                    </p>

                </div>

                <!-- Success Message -->
                <% if (successMessage != null) { %>

                    <p class="success-message">
                        <%= successMessage %>
                    </p>

                <% } %>

                <!-- Add to Cart Form -->
                <form action="${pageContext.request.contextPath}/cart"
                      method="post"
                      id="addToCartForm">

                    <input type="hidden"
                           name="action"
                           value="add">

                    <input type="hidden"
                           name="productId"
                           value="<%= product.getProductId() %>">

                    <input type="hidden"
                           name="variantId"
                           id="variantId">

                    <!-- Size Selection -->
                    <div class="size-section">

                        <h3>Available Sizes</h3>

                        <p class="size-instruction">
                            Please select your preferred size.
                        </p>

                        <div class="size-options">

                            <% if (variants != null && !variants.isEmpty()) {

                                for (ProductVariant variant : variants) {
                            %>

                                <label>

                                    <input type="radio"
                                           name="variantChoice"
                                           value="<%= variant.getVariantId() %>"
                                           data-stock="<%= variant.getStock() %>"
                                           <%= variant.getStock() <= 0
                                                ? "disabled" : "" %>>

                                    <span>
                                        <%= variant.getSize() %>

                                        <%= variant.getStock() <= 0
                                            ? "(Out of Stock)" : "" %>
                                    </span>

                                </label>

                            <%  }
                               } else { %>

                                <p class="size-instruction">
                                    No sizes are available.
                                </p>

                            <% } %>

                        </div>
                    </div>

                    <!-- Quantity -->
                    <div class="quantity-section">

                        <h3>Quantity</h3>

                        <input type="number"
                               id="quantity"
                               name="quantity"
                               value="1"
                               min="1"
                               max="10"
                               required>

                    </div>

                </form>

                <!-- Separate Wishlist Form -->
                <form id="addToWishlistForm"
                      action="${pageContext.request.contextPath}/add-to-wishlist"
                      method="post">

                    <input type="hidden"
                           name="productId"
                           value="<%= product.getProductId() %>">

                </form>

                <!-- Product Action Buttons -->
                <div class="product-action-buttons">

                    <% if (isOutOfStockProduct) { %>

                        <button type="button"
                                class="add-to-cart-btn"
                                disabled>
                            Out of Stock
                        </button>

                    <% } else { %>

                        <button type="submit"
                                form="addToCartForm"
                                class="add-to-cart-btn">
                            Add to Cart
                        </button>

                    <% } %>

                    <!-- Wishlist Heart -->
                    <button type="submit"
                            form="addToWishlistForm"
                            class="wishlist-btn"
                            title="Add to Wishlist"
                            aria-label="Add to Wishlist">
                        ♡
                    </button>

                    <a href="${pageContext.request.contextPath}/products"
                       class="back-to-products-btn">
                        Back to Products
                    </a>

                </div>

            </div>

        </div>

        <!-- RELATED PRODUCTS -->
        <section class="related-products-section">

            <h2>Related Products</h2>

            <p class="related-products-subtitle">
                Explore more products from our collection.
            </p>

            <div class="related-products-container">

                <% if (relatedProducts != null &&
                       !relatedProducts.isEmpty()) {

                    for (Product related : relatedProducts) {

                        if (related.getProductId() != product.getProductId()) {
                %>

                    <div class="related-product-card">

                        <div class="related-product-image">

                            <img
                                src="${pageContext.request.contextPath}/<%= related.getImageUrl() %>"
                                alt="<%= related.getProductName() %>">

                        </div>

                        <div class="related-product-info">

                            <h3>
                                <%= related.getProductName() %>
                            </h3>

                            <p>
                                ₹<%= related.getPrice() %>
                            </p>

                            <a href="${pageContext.request.contextPath}/product-details?productId=<%= related.getProductId() %>">
                                View Details
                            </a>

                        </div>

                    </div>

                <%
                        }
                    }

                } else {
                %>

                    <p class="no-related-products">
                        No related products available.
                    </p>

                <% } %>

            </div>

        </section>

        <% } else { %>

            <!-- Product Not Found -->
            <div class="product-not-found">

                <h2>Product Not Found</h2>

                <a href="${pageContext.request.contextPath}/products">
                    Back to Products
                </a>

            </div>

        <% } %>

    </section>

    <!-- Footer -->
    <%@ include file="partials/footer.jsp" %>

    <!-- JavaScript -->
    <script>

        const variantInputs =
            document.querySelectorAll('input[name="variantChoice"]');

        const variantIdInput =
            document.getElementById("variantId");

        const quantityInput =
            document.getElementById("quantity");

        const addToCartForm =
            document.getElementById("addToCartForm");

        // Store the selected variant ID
        variantInputs.forEach(function(input) {

            input.addEventListener("change", function() {

                variantIdInput.value = this.value;

                const stock = parseInt(this.dataset.stock);

                quantityInput.max = stock;

                if (parseInt(quantityInput.value) > stock) {
                    quantityInput.value = stock;
                }

            });

        });

        // Validate before submitting Add to Cart
        if (addToCartForm) {

            addToCartForm.addEventListener("submit", function(event) {

                if (!variantIdInput.value) {

                    event.preventDefault();

                    alert("Please select an available size.");

                    return;
                }

                const quantity = parseInt(quantityInput.value);

                const maxStock = parseInt(quantityInput.max);

                if (quantity < 1 || quantity > maxStock) {

                    event.preventDefault();

                    alert("Please enter a valid quantity.");
                }

            });

        }

    </script>

</body>
</html>
