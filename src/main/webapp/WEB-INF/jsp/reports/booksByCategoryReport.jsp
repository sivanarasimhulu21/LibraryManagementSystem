<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Books by Category Report" activeMenu="reports">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-tags"></i> Books by Category</h2>
        <a href="${pageContext.request.contextPath}/reports" class="btn btn-outline-secondary btn-sm">Back to Reports</a>
    </div>

    <div class="row g-3 mb-4">
        <div class="col-lg-8">
            <div class="card">
                <div class="card-body"><canvas id="categoryReportChart" height="120"></canvas></div>
            </div>
        </div>
    </div>

    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0">
                <thead><tr><th>Category</th><th>Description</th><th>Number of Titles</th></tr></thead>
                <tbody>
                <c:forEach items="${counts}" var="entry">
                    <tr>
                        <td>${entry.key.name}</td>
                        <td>${entry.key.description}</td>
                        <td>${entry.value}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty counts}">
                    <tr><td colspan="3" class="text-center text-muted py-4">No categories defined</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <script>
        const catLabels = [<c:forEach items="${counts}" var="entry">"${entry.key.name}",</c:forEach>];
        const catValues = [<c:forEach items="${counts}" var="entry">${entry.value},</c:forEach>];
        renderLmsChart('categoryReportChart', 'bar', catLabels, catValues, 'Titles per Category');
    </script>
</t:layout>
