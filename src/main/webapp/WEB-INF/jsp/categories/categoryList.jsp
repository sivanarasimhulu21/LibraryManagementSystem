<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Categories" activeMenu="categories">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-tags"></i> Categories</h2>
        <a href="${pageContext.request.contextPath}/categories/new" class="btn btn-primary"><i class="fas fa-plus"></i> Add Category</a>
    </div>
    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
                <thead><tr><th>#</th><th>Name</th><th>Description</th><th>Actions</th></tr></thead>
                <tbody>
                <c:forEach items="${categories}" var="category" varStatus="loop">
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>${category.name}</td>
                        <td>${category.description}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/categories/${category.id}/edit" class="btn btn-sm btn-outline-primary"><i class="fas fa-edit"></i></a>
                            <button class="btn btn-sm btn-outline-danger" data-bs-toggle="modal" data-bs-target="#delModal${category.id}"><i class="fas fa-trash"></i></button>
                            <div class="modal fade" id="delModal${category.id}" tabindex="-1">
                                <div class="modal-dialog"><div class="modal-content">
                                    <div class="modal-header"><h5 class="modal-title">Confirm Delete</h5><button class="btn-close" data-bs-dismiss="modal"></button></div>
                                    <div class="modal-body">Delete category "${category.name}"? Books using this category must be reassigned first.</div>
                                    <div class="modal-footer">
                                        <button class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                        <form method="post" action="${pageContext.request.contextPath}/categories/${category.id}/delete">
                                            <button type="submit" class="btn btn-danger">Delete</button>
                                        </form>
                                    </div>
                                </div></div>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty categories}"><tr><td colspan="4" class="text-center text-muted py-4">No categories found</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
