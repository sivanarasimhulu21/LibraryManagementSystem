<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="${member.fullName}" activeMenu="members">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-user"></i> ${member.fullName}</h2>
        <div>
            <a href="${pageContext.request.contextPath}/members/${member.id}/edit" class="btn btn-primary"><i class="fas fa-edit"></i> Edit</a>
            <a href="${pageContext.request.contextPath}/members" class="btn btn-secondary">Back</a>
        </div>
    </div>

    <div class="card mb-3"><div class="card-body">
        <table class="table table-borderless mb-0">
            <tr><th style="width:200px;">Email</th><td>${member.email}</td></tr>
            <tr><th>Phone</th><td>${member.phone}</td></tr>
            <tr><th>Address</th><td>${member.address}</td></tr>
            <tr><th>Registration Date</th><td><fmt:formatDate value="${member.registrationDate}" pattern="dd-MMM-yyyy"/></td></tr>
            <tr><th>Status</th><td><span class="badge bg-${member.membershipStatus == 'ACTIVE' ? 'success' : 'secondary'}">${member.membershipStatus}</span></td></tr>
        </table>
    </div></div>

    <div class="card">
        <div class="card-header"><i class="fas fa-history"></i> Issue History</div>
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead><tr><th>Book</th><th>Issue Date</th><th>Due Date</th><th>Return Date</th><th>Fine</th><th>Status</th></tr></thead>
                <tbody>
                <c:forEach items="${issueHistory}" var="issue">
                    <tr>
                        <td>${issue.book.title}</td>
                        <td><fmt:formatDate value="${issue.issueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><c:if test="${not empty issue.returnDate}"><fmt:formatDate value="${issue.returnDate}" pattern="dd-MMM-yyyy"/></c:if></td>
                        <td>$${issue.fineAmount}</td>
                        <td><span class="badge bg-${issue.status == 'ISSUED' ? 'primary' : issue.status == 'OVERDUE' ? 'danger' : 'success'}">${issue.status}</span></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty issueHistory}"><tr><td colspan="6" class="text-center text-muted py-3">No issue history</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
