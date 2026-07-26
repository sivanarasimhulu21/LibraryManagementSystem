<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Book Issues" activeMenu="issues">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-exchange-alt"></i> Book Issues</h2>
        <a href="${pageContext.request.contextPath}/issues/new" class="btn btn-primary"><i class="fas fa-plus"></i> Issue a Book</a>
    </div>

    <div class="card mb-3">
        <div class="card-body">
            <form method="get" action="${pageContext.request.contextPath}/issues" class="row g-2">
                <div class="col-md-5">
                    <input type="text" class="form-control" name="keyword" placeholder="Search by book title or member name" value="${keyword}">
                </div>
                <div class="col-md-4">
                    <select class="form-select" name="status">
                        <option value="">All Statuses</option>
                        <option value="ISSUED" ${status == 'ISSUED' ? 'selected' : ''}>Issued</option>
                        <option value="RETURNED" ${status == 'RETURNED' ? 'selected' : ''}>Returned</option>
                        <option value="OVERDUE" ${status == 'OVERDUE' ? 'selected' : ''}>Overdue</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <button type="submit" class="btn btn-outline-primary w-100"><i class="fas fa-search"></i> Search</button>
                </div>
            </form>
        </div>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
                <thead>
                <tr>
                    <th>#</th>
                    <th>Book</th>
                    <th>Member</th>
                    <th>Issue Date</th>
                    <th>Due Date</th>
                    <th>Return Date</th>
                    <th>Fine</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${issues.content}" var="issue" varStatus="loop">
                    <tr>
                        <td>${issues.number * issues.size + loop.index + 1}</td>
                        <td>${issue.book.title}</td>
                        <td><a href="${pageContext.request.contextPath}/members/${issue.member.id}">${issue.member.fullName}</a></td>
                        <td><fmt:formatDate value="${issue.issueDate}" pattern="dd-MMM-yyyy"/></td>
                        <td>
                            <fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/>
                            <c:if test="${issue.status != 'RETURNED' && issue.overdueDays > 0}">
                                <span class="badge bg-danger ms-1">${issue.overdueDays}d late</span>
                            </c:if>
                        </td>
                        <td><c:if test="${not empty issue.returnDate}"><fmt:formatDate value="${issue.returnDate}" pattern="dd-MMM-yyyy"/></c:if></td>
                        <td><c:if test="${issue.fineAmount > 0}">$${issue.fineAmount}</c:if></td>
                        <td><span class="badge badge-status-${issue.status}">${issue.status}</span></td>
                        <td class="text-nowrap">
                            <c:if test="${issue.status != 'RETURNED'}">
                                <form method="post" action="${pageContext.request.contextPath}/issues/${issue.id}/return" class="d-inline">
                                    <button type="submit" class="btn btn-sm btn-outline-success" title="Return"><i class="fas fa-undo"></i></button>
                                </form>
                                <form method="post" action="${pageContext.request.contextPath}/issues/${issue.id}/renew" class="d-inline">
                                    <button type="submit" class="btn btn-sm btn-outline-primary" title="Renew"><i class="fas fa-redo"></i></button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty issues.content}">
                    <tr><td colspan="9" class="text-center text-muted py-4">No issue records found</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <div class="mt-3">
        <t:pagination page="${issues}" baseUrl="?keyword=${keyword}&status=${status}"/>
    </div>
</t:layout>
