<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="${book.title}" activeMenu="books">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-book"></i> ${book.title}</h2>
        <div>
            <a href="${pageContext.request.contextPath}/books/${book.id}/edit" class="btn btn-primary"><i class="fas fa-edit"></i> Edit</a>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Back</a>
        </div>
    </div>

    <div class="card">
        <div class="card-body">
            <div class="row">
                <div class="col-md-3 text-center">
                    <c:choose>
                        <c:when test="${not empty book.imagePath}">
                            <img src="${pageContext.request.contextPath}/uploads/${book.imagePath}" class="img-fluid rounded" alt="${book.title}"/>
                        </c:when>
                        <c:otherwise>
                            <i class="fas fa-book fa-5x text-muted"></i>
                        </c:otherwise>
                    </c:choose>
                </div>
                <div class="col-md-9">
                    <table class="table table-borderless">
                        <tr><th style="width: 200px;">Author</th><td>${book.author}</td></tr>
                        <tr><th>ISBN</th><td>${book.isbn}</td></tr>
                        <tr><th>Publisher</th><td>${book.publisher}</td></tr>
                        <tr><th>Category</th><td>${book.category.name}</td></tr>
                        <tr><th>Edition</th><td>${book.edition}</td></tr>
                        <tr><th>Rack Number</th><td>${book.rackNumber}</td></tr>
                        <tr><th>Quantity</th><td>${book.quantity}</td></tr>
                        <tr><th>Available Copies</th><td>${book.availableCopies}</td></tr>
                        <tr><th>Status</th><td><span class="badge bg-${book.status == 'AVAILABLE' ? 'success' : 'warning'}">${book.status}</span></td></tr>
                    </table>
                </div>
            </div>
        </div>
    </div>
</t:layout>
