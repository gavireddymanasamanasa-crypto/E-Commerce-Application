
<%@ page import="java.sql.ResultSet" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    ResultSet profile = (ResultSet) request.getAttribute("profile");

    if (profile == null) {
        response.sendRedirect(request.getContextPath() + "/profile");
        return;
    }

    String name = profile.getString("name");
    String email = profile.getString("email");
    String phone = profile.getString("phone");
    String address = profile.getString("address");

    if (phone == null) phone = "";
    if (address == null) address = "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Profile | Fashion Factory</title>

    <link rel="stylesheet"
        href="<%= request.getContextPath() %>/assests/css/profile.css">
</head>

<body>

<div class="profile-container">

    <div class="profile-header">
        <div class="profile-avatar">
            <%= name != null && !name.isEmpty()
                ? name.substring(0, 1).toUpperCase() : "U" %>
        </div>

        <h1>My Profile</h1>
        <p>Manage your personal information</p>
    </div>

    <% if ("true".equals(request.getParameter("success"))) { %>
        <div class="success-message">
            Profile updated successfully!
        </div>
    <% } %>

    <form action="<%= request.getContextPath() %>/profile"
          method="post">

        <div class="form-group">
            <label>Full Name</label>
            <input type="text" name="name"
                   value="<%= name == null ? "" : name %>"
                   required>
        </div>

        <div class="form-group">
            <label>Email Address</label>
            <input type="email" name="email"
                   value="<%= email == null ? "" : email %>"
                   required>
        </div>

        <div class="form-group">
            <label>Phone Number</label>
            <input type="tel" name="phone"
                   value="<%= phone %>">
        </div>

        <div class="form-group">
            <label>Delivery Address</label>
            <textarea name="address" rows="4"><%= address %></textarea>
        </div>

        <button type="submit" class="save-btn">
            Save Changes
        </button>

        <a href="<%= request.getContextPath() %>/home"
           class="back-btn">
            Back to Home
        </a>

    </form>

</div>

</body>
</html>
