<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Overdue Books Report" activeMenu="reports">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-exclamation-triangle"></i> Overdue Books Report</h2>
        <a href="${pageContext.request.contextPath}/reports" class="btn btn-outline-secondary btn-sm">Back to Reports</a>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead><tr><th>Book</th><th>Member</th><th>Due Date</th><th>Days Overdue</th><th>Estimated Fine</th><th>Actions</th></tr></thead>
                <tbody>
                <c:forEach items="${issues}" var="issue">
                    <tr>
                        <td>${issue.book.title}</td>
                        <td><a href="${pageContext.request.contextPath}/members/${issue.member.id}">${issue.member.fullName}</a></td>
                        <td class="text-danger"><fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><span class="badge bg-danger">${issue.overdueDays} day(s)</span></td>
                        <td>$${issue.calculateFine()}</td>
                        <td>
                            <form method="post" action="${pageContext.request.contextPath}/issues/${issue.id}/return" class="d-inline">
                                <button type="submit" class="btn btn-sm btn-outline-success">Return</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty issues}">
                    <tr><td colspan="6" class="text-center text-muted py-4">No overdue books &#127881;</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
