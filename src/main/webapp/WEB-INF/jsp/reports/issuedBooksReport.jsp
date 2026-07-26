<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Issued Books Report" activeMenu="reports">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-book"></i> Issued Books Report</h2>
        <a href="${pageContext.request.contextPath}/reports" class="btn btn-outline-secondary btn-sm">Back to Reports</a>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead><tr><th>Book</th><th>Member</th><th>Issue Date</th><th>Due Date</th><th>Status</th></tr></thead>
                <tbody>
                <c:forEach items="${issues}" var="issue">
                    <tr>
                        <td>${issue.book.title}</td>
                        <td>${issue.member.fullName}</td>
                        <td><fmt:formatDate value="${issue.issueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><span class="badge badge-status-${issue.status}">${issue.status}</span></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty issues}">
                    <tr><td colspan="5" class="text-center text-muted py-4">No books are currently issued</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
