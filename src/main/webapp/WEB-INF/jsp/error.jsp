<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error | Library Management System</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex align-items-center justify-content-center vh-100 bg-light">
<div class="text-center">
    <h1 class="display-1 text-danger"><i class="fas fa-exclamation-triangle"></i> Oops!</h1>
    <p class="lead">Something went wrong while processing your request.</p>
    <c:if test="${not empty exception}">
        <div class="alert alert-danger d-inline-block text-start" style="max-width: 600px;">
            ${exception.message}
        </div>
    </c:if>
    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">Return to Dashboard</a>
    </div>
</div>
</body>
</html>
