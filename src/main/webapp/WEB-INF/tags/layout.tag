<%@ tag body-content="scriptless" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ attribute name="pageTitle" required="true" rtexprvalue="true" %>
<%@ attribute name="activeMenu" required="false" rtexprvalue="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} | Library Management System</title>
    <link rel="icon" href="${pageContext.request.contextPath}/resources/images/favicon.png"/>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/resources/css/lms.css" rel="stylesheet">
</head>
<body>

<c:if test="${not empty currentLibrarian}">
<nav class="navbar navbar-expand-lg navbar-dark lms-navbar fixed-top">
    <div class="container-fluid">
        <button class="btn btn-link text-white d-lg-none" id="sidebarToggle"><i class="fas fa-bars"></i></button>
        <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">
            <i class="fas fa-book-reader"></i> Library Management System
        </a>
        <div class="ms-auto d-flex align-items-center">
            <span class="text-white me-3 d-none d-md-inline">
                <i class="fas fa-user-circle"></i> ${currentLibrarian.fullName} (${currentLibrarian.role})
            </span>
            <a class="btn btn-outline-light btn-sm" href="${pageContext.request.contextPath}/logout">
                <i class="fas fa-sign-out-alt"></i> Logout
            </a>
        </div>
    </div>
</nav>

<div class="lms-sidebar" id="sidebar">
    <ul class="nav flex-column">
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'dashboard' ? 'active' : ''}" href="${pageContext.request.contextPath}/dashboard">
                <i class="fas fa-chart-line"></i> Dashboard
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'books' ? 'active' : ''}" href="${pageContext.request.contextPath}/books">
                <i class="fas fa-book"></i> Books
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'categories' ? 'active' : ''}" href="${pageContext.request.contextPath}/categories">
                <i class="fas fa-tags"></i> Categories
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'members' ? 'active' : ''}" href="${pageContext.request.contextPath}/members">
                <i class="fas fa-users"></i> Members
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'issues' ? 'active' : ''}" href="${pageContext.request.contextPath}/issues">
                <i class="fas fa-exchange-alt"></i> Book Issues
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'reports' ? 'active' : ''}" href="${pageContext.request.contextPath}/reports">
                <i class="fas fa-chart-bar"></i> Reports
            </a>
        </li>
        <c:if test="${currentLibrarian.role == 'ADMIN'}">
        <li class="nav-item">
            <a class="nav-link ${activeMenu == 'librarians' ? 'active' : ''}" href="${pageContext.request.contextPath}/librarians">
                <i class="fas fa-user-tie"></i> Librarians
            </a>
        </li>
        </c:if>
    </ul>
</div>
</c:if>

<div class="${not empty currentLibrarian ? 'lms-content' : 'lms-content-full'}">
    <div class="container-fluid py-4">
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle"></i> ${successMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i> ${errorMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <jsp:doBody/>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/4.4.1/chart.umd.min.js"></script>
<script src="${pageContext.request.contextPath}/resources/js/lms.js"></script>
</body>
</html>
