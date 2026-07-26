<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="${category.id == null ? 'Add Category' : 'Edit Category'}" activeMenu="categories">
    <h2 class="mb-4"><i class="fas fa-tags"></i> ${category.id == null ? 'Add New Category' : 'Edit Category'}</h2>
    <c:choose>
        <c:when test="${category.id == null}"><c:set var="formAction" value="${pageContext.request.contextPath}/categories/new"/></c:when>
        <c:otherwise><c:set var="formAction" value="${pageContext.request.contextPath}/categories/${category.id}/edit"/></c:otherwise>
    </c:choose>
    <div class="card"><div class="card-body">
        <form:form modelAttribute="category" method="post" action="${formAction}">
            <div class="mb-3">
                <label class="form-label">Category Name *</label>
                <form:input path="name" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="name" cssClass="invalid-feedback d-block"/>
            </div>
            <div class="mb-3">
                <label class="form-label">Description</label>
                <form:textarea path="description" rows="3" cssClass="form-control"/>
            </div>
            <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save Category</button>
            <a href="${pageContext.request.contextPath}/categories" class="btn btn-secondary">Cancel</a>
        </form:form>
    </div></div>
</t:layout>
