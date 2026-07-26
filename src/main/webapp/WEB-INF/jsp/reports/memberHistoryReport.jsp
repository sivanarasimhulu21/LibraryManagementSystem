<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Member History Report" activeMenu="reports">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-user-clock"></i> Loan History<c:if test="${not empty member}"> — ${member.fullName}</c:if></h2>
        <a href="${pageContext.request.contextPath}/reports" class="btn btn-outline-secondary btn-sm">Back to Reports</a>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead><tr><th>Book</th><th>Issue Date</th><th>Due Date</th><th>Return Date</th><th>Fine</th><th>Status</th></tr></thead>
                <tbody>
                <c:forEach items="${history}" var="issue">
                    <tr>
                        <td>${issue.book.title}</td>
                        <td><fmt:formatDate value="${issue.issueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><c:if test="${not empty issue.returnDate}"><fmt:formatDate value="${issue.returnDate}" pattern="dd-MMM-yyyy"/></c:if></td>
                        <td><c:if test="${issue.fineAmount > 0}">$${issue.fineAmount}</c:if></td>
                        <td><span class="badge badge-status-${issue.status}">${issue.status}</span></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty history}">
                    <tr><td colspan="6" class="text-center text-muted py-4">No loan history for this member</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
