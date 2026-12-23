
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<footer class="fashion-footer">

    <div class="footer-container">

        <!-- Brand Information -->
        <div class="footer-section">

            <h3>Fashion Factory</h3>

            <p>
                Discover your style with Fashion Factory.
                Explore the latest fashion collections and
                find your perfect look for every occasion.
            </p>

        </div>

        <!-- Quick Links -->
        <div class="footer-section">

            <h3>Quick Links</h3>

            <ul>
                <li>
                    <a href="<%= request.getContextPath() %>/">
                        Home
                    </a>
                </li>

                <li>
                    <a href="<%= request.getContextPath() %>/products">
                        Products
                    </a>
                </li>

                <li>
                    <a href="<%= request.getContextPath() %>/cart">
                        My Cart
                    </a>
                </li>

                <li>
                    <a href="<%= request.getContextPath() %>/my-orders">
                        My Orders
                    </a>
                </li>
            </ul>

        </div>

        <!-- Customer Support -->
        <div class="footer-section">

            <h3>Customer Support</h3>

            <ul>
                <li><a href="#">Contact Us</a></li>
                <li><a href="#">Privacy Policy</a></li>
                <li><a href="#">Return Policy</a></li>
            </ul>

        </div>

    </div>

    <!-- Copyright -->
    <div class="footer-bottom">

        <p>
            &copy; 2026 Fashion Factory. All Rights Reserved.
        </p>

    </div>

</footer>
