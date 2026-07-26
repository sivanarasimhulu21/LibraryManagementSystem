<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Books" activeMenu="books">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-book"></i> Books</h2>
        <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary"><i class="fas fa-plus"></i> Add Book</a>
    </div>

    <div class="card mb-3">
        <div class="card-body">
            <form method="get" action="${pageContext.request.contextPath}/books" class="row g-2">
                <div class="col-md-5">
                    <input type="text" class="form-control" name="keyword" placeholder="Search by title, author, or ISBN" value="${keyword}">
                </div>
                <div class="col-md-4">
                    <select class="form-select" name="categoryId">
                        <option value="">All Categories</option>
                        <c:forEach items="${categories}" var="cat">
                            <option value="${cat.id}" ${cat.id == categoryId ? 'selected' : ''}>${cat.name}</option>
                        </c:forEach>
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
                    <th>Image</th>
                    <th><a href="?keyword=${keyword}&categoryId=${categoryId}&sortBy=title&sortDir=${sortDir == 'asc' ? 'desc' : 'asc'}" class="text-decoration-none text-dark">Title <i class="fas fa-sort"></i></a></th>
                    <th><a href="?keyword=${keyword}&categoryId=${categoryId}&sortBy=author&sortDir=${sortDir == 'asc' ? 'desc' : 'asc'}" class="text-decoration-none text-dark">Author <i class="fas fa-sort"></i></a></th>
                    <th>ISBN</th>
                    <th>Category</th>
                    <th>Available/Qty</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${books.content}" var="book" varStatus="loop">
                    <tr>
                        <td>${books.number * books.size + loop.index + 1}</td>
                        <td>
                            <c:choose>
                                <c:when test="${not empty book.imagePath}">
                                    <img src="${pageContext.request.contextPath}/uploads/${book.imagePath}" class="book-thumb" alt="${book.title}"/>
                                </c:when>
                                <c:otherwise><i class="fas fa-book fa-2x text-muted"></i></c:otherwise>
                            </c:choose>
                        </td>
                        <td><a href="${pageContext.request.contextPath}/books/${book.id}">${book.title}</a></td>
                        <td>${book.author}</td>
                        <td>${book.isbn}</td>
                        <td>${book.category.name}</td>
                        <td>${book.availableCopies} / ${book.quantity}</td>
                        <td>
                            <span class="badge bg-${book.status == 'AVAILABLE' ? 'success' : book.status == 'UNAVAILABLE' ? 'warning' : 'secondary'}">${book.status}</span>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/books/${book.id}/edit" class="btn btn-sm btn-outline-primary"><i class="fas fa-edit"></i></a>
                            <button class="btn btn-sm btn-outline-danger" data-bs-toggle="modal" data-bs-target="#deleteModal${book.id}"><i class="fas fa-trash"></i></button>

                            <div class="modal fade" id="deleteModal${book.id}" tabindex="-1">
                                <div class="modal-dialog">
                                    <div class="modal-content">
                                        <div class="modal-header"><h5 class="modal-title">Confirm Delete</h5>
                                            <button type="button" class="btn-close" data-bs-dismiss="modal"></button></div>
                                        <div class="modal-body">Are you sure you want to delete "${book.title}"?</div>
                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                            <form method="post" action="${pageContext.request.contextPath}/books/${book.id}/delete">
                                                <button type="submit" class="btn btn-danger">Delete</button>
                                            </form>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty books.content}">
                    <tr><td colspan="9" class="text-center text-muted py-4">No books found</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <div class="mt-3">
        <t:pagination page="${books}" baseUrl="?keyword=${keyword}&categoryId=${categoryId}&sortBy=${sortBy}&sortDir=${sortDir}"/>
    </div>
</t:layout>
