<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="${member.id == null ? 'Add Member' : 'Edit Member'}" activeMenu="members">
    <h2 class="mb-4"><i class="fas fa-users"></i> ${member.id == null ? 'Add New Member' : 'Edit Member'}</h2>

    <c:choose>
        <c:when test="${member.id == null}"><c:set var="formAction" value="${pageContext.request.contextPath}/members/new"/></c:when>
        <c:otherwise><c:set var="formAction" value="${pageContext.request.contextPath}/members/${member.id}/edit"/></c:otherwise>
    </c:choose>

    <div class="card"><div class="card-body">
        <form:form modelAttribute="member" method="post" action="${formAction}" cssClass="needs-validation" novalidate="true">
            <div class="row g-3">
                <div class="col-md-6">
                    <label class="form-label">First Name *</label>
                    <form:input path="firstName" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    <form:errors path="firstName" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Last Name *</label>
                    <form:input path="lastName" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    <form:errors path="lastName" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Email *</label>
                    <form:input path="email" type="email" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    <form:errors path="email" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Phone *</label>
                    <form:input path="phone" cssClass="form-control" cssErrorClass="form-control is-invalid" placeholder="10-digit number"/>
                    <form:errors path="phone" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-12">
                    <label class="form-label">Address *</label>
                    <form:textarea path="address" rows="2" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    <form:errors path="address" cssClass="invalid-feedback d-block"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Registration Date</label>
                    <form:input path="registrationDate" type="date" cssClass="form-control"/>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Membership Status</label>
                    <form:select path="membershipStatus" cssClass="form-select">
                        <form:option value="ACTIVE" label="Active"/>
                        <form:option value="INACTIVE" label="Inactive"/>
                        <form:option value="SUSPENDED" label="Suspended"/>
                    </form:select>
                </div>
            </div>
            <div class="mt-4">
                <button type="submit" class="btn btn-primary"><i class="fas fa-save"></i> Save Member</button>
                <a href="${pageContext.request.contextPath}/members" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div></div>
</t:layout>
