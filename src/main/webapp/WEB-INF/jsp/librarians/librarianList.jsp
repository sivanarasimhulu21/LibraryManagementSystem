<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Librarians" activeMenu="librarians">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-user-tie"></i> Librarians</h2>
        <a href="${pageContext.request.contextPath}/librarians/new" class="btn btn-primary"><i class="fas fa-plus"></i> Add Librarian</a>
    </div>
    <div class="card">
        <div class="table-responsive">
            <table class="table table-hover mb-0 align-middle">
                <thead><tr><th>#</th><th>Full Name</th><th>Username</th><th>Role</th><th>Enabled</th><th>Actions</th></tr></thead>
                <tbody>
                <c:forEach items="${librarians}" var="librarian" varStatus="loop">
                    <tr>
                        <td>${loop.index + 1}</td>
                        <td>${librarian.fullName}</td>
                        <td>${librarian.username}</td>
                        <td><span class="badge bg-${librarian.role == 'ADMIN' ? 'danger' : 'info'}">${librarian.role}</span></td>
                        <td>${librarian.enabled ? 'Yes' : 'No'}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/librarians/${librarian.id}/edit" class="btn btn-sm btn-outline-primary"><i class="fas fa-edit"></i></a>
                            <button class="btn btn-sm btn-outline-danger" data-bs-toggle="modal" data-bs-target="#delModal${librarian.id}"><i class="fas fa-trash"></i></button>
                            <div class="modal fade" id="delModal${librarian.id}" tabindex="-1">
                                <div class="modal-dialog"><div class="modal-content">
                                    <div class="modal-header"><h5 class="modal-title">Confirm Delete</h5><button class="btn-close" data-bs-dismiss="modal"></button></div>
                                    <div class="modal-body">Delete librarian "${librarian.username}"?</div>
                                    <div class="modal-footer">
                                        <button class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                        <form method="post" action="${pageContext.request.contextPath}/librarians/${librarian.id}/delete">
                                            <button type="submit" class="btn btn-danger">Delete</button>
                                        </form>
                                    </div>
                                </div></div>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>
