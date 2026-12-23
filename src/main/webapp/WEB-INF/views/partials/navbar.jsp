
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    Object navUser = session.getAttribute("user");
    boolean isLoggedIn = navUser != null;
%>

<style>
    .navbar {
        width: 100%;
        background-color: #29243F;
        border-bottom: 1px solid #454052;
        box-sizing: border-box;
    }

    .navbar * {
        box-sizing: border-box;
    }

    .navbar-container {
        width: 94%;
        max-width: 1400px;
        min-height: 80px;
        margin: auto;
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 25px;
        flex-wrap: wrap;
        padding: 15px 0;
    }

    .navbar .logo a {
        color: #FFFFFF;
        font-size: 23px;
        font-weight: bold;
        text-decoration: none;
        white-space: nowrap;
    }

    .navbar .search-bar {
        display: flex;
        flex: 1;
        max-width: 360px;
        min-width: 180px;
        margin: 0;
    }

    .navbar .search-bar input {
        width: 100%;
        min-width: 0;
        padding: 11px 15px;
        background-color: #252231;
        color: #FFFFFF;
        border: 1px solid #454052;
        border-radius: 25px 0 0 25px;
        outline: none;
    }

    .navbar .search-bar input::placeholder {
        color: #aaa5b5;
    }

    .navbar .search-bar button {
        padding: 10px 18px;
        background-color: #19C5D1;
        color: #252231;
        border: none;
        border-radius: 0 25px 25px 0;
        cursor: pointer;
        font-weight: bold;
    }

    .navbar .navbar-links {
        display: flex;
        align-items: center;
        justify-content: flex-end;
        gap: 24px;
        flex-wrap: wrap;
    }

    .navbar .navbar-links a {
        color: #FFFFFF;
        font-size: 16px;
        font-weight: 600;
        text-decoration: none;
        white-space: nowrap;
        transition: color 0.3s;
    }

    .navbar .navbar-links a:hover {
        color: #19C5D1;
    }

    @media(max-width: 900px) {
        .navbar-container {
            justify-content: center;
        }

        .navbar .search-bar {
            order: 3;
            flex-basis: 100%;
            max-width: 100%;
        }

        .navbar .navbar-links {
            justify-content: center;
            gap: 16px;
        }
    }
</style>

<header class="navbar">

    <div class="container navbar-container">

        <!-- Logo -->
        <div class="logo">
            <a href="${pageContext.request.contextPath}/home">
                Fashion Factory
            </a>
        </div>

        <!-- Search Bar -->
        <form class="search-bar"
              action="${pageContext.request.contextPath}/products"
              method="get">

            <input type="text"
                   name="keyword"
                   placeholder="Search for fashion products..." />

            <button type="submit">Search</button>
        </form>

        <!-- Navigation Links -->
        <nav class="navbar-links">

            <a href="${pageContext.request.contextPath}/home">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/products">
                Products
            </a>

            <% if (isLoggedIn) { %>

    <a href="${pageContext.request.contextPath}/my-orders">
        My Orders
    </a>

    <a href="${pageContext.request.contextPath}/wishlist">
        ♡ My Wishlist
    </a>

    <a href="${pageContext.request.contextPath}/profile">
        Profile
    </a>

<% } else { %>

                <a href="${pageContext.request.contextPath}/login">
                    Login
                </a>

            <% } %>

            <a href="${pageContext.request.contextPath}/cart">
                Cart
            </a>

        </nav>

    </div>

</header>
