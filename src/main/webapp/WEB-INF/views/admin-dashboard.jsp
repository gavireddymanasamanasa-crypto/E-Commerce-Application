
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/assests/css/admin-dashboard.css">
</head>

<body>

<div class="dashboard-container">

    <!-- Sidebar -->
    <aside class="sidebar">

        <div class="brand">
            <div class="brand-icon">S</div>
            <div>
                <h2>Store Admin</h2>
                <span>Management Panel</span>
            </div>
        </div>

        <div class="menu-heading">MAIN MENU</div>

        <nav class="sidebar-menu">

            <a href="<%= request.getContextPath() %>/admin/categories"
               class="menu-item">
                <span class="menu-icon">▦</span>
                Categories
            </a>

            <a href="<%= request.getContextPath() %>/admin/products"
               class="menu-item">
                <span class="menu-icon">▣</span>
                Products
            </a>

            <a href="<%= request.getContextPath() %>/admin/delivery-partners"
               class="menu-item">
                <span class="menu-icon">♧</span>
                Delivery Partners
            </a>

            <a href="<%= request.getContextPath() %>/admin/customers"
               class="menu-item">
                <span class="menu-icon">♙</span>
                Customers
            </a>

            <a href="<%= request.getContextPath() %>/admin/orders"
               class="menu-item">
                <span class="menu-icon">▤</span>
                Orders
            </a>

            <a href="<%= request.getContextPath() %>/admin/manager"
               class="menu-item">
                <span class="menu-icon">♧</span>
                Manager
            </a>

            <a href="<%= request.getContextPath() %>/admin/users"
               class="menu-item">
                <span class="menu-icon">♙</span>
                Users
            </a>

            <div class="menu-heading">PREFERENCES</div>

            <a href="<%= request.getContextPath() %>/admin/settings"
               class="menu-item">
                <span class="menu-icon">⚙</span>
                Settings
            </a>

            <a href="<%= request.getContextPath() %>/admin/reports"
               class="menu-item">
                <span class="menu-icon">▥</span>
                Reports
            </a>

        </nav>

        <div class="sidebar-bottom">
            <div class="admin-profile">
                <div class="admin-avatar">A</div>
                <div>
                    <h4>Administrator</h4>
                    <span>Store Admin</span>
                </div>
            </div>
        </div>

    </aside>


    <!-- Main Content -->
    <main class="main-content">

        <header class="topbar">

            <div>
                <h1>Dashboard Overview</h1>
                <p>Welcome back! Here's what's happening with your store.</p>
            </div>

            <div class="topbar-right">
                <div class="admin-label">
                    <span class="status-dot"></span>
                    Admin Panel
                </div>
            </div>

        </header>


        <!-- Overview Cards -->
        <section class="overview-section">

            <div class="section-heading">
                <h2>Store Overview</h2>
                <span>Overall summary</span>
            </div>

            <div class="stats-grid">

                <div class="stat-card">
                    <div class="stat-top">
                        <span>Total Categories</span>
                        <div class="stat-icon purple">▦</div>
                    </div>
                    <h2>—</h2>
                    <p>Product categories</p>
                </div>

                <div class="stat-card">
                    <div class="stat-top">
                        <span>Total Products</span>
                        <div class="stat-icon cyan">▣</div>
                    </div>
                    <h2>—</h2>
                    <p>Products in store</p>
                </div>

                <div class="stat-card">
                    <div class="stat-top">
                        <span>Total Customers</span>
                        <div class="stat-icon orange">♙</div>
                    </div>
                    <h2>—</h2>
                    <p>Registered customers</p>
                </div>

                <div class="stat-card">
                    <div class="stat-top">
                        <span>Total Orders</span>
                        <div class="stat-icon green">▤</div>
                    </div>
                    <h2>—</h2>
                    <p>Orders received</p>
                </div>

            </div>

        </section>


        <!-- Management Section -->
        <section class="management-section">

            <div class="section-heading">
                <h2>Store Management</h2>
                <span>Manage your store operations</span>
            </div>

            <div class="management-grid">

                <div class="management-card">
                    <div class="management-icon purple">▦</div>
                    <h3>Categories</h3>
                    <p>Create and organize product categories.</p>
                    <a href="<%= request.getContextPath() %>/admin/categories">
                        Manage Categories →
                    </a>
                </div>

                <div class="management-card">
                    <div class="management-icon cyan">▣</div>
                    <h3>Products</h3>
                    <p>Add, update and manage store products.</p>
                    <a href="<%= request.getContextPath() %>/admin/products">
                        Manage Products →
                    </a>
                </div>

                <div class="management-card">
                    <div class="management-icon orange">♧</div>
                    <h3>Delivery Partners</h3>
                    <p>Manage delivery partner information.</p>
                    <a href="<%= request.getContextPath() %>/admin/delivery-partners">
                        Manage Partners →
                    </a>
                </div>

                <div class="management-card">
                    <div class="management-icon green">♙</div>
                    <h3>Customers</h3>
                    <p>View and manage customer information.</p>
                    <a href="<%= request.getContextPath() %>/admin/customers">
                        Manage Customers →
                    </a>
                </div>

                <div class="management-card">
                    <div class="management-icon orange">▤</div>
                    <h3>Orders</h3>
                    <p>Track and manage customer orders.</p>
                    <a href="<%= request.getContextPath() %>/admin/orders">
                        Manage Orders →
                    </a>
                </div>

                <div class="management-card">
                    <div class="management-icon purple">♧</div>
                    <h3>Manager</h3>
                    <p>Manage store management responsibilities.</p>
                    <a href="<%= request.getContextPath() %>/admin/manager">
                        Manage →
                    </a>
                </div>

            </div>

        </section>


        <!-- Recent Activity -->
        <section class="activity-section">

            <div class="section-heading">
                <h2>Recent Activity</h2>
                <span>Latest store updates</span>
            </div>

            <div class="activity-box">
                <div class="empty-icon">▤</div>
                <h3>No recent activity available</h3>
                <p>Store activities will appear here when data is connected.</p>
            </div>

        </section>

        <footer class="dashboard-footer">
            © 2026 Store Admin Dashboard. All rights reserved.
        </footer>

    </main>

</div>

</body>
</html>
