<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="t" %>
<t:layout pageTitle="Issue a Book" activeMenu="issues">

    <h2 class="mb-4"><i class="fas fa-book-medical"></i> Issue a Book</h2>

    <div class="card" style="max-width: 640px;">
        <div class="card-body">
            <form method="post" action="${pageContext.request.contextPath}/issues/new" class="needs-validation" novalidate>
                <div class="mb-3">
                    <label class="form-label" for="bookId">Book</label>
                    <select class="form-select" id="bookId" name="bookId" required>
                        <option value="">-- Select a book --</option>
                        <c:forEach items="${books}" var="book">
                            <option value="${book.id}" ${!book.issuable ? 'disabled' : ''}>
                                ${book.title} (${book.availableCopies} available)
                            </option>
                        </c:forEach>
                    </select>
                    <div class="invalid-feedback">Please select a book with available copies.</div>
                </div>
                <div class="mb-4">
                    <label class="form-label" for="memberId">Member</label>
                    <select class="form-select" id="memberId" name="memberId" required>
                        <option value="">-- Select a member --</option>
                        <c:forEach items="${members}" var="member">
                            <option value="${member.id}" ${member.membershipStatus != 'ACTIVE' ? 'disabled' : ''}>
                                ${member.fullName} (${member.membershipStatus})
                            </option>
                        </c:forEach>
                    </select>
                    <div class="invalid-feedback">Please select an active member.</div>
                </div>
                <button type="submit" class="btn btn-primary"><i class="fas fa-check"></i> Issue Book</button>
                <a href="${pageContext.request.contextPath}/issues" class="btn btn-outline-secondary">Cancel</a>
            </form>
        </div>
    </div>
</t:layout>
