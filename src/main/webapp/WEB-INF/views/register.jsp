```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register | Fashion Factory</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/Style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assests/css/auth.css">
</head>
<body>

    <%@ include file="partials/navbar.jsp" %>

    <section class="register-section">
        <div class="register-container">

            <div class="register-heading">
                <h1>Create Account</h1>
                <p>Join Fashion Factory and explore your style.</p>
            </div>

            <%
                String error = (String) request.getAttribute("error");
                if (error != null) {
            %>
                <div class="error-message">
                    <%= error %>
                </div>
            <% } %>

            <form action="${pageContext.request.contextPath}/register"
                  method="post"
                  class="register-form">

                <div class="form-group">
                    <label for="name">Full Name</label>
                    <input type="text"
                           id="name"
                           name="name"
                           placeholder="Enter your full name"
                           required>
                </div>

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email"
                           id="email"
                           name="email"
                           placeholder="Enter your email"
                           required>
                </div>

                <div class="form-group">
                    <label for="phone">Phone Number</label>
                    <input type="tel"
                           id="phone"
                           name="phone"
                           placeholder="Enter your phone number"
                           required>
                </div>

                <div class="form-group">
                    <label for="address">Address</label>
                    <textarea id="address"
                              name="address"
                              placeholder="Enter your address"
                              rows="3"
                              required></textarea>
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password"
                           id="password"
                           name="password"
                           placeholder="Create a password"
                           required>
                </div>

                <div class="form-group">
                    <label for="confirmPassword">Confirm Password</label>
                    <input type="password"
                           id="confirmPassword"
                           name="confirmPassword"
                           placeholder="Confirm your password"
                           required>
                </div>

                <button type="submit" class="register-btn">
                    Create Account
                </button>

            </form>

            <div class="login-link">
                <p>
                    Already have an account?
                    <a href="${pageContext.request.contextPath}/login">
                        Login
                    </a>
                </p>
            </div>

        </div>
    </section>

    <%@ include file="partials/footer.jsp" %>

</body>
</html>
```