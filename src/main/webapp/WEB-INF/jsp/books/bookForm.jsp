<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="${book.id == null ? 'Add Book' : 'Edit Book'}" activeMenu="books">

    <h2 class="mb-4"><i class="fas fa-book"></i> ${book.id == null ? 'Add New Book' : 'Edit Book'}</h2>

    <c:if test="${not empty uploadError}">
        <div class="alert alert-danger">${uploadError}</div>
    </c:if>

    <div class="card">
        <div class="card-body">
            <c:choose>
                <c:when test="${book.id == null}"><c:set var="formAction" value="${pageContext.request.contextPath}/books/new"/></c:when>
                <c:otherwise><c:set var="formAction" value="${pageContext.request.contextPath}/books/${book.id}/edit"/></c:otherwise>
            </c:choose>
            <form:form modelAttribute="book" method="post"
                       action="${formAction}"
                       enctype="multipart/form-data" cssClass="needs-validation" novalidate="true">

                <div class="row g-3">
                    <div class="col-md-6">
                        <label class="form-label">Title *</label>
                        <form:input path="title" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="title" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Author *</label>
                        <form:input path="author" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="author" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">ISBN *</label>
                        <form:input path="isbn" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="isbn" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Publisher</label>
                        <form:input path="publisher" cssClass="form-control"/>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Category *</label>
                        <form:select path="category" cssClass="form-select" cssErrorClass="form-select is-invalid">
                            <form:option value="" label="-- Select Category --"/>
                            <form:options items="${categories}" itemValue="id" itemLabel="name"/>
                        </form:select>
                        <form:errors path="category" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Edition</label>
                        <form:input path="edition" cssClass="form-control"/>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Rack Number</label>
                        <form:input path="rackNumber" cssClass="form-control"/>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Quantity *</label>
                        <form:input path="quantity" type="number" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="quantity" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Available Copies *</label>
                        <form:input path="availableCopies" type="number" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="availableCopies" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Status</label>
                        <form:select path="status" cssClass="form-select">
                            <form:option value="AVAILABLE" label="Available"/>
                            <form:option value="UNAVAILABLE" label="Unavailable"/>
                            <form:option value="DISCONTINUED" label="Discontinued"/>
                        </form:select>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label">Book Cover Image</label>
                        <input type="file" class="form-control" name="imageFile" accept="image/*">
                        <c:if test="${not empty book.imagePath}">
                            <div class="form-text">Current image: ${book.imagePath}</div>
                        </c:if>
                    </div>
                </div>

                <div class="mt-4">
                    <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save Book</button>
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
                </div>
            </form:form>
        </div>
    </div>
</t:layout>
