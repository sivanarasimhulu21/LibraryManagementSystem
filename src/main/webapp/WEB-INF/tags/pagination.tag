<%@ tag body-content="empty" trimDirectiveWhitespaces="true" %>
<%@ attribute name="page" required="true" type="org.springframework.data.domain.Page" rtexprvalue="true" %>
<%@ attribute name="baseUrl" required="true" rtexprvalue="true" %>
<c:if test="${page.totalPages > 1}">
<nav aria-label="Page navigation">
    <ul class="pagination justify-content-center">
        <li class="page-item ${page.first ? 'disabled' : ''}">
            <a class="page-link" href="${baseUrl}&page=${page.number - 1}">Previous</a>
        </li>
        <c:forEach begin="0" end="${page.totalPages - 1}" var="i">
            <li class="page-item ${i == page.number ? 'active' : ''}">
                <a class="page-link" href="${baseUrl}&page=${i}">${i + 1}</a>
            </li>
        </c:forEach>
        <li class="page-item ${page.last ? 'disabled' : ''}">
            <a class="page-link" href="${baseUrl}&page=${page.number + 1}">Next</a>
        </li>
    </ul>
</nav>
</c:if>
