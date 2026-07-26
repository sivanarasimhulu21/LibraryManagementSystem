<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Members" activeMenu="members">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fas fa-users"></i> Members</h2>
        <a href="${pageContext.request.contextPath}/members/new" class="btn btn-primary"><i class="fas fa-plus"></i> Add Member</a>
    </div>

    <div class="card mb-3">
        <div class="card-body">
            <form method="get" action="${pageContext.request.contextPath}/members" class="row g-2">
                <div class="col-md-9">
                    <input type="text" class="form-control" name="keyword" placeholder="Search by name or email" value="${keyword}">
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
                <tr><th>#</th><th>Name</th><th>Email</th><th>Phone</th><th>Registered</th><th>Status</th><th>Actions</th></tr>
                </thead>
                <tbody>
                <c:forEach items="${members.content}" var="member" varStatus="loop">
                    <tr>
                        <td>${members.number * members.size + loop.index + 1}</td>
                        <td><a href="${pageContext.request.contextPath}/members/${member.id}">${member.fullName}</a></td>
                        <td>${member.email}</td>
                        <td>${member.phone}</td>
                        <td><fmt:formatDate value="${member.registrationDate}" pattern="dd-MMM-yyyy"/></td>
                        <td><span class="badge bg-${member.membershipStatus == 'ACTIVE' ? 'success' : member.membershipStatus == 'SUSPENDED' ? 'danger' : 'secondary'}">${member.membershipStatus}</span></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/members/${member.id}/edit" class="btn btn-sm btn-outline-primary"><i class="fas fa-edit"></i></a>
                            <button class="btn btn-sm btn-outline-danger" data-bs-toggle="modal" data-bs-target="#delModal${member.id}"><i class="fas fa-trash"></i></button>
                            <div class="modal fade" id="delModal${member.id}" tabindex="-1">
                                <div class="modal-dialog"><div class="modal-content">
                                    <div class="modal-header"><h5 class="modal-title">Confirm Delete</h5><button class="btn-close" data-bs-dismiss="modal"></button></div>
                                    <div class="modal-body">Delete member "${member.fullName}"?</div>
                                    <div class="modal-footer">
                                        <button class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                        <form method="post" action="${pageContext.request.contextPath}/members/${member.id}/delete">
                                            <button type="submit" class="btn btn-danger">Delete</button>
                                        </form>
                                    </div>
                                </div></div>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty members.content}"><tr><td colspan="7" class="text-center text-muted py-4">No members found</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </div>
    <div class="mt-3"><t:pagination page="${members}" baseUrl="?keyword=${keyword}&sortBy=${sortBy}&sortDir=${sortDir}"/></div>
</t:layout>
