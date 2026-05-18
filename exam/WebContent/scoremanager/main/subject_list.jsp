<%-- 作成：田元 --%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:import url="/common/base.jsp">
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts"></c:param>

	<c:param name="content">
	<section class="me-4">
			<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">科目管理</h2>



	<div class="container mt-4">
    <div class="mb-3 d-flex justify-content-end">
    <a href="subject_create.jsp" class="nav-item px-2">新規登録</a>
</div>


    <table class="table only-horizontal-border">
        <thead>
            <tr class="border-bottom">
                <th>科目コード</th>
                <th>科目名</th>
                <th></th>
                <th></th>
            </tr>
        </thead>
        <tbody>
            <c:choose>
                <c:when test="${not empty subjectList}">
                    <c:forEach var="subject" items="${subjectList}">
                        <tr class="border-bottom">
                            <td>${subject.cd}</td>
                            <td>${subject.name}</td>
                            <td>
                                <a href="SubjectUpdate.action?cd=${subject.cd}">変更</a></td>
                            <td>
                                <a href="SubjectDelete.action?cd=${subject.cd}">削除</a></td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="3">科目が登録されていません。</td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>
</section>

</c:param>
</c:import>
