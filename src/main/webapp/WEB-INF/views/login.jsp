

<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

\<!DOCTYPE html>

\<html> \<head>     \<meta charset="UTF-8">     \<meta name="viewport" content="width=device-width, initial-scale=1.0">

```
<title>Login | Fashion Factory</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/assests/css/Style.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/assests/css/auth.css">
```

\</head>

\<body>

```
<%@ include file="partials/navbar.jsp" %>

<section class="login-section">

    <div class="login-container">

        <h2 class="login-heading">Welcome Back</h2>

        <p class="login-subheading">
            Login to your Fashion Factory account
        </p>

        <% 
            String error = (String) request.getAttribute("error");

            if (error != null) {
        %>
            <p class="error-message"><%= error %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/login"
              method="post"
              class="login-form">

            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email"
                       id="email"
                       name="email"
                       placeholder="Enter your email"
                       required>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password"
                       id="password"
                       name="password"
                       placeholder="Enter your password"
                       required>
            </div>

            <button type="submit" class="login-btn">
                Login
            </button>

        </form>

        <p class="register-link">
            Don't have an account?
            <a href="${pageContext.request.contextPath}/register">
                Create Account
            </a>
        </p>

    </div>

</section>

<%@ include file="partials/footer.jsp" %>
```

\</body>
\</html>
