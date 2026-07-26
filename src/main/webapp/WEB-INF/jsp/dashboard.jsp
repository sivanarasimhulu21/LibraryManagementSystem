<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Dashboard" activeMenu="dashboard">

    <h2 class="mb-4"><i class="fas fa-chart-line"></i> Dashboard</h2>

    <div class="row g-3 mb-4">
        <div class="col-md-4 col-lg-2">
            <div class="card stat-card border-primary">
                <div class="card-body">
                    <i class="fas fa-book fa-2x text-primary"></i>
                    <h3 class="mt-2 mb-0">${totalBooks}</h3>
                    <p class="text-muted mb-0">Total Books</p>
                </div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="card stat-card border-success">
                <div class="card-body">
                    <i class="fas fa-check-circle fa-2x text-success"></i>
                    <h3 class="mt-2 mb-0">${availableBooks}</h3>
                    <p class="text-muted mb-0">Available Copies</p>
                </div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="card stat-card border-warning">
                <div class="card-body">
                    <i class="fas fa-exchange-alt fa-2x text-warning"></i>
                    <h3 class="mt-2 mb-0">${issuedBooks}</h3>
                    <p class="text-muted mb-0">Issued Books</p>
                </div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="card stat-card border-info">
                <div class="card-body">
                    <i class="fas fa-users fa-2x text-info"></i>
                    <h3 class="mt-2 mb-0">${totalMembers}</h3>
                    <p class="text-muted mb-0">Members</p>
                </div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="card stat-card border-secondary">
                <div class="card-body">
                    <i class="fas fa-tags fa-2x text-secondary"></i>
                    <h3 class="mt-2 mb-0">${totalCategories}</h3>
                    <p class="text-muted mb-0">Categories</p>
                </div>
            </div>
        </div>
        <div class="col-md-4 col-lg-2">
            <div class="card stat-card border-danger">
                <div class="card-body">
                    <i class="fas fa-clock fa-2x text-danger"></i>
                    <h3 class="mt-2 mb-0">${overdueBooks}</h3>
                    <p class="text-muted mb-0">Overdue Books</p>
                </div>
            </div>
        </div>
    </div>

    <div class="row g-3 mb-4">
        <div class="col-lg-6">
            <div class="card h-100">
                <div class="card-header"><i class="fas fa-chart-pie"></i> Books by Category</div>
                <div class="card-body"><canvas id="categoryChart" height="220"></canvas></div>
            </div>
        </div>
        <div class="col-lg-6">
            <div class="card h-100">
                <div class="card-header"><i class="fas fa-chart-bar"></i> Library Snapshot</div>
                <div class="card-body"><canvas id="snapshotChart" height="220"></canvas></div>
            </div>
        </div>
    </div>

    <div class="row g-3">
        <div class="col-lg-7">
            <div class="card">
                <div class="card-header"><i class="fas fa-history"></i> Recent Issues</div>
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead><tr><th>Book</th><th>Member</th><th>Issue Date</th><th>Due Date</th><th>Status</th></tr></thead>
                        <tbody>
                        <c:forEach items="${recentIssues}" var="issue">
                            <tr>
                                <td>${issue.book.title}</td>
                                <td>${issue.member.fullName}</td>
                                <td><fmt:formatDate value="${issue.issueDate}" pattern="dd-MMM-yyyy"/></td>
                                <td><fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/></td>
                                <td><span class="badge bg-${issue.status == 'ISSUED' ? 'primary' : issue.status == 'OVERDUE' ? 'danger' : 'success'}">${issue.status}</span></td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty recentIssues}">
                            <tr><td colspan="5" class="text-center text-muted py-3">No issue activity yet</td></tr>
                        </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        <div class="col-lg-5">
            <div class="card">
                <div class="card-header text-danger"><i class="fas fa-exclamation-triangle"></i> Overdue Books</div>
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead><tr><th>Book</th><th>Member</th><th>Due Date</th></tr></thead>
                        <tbody>
                        <c:forEach items="${overdueIssues}" var="issue">
                            <tr>
                                <td>${issue.book.title}</td>
                                <td>${issue.member.fullName}</td>
                                <td class="text-danger"><fmt:formatDate value="${issue.dueDate}" pattern="dd-MMM-yyyy"/></td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty overdueIssues}">
                            <tr><td colspan="3" class="text-center text-muted py-3">No overdue books</td></tr>
                        </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <script>
        const categoryLabels = [
            <c:forEach items="${booksByCategoryLabels}" var="label">"${label}",</c:forEach>
        ];
        const categoryValues = [
            <c:forEach items="${booksByCategoryValues}" var="value">${value},</c:forEach>
        ];
        new Chart(document.getElementById('categoryChart'), {
            type: 'doughnut',
            data: { labels: categoryLabels,
                datasets: [{ data: categoryValues, backgroundColor: ['#4e73df','#1cc88a','#36b9cc','#f6c23e','#e74a3b','#858796','#20c997','#6f42c1'] }] }
        });
        new Chart(document.getElementById('snapshotChart'), {
            type: 'bar',
            data: {
                labels: ['Total Books', 'Available', 'Issued', 'Members', 'Overdue'],
                datasets: [{ label: 'Count', data: [${totalBooks}, ${availableBooks}, ${issuedBooks}, ${totalMembers}, ${overdueBooks}],
                    backgroundColor: '#4e73df' }]
            },
            options: { plugins: { legend: { display: false } } }
        });
    </script>
</t:layout>
