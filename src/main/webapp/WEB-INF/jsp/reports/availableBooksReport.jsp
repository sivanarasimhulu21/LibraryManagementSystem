<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Available Books Report" activeMenu="reports">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-check-circle"></i> Available Books Report</h2>
        <a href="${pageContext.request.contextPath}/reports" class="btn btn-outline-secondary btn-sm">Back to Reports</a>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead><tr><th>Title</th><th>Author</th><th>Category</th><th>Rack #</th><th>Available/Qty</th></tr></thead>
                <tbody>
                <c:forEach items="${books}" var="book">
                    <tr>
                        <td>${book.title}</td>
                        <td>${book.author}</td>
                        <td>${book.category.name}</td>
                        <td>${book.rackNumber}</td>
                        <td>${book.availableCopies} / ${book.quantity}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty books}">
                    <tr><td colspan="5" class="text-center text-muted py-4">No books currently available</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
