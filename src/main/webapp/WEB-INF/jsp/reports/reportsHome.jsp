<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Reports" activeMenu="reports">

    <h2 class="mb-4"><i class="fas fa-chart-bar"></i> Reports</h2>

    <div class="row g-3">
        <div class="col-md-4">
            <a href="${pageContext.request.contextPath}/reports/issued-books" class="text-decoration-none">
                <div class="card h-100"><div class="card-body text-center py-4">
                    <i class="fas fa-book fa-2x text-primary mb-3"></i>
                    <h5 class="text-dark">Issued Books</h5>
                    <p class="text-muted mb-0">All books currently on loan</p>
                </div></div>
            </a>
        </div>
        <div class="col-md-4">
            <a href="${pageContext.request.contextPath}/reports/available-books" class="text-decoration-none">
                <div class="card h-100"><div class="card-body text-center py-4">
                    <i class="fas fa-check-circle fa-2x text-success mb-3"></i>
                    <h5 class="text-dark">Available Books</h5>
                    <p class="text-muted mb-0">Books ready to be issued</p>
                </div></div>
            </a>
        </div>
        <div class="col-md-4">
            <a href="${pageContext.request.contextPath}/reports/overdue-books" class="text-decoration-none">
                <div class="card h-100"><div class="card-body text-center py-4">
                    <i class="fas fa-exclamation-triangle fa-2x text-danger mb-3"></i>
                    <h5 class="text-dark">Overdue Books</h5>
                    <p class="text-muted mb-0">Loans past their due date</p>
                </div></div>
            </a>
        </div>
        <div class="col-md-4">
            <a href="${pageContext.request.contextPath}/reports/books-by-category" class="text-decoration-none">
                <div class="card h-100"><div class="card-body text-center py-4">
                    <i class="fas fa-tags fa-2x text-info mb-3"></i>
                    <h5 class="text-dark">Books by Category</h5>
                    <p class="text-muted mb-0">Catalog distribution by category</p>
                </div></div>
            </a>
        </div>
        <div class="col-md-4">
            <a href="${pageContext.request.contextPath}/members" class="text-decoration-none">
                <div class="card h-100"><div class="card-body text-center py-4">
                    <i class="fas fa-user-clock fa-2x text-secondary mb-3"></i>
                    <h5 class="text-dark">Member History</h5>
                    <p class="text-muted mb-0">Open a member's profile to view their loan history</p>
                </div></div>
            </a>
        </div>
    </div>
</t:layout>
