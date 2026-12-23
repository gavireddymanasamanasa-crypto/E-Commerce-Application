
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="java.util.List,com.fashionstore.model.Category,com.fashionstore.model.Product" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Fashion Factory | Home</title>

    <!-- Common CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/Style.css">

    <!-- Home CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/home.css">
</head>

<body>

    <!-- Header -->
    <header class="site-header">

        <a class="logo"
           href="${pageContext.request.contextPath}/home">
            Fashion Factory
        </a>

        <form class="search-form"
              action="${pageContext.request.contextPath}/products"
              method="get">

            <input type="text"
                   name="keyword"
                   placeholder="Search for fashion products..."
                   aria-label="Search products">

            <button type="submit">Search</button>
        </form>

        <nav class="nav-links">

            <a href="${pageContext.request.contextPath}/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/products">
                Products
            </a>

            <a href="${pageContext.request.contextPath}/login">
                Login
            </a>
            <a href="${pageContext.request.contextPath}/profile">
    My Profile
</a>


            <a href="${pageContext.request.contextPath}/cart">
                Cart
            </a>
            
<a href="${pageContext.request.contextPath}/my-orders">
    My Orders
</a>

        </nav>

    </header>


    <main>

        <!-- Hero Section -->
        <section class="hero-section">

            <div class="hero-content">

                <span class="hero-badge">
                    New season arrivals
                </span>

                <h1>
                    Discover Your Style<br>
                    with Fashion Factory
                </h1>

                <p>
                    Explore the latest trends in fashion.
                    Find your perfect look and express your
                    unique style with us.
                </p>

                <a href="#categories" class="hero-button">
                    Explore Now
                </a>

            </div>


            <div class="hero-visual"
                 style="display:flex; justify-content:flex-end; width:100%; max-width:none; height:auto;">

                <img
                    src="https://i.pinimg.com/474x/13/5d/4d/135d4daf5bebabec2531ee8b8061e78c.jpg"
                    alt="Fashion Collection"
                    class="hero-fashion-image"
                    style="width:350px !important; height:320px !important; max-width:100%; object-fit:cover; object-position:center 10%; border-radius:18px;">

            </div>

        </section>


        <!-- Shop By Category -->
        <section class="featured-section" id="categories">

            <h2>Shop by Category</h2>

            <div class="category-container">

                <%

                    List<Category> categories =
                        (List<Category>) request.getAttribute("categories");

                    if (categories != null && !categories.isEmpty()) {

                        for (Category category : categories) {

                %>

                    <!-- Category Card -->
                
<div class="category-card">

    <!-- Category Image Box -->
    <div class="category-image-box">
        <img
            src="${pageContext.request.contextPath}/<%= category.getImageUrl() %>"
            alt="<%= category.getCategoryName() %>"
            class="category-image">
    </div>

    <!-- Category Information -->
    <div class="category-info">

        <h3>
            <%= category.getCategoryName() %>
        </h3>

        <p>
            Discover our latest
            <%= category.getCategoryName() %>
            collection.
        </p>

        <!-- Category-wise Explore Link -->
        <a href="${pageContext.request.contextPath}/products?categoryId=<%= category.getCategoryId() %>">
            Explore
        </a>

    </div>

</div>

                <%

                        }

                    } else {

                %>

                    <p class="empty-message">
                        No categories available right now.
                    </p>

                <%

                    }

                %>

            </div>

        </section>


        <!-- Latest Products -->
        <section class="featured-section" id="latest-products">

            <div class="section-top">

                <h2>Latest Products</h2>

                <a class="view-all"
                   href="${pageContext.request.contextPath}/products">
                    View All
                </a>

            </div>


            <div class="product-container">

                <%

                    List<Product> latestProducts =
                        (List<Product>) request.getAttribute("latestProducts");

                    if (latestProducts != null && !latestProducts.isEmpty()) {

                        for (Product product : latestProducts) {

                %>

                    <div class="product-card">

                        <div class="product-name-box">

                            <img
                                src="${pageContext.request.contextPath}/<%= product.getImageUrl() %>"
                                alt="<%= product.getProductName() %>">

                        </div>


                        <div class="product-info">

                            <h3>
                                <%= product.getProductName() %>
                            </h3>

                            <p>
                                <%= product.getDescription() %>
                            </p>

                            <div class="product-price">
                                &#8377; <%= product.getPrice() %>
                            </div>

                            <a class="product-button"
                               href="${pageContext.request.contextPath}/cart">
                                Add to Cart
                            </a>

                        </div>

                    </div>

                <%

                        }

                    } else {

                %>

                    <p class="empty-message">
                        No latest products available right now.
                    </p>

                <%

                    }

                %>

            </div>

        </section>

    </main>


    <!-- Footer -->
    <jsp:include page="/WEB-INF/views/partials/footer.jsp" />

</body>

</html>
