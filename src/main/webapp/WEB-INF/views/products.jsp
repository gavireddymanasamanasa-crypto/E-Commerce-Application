
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.fashionstore.model.Product" %>
<%@ page import="com.fashionstore.model.Category" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <title>Products | Fashion Factory</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/Style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/products.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/navbar.css">

    <style>

        /* Navbar Styling */

        .navbar {
            background-color: #29243F !important;
            border-bottom: 1px solid #454052 !important;
        }

        .navbar .logo a {
            color: #FFFFFF !important;
        }

        .navbar .search-bar input {
            background-color: #252231 !important;
            color: #FFFFFF !important;
            border: 1px solid #454052 !important;
            border-radius: 25px 0 0 25px !important;
        }

        .navbar .search-bar button {
            background-color: #19C5D1 !important;
            color: #252231 !important;
            border-radius: 0 25px 25px 0 !important;
        }

        .navbar .navbar-links {
            display: flex !important;
            flex-direction: row !important;
            align-items: center !important;
            justify-content: flex-end !important;
            gap: 28px !important;
            white-space: nowrap !important;
        }

        .navbar .navbar-links a {
            color: #FFFFFF !important;
            font-weight: 600 !important;
        }

        .navbar .navbar-links a:hover {
            color: #19C5D1 !important;
        }

        /* Product Rating */

        .product-card-rating {
            display: flex;
            align-items: center;
            gap: 7px;
            margin: 12px 0;
            flex-wrap: wrap;
        }

        .product-card-rating .stars {
            color: #F5BD50;
            font-size: 19px;
            letter-spacing: 1px;
        }

        .product-card-rating .rating-value {
            color: #FFFFFF;
            font-size: 14px;
            font-weight: 600;
        }

        .product-card-rating .review-count {
            color: #C8C3D2;
            font-size: 12px;
        }

        .product-card-rating .no-rating {
            color: #C8C3D2;
            font-size: 13px;
        }

        @media(max-width: 900px) {
            .navbar .navbar-links {
                justify-content: center !important;
                gap: 16px !important;
            }
        }

    </style>

</head>

<body>

    <%@ include file="partials/navbar.jsp" %>

    <%
        List<Category> categories =
            (List<Category>) request.getAttribute("categories");

        List<Product> products =
            (List<Product>) request.getAttribute("products");

        Map<Integer, Double> ratingMap =
            (Map<Integer, Double>) request.getAttribute("ratingMap");

        Map<Integer, Integer> reviewCountMap =
            (Map<Integer, Integer>) request.getAttribute("reviewCountMap");
    %>

    <section class="products-section">

        <div class="products-heading">

            <h1>Our Collection</h1>

            <p>Explore the latest fashion trends</p>

        </div>


        <div class="products-layout">


            <!-- Filter Sidebar -->

            <aside class="filter-sidebar">

                <h2>Filters</h2>

                <div class="filter-group">

                    <label for="searchProduct">Search</label>

                    <input type="text"
                           id="searchProduct"
                           placeholder="Search products...">

                </div>


                <div class="filter-group">

                    <label for="categoryFilter">Category</label>

                    <select id="categoryFilter">

                        <option value="all">All Categories</option>

                        <%
                            if (categories != null) {

                                for (Category category : categories) {
                        %>

                            <option value="<%= category.getCategoryId() %>"
                                <%= request.getAttribute("selectedCategoryId") != null
                                    && ((Integer)request.getAttribute("selectedCategoryId"))
                                    == category.getCategoryId()
                                    ? "selected" : "" %>>

                                <%= category.getCategoryName() %>

                            </option>

                        <%
                                }
                            }
                        %>

                    </select>

                </div>


                <div class="filter-group">

                    <label>Price Range</label>

                    <div class="price-inputs">

                        <input type="number"
                               id="minPrice"
                               placeholder="Min ₹"
                               min="0">

                        <input type="number"
                               id="maxPrice"
                               placeholder="Max ₹"
                               min="0">

                    </div>

                </div>


                <div class="filter-group">

                    <label for="sortFilter">Sort By</label>

                    <select id="sortFilter">

                        <option value="default">Default</option>

                        <option value="low-high">
                            Price: Low to High
                        </option>

                        <option value="high-low">
                            Price: High to Low
                        </option>

                    </select>

                </div>


                <div class="filter-buttons">

                    <button type="button"
                            id="applyFilters"
                            class="apply-btn">

                        Apply Filters

                    </button>

                    <button type="button"
                            id="clearFilters"
                            class="clear-btn">

                        Clear

                    </button>

                </div>

            </aside>


            <!-- Products Display -->

            <div class="products-content">

                <div class="products-toolbar">

                    <h2>All Products</h2>

                    <p id="productCount"></p>

                </div>


                <div class="product-container" id="productContainer">

                    <%

                        if (products != null && !products.isEmpty()) {

                            for (Product product : products) {

                                Double avgValue = ratingMap == null
                                    ? null : ratingMap.get(product.getProductId());

                                Integer countValue = reviewCountMap == null
                                    ? null : reviewCountMap.get(product.getProductId());

                                double averageRating =
                                    avgValue == null ? 0.0 : avgValue;

                                int totalReviews =
                                    countValue == null ? 0 : countValue;

                    %>

                    <div class="product-card"

                         data-name="<%= product.getProductName().toLowerCase() %>"

                         data-category="<%= product.getCategoryId() %>"

                         data-price="<%= product.getPrice() %>">


                        <!-- Product Image -->

                        <div class="product-name-box">

                            <img
                                src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>"
                                alt="<%= product.getProductName() %>">

                        </div>


                        <!-- Product Information -->

                        <div class="product-info">

                            <h3>
                                <%= product.getProductName() %>
                            </h3>

                            <p>
                                <%= product.getDescription() %>
                            </p>


                            <!-- Product Price -->

                            <div class="product-price">

                                &#8377; <%= product.getPrice() %>

                            </div>


                            <!-- Product Rating -->

                            <div class="product-card-rating">

                                <% if (totalReviews > 0) { %>

                                    <span class="stars">

                                        <%
                                            for (int i = 1; i <= 5; i++) {
                                        %>

                                            <%= i <= Math.round(averageRating)
                                                ? "★" : "☆" %>

                                        <%
                                            }
                                        %>

                                    </span>

                                    <span class="rating-value">

                                        <%= String.format("%.1f", averageRating) %>

                                    </span>

                                    <span class="review-count">

                                        (<%= totalReviews %> reviews)

                                    </span>

                                <% } else { %>

                                    <span class="no-rating">
                                        No ratings yet
                                    </span>

                                <% } %>

                            </div>


                            <!-- View Details Button -->

                            <a class="product-button"

                               href="${pageContext.request.contextPath}/product-details?productId=<%= product.getProductId() %>">

                                View Details

                            </a>

                        </div>

                    </div>

                    <%
                            }
                        }
                    %>


                    <p class="no-products"
                       id="noProducts"
                       style="display:none;">

                        No products found.

                    </p>


                    <%
                        if (products == null || products.isEmpty()) {
                    %>

                        <p class="no-products">
                            No products available.
                        </p>

                    <%
                        }
                    %>

                </div>

            </div>

        </div>

    </section>


    <%@ include file="partials/footer.jsp" %>


    <!-- Product Filtering JavaScript -->

    <script>

        const searchInput =
            document.getElementById("searchProduct");

        const categorySelect =
            document.getElementById("categoryFilter");

        const minPriceInput =
            document.getElementById("minPrice");

        const maxPriceInput =
            document.getElementById("maxPrice");

        const sortSelect =
            document.getElementById("sortFilter");

        const productContainer =
            document.getElementById("productContainer");

        const productCount =
            document.getElementById("productCount");

        const noProducts =
            document.getElementById("noProducts");

        const applyButton =
            document.getElementById("applyFilters");

        const clearButton =
            document.getElementById("clearFilters");


        function applyFilters() {

            const searchValue =
                searchInput.value.trim().toLowerCase();

            const categoryValue =
                categorySelect.value;

            const minPrice = minPriceInput.value === ""
                ? 0 : Number(minPriceInput.value);

            const maxPrice = maxPriceInput.value === ""
                ? Infinity : Number(maxPriceInput.value);

            const sortValue = sortSelect.value;

            const cards = Array.from(
                productContainer.querySelectorAll(".product-card")
            );

            let visibleCount = 0;

            cards.forEach(card => {

                const name = card.dataset.name;

                const category = card.dataset.category;

                const price = Number(card.dataset.price);

                const matchesSearch =
                    name.includes(searchValue);

                const matchesCategory =
                    categoryValue === "all" ||
                    category === categoryValue;

                const matchesPrice =
                    price >= minPrice && price <= maxPrice;

                const isVisible =
                    matchesSearch && matchesCategory && matchesPrice;

                card.style.display =
                    isVisible ? "flex" : "none";

                if (isVisible) {
                    visibleCount++;
                }

            });


            // Sort visible products

            const sortedCards = cards.filter(
                card => card.style.display !== "none"
            );

            if (sortValue === "low-high") {

                sortedCards.sort((a, b) =>
                    Number(a.dataset.price) -
                    Number(b.dataset.price)
                );

            } else if (sortValue === "high-low") {

                sortedCards.sort((a, b) =>
                    Number(b.dataset.price) -
                    Number(a.dataset.price)
                );

            }

            sortedCards.forEach(card => {
                productContainer.appendChild(card);
            });


            productCount.textContent =
                "Showing " + visibleCount + " products";

            noProducts.style.display =
                visibleCount === 0 ? "block" : "none";

        }


        applyButton.addEventListener("click", applyFilters);


        clearButton.addEventListener("click", function() {

            searchInput.value = "";

            categorySelect.value = "all";

            minPriceInput.value = "";

            maxPriceInput.value = "";

            sortSelect.value = "default";

            applyFilters();

        });


        searchInput.addEventListener("input", applyFilters);

        sortSelect.addEventListener("change", applyFilters);

        applyFilters();

    </script>

</body>
</html>
