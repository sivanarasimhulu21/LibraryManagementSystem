<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="${librarian.id == null ? 'Add Librarian' : 'Edit Librarian'}" activeMenu="librarians">
    <h2 class="mb-4"><i class="fas fa-user-tie"></i> ${librarian.id == null ? 'Add New Librarian' : 'Edit Librarian'}</h2>
    <c:choose>
        <c:when test="${librarian.id == null}"><c:set var="formAction" value="${pageContext.request.contextPath}/librarians/new"/></c:when>
        <c:otherwise><c:set var="formAction" value="${pageContext.request.contextPath}/librarians/${librarian.id}/edit"/></c:otherwise>
    </c:choose>
    <div class="card"><div class="card-body">
        <form:form modelAttribute="librarian" method="post" action="${formAction}">
            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label">Full Name *</label>
                    <form:input path="fullName" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    <form:errors path="fullName" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Username *</label>
                    <form:input path="username" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    <form:errors path="username" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Password ${librarian.id != null ? '(leave blank to keep current password)' : '*'}</label>
                    <form:password path="password" cssClass="form-control" cssErrorClass="form-control is-invalid" showPassword="false"/>
                    <form:errors path="password" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Role</label>
                    <form:select path="role" cssClass="form-select">
                        <form:option value="ADMIN" label="Admin"/>
                        <form:option value="LIBRARIAN" label="Librarian"/>
                    </form:select>
                </div>
                <div class="col-md-6 form-check mt-4">
                    <form:checkbox path="enabled" cssClass="form-check-input" id="enabled"/>
                    <label class="form-check-label" for="enabled">Account Enabled</label>
                </div>
            </div>
            <div class="mt-4">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save Librarian</button>
                <a href="${pageContext.request.contextPath}/librarians" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div></div>
</t:layout>
