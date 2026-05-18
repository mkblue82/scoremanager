<%-- 作成：大島 --%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:import url="/common/base.jsp">
    <c:param name="title">
        クラス一覧
    </c:param>

    <c:param name="scripts"></c:param>

    <c:param name="content">
        <section class="me-4">
            <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">クラス管理</h2>
        </section>

        <div class="container mt-4">
            <div class="mb-3 d-flex justify-content-end">
                <a href="classNum_create.jsp" class="nav-item px-5">新規登録</a>
            </div>

            <table class="table only-horizontal-border">
                <thead>
                    <tr class="border-bottom">
                        <th>クラス名</th>
                        <th></th>
                        <th></th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty classList}">
                            <c:forEach var="className" items="${classList}">
                                <tr class="border-bottom">
                                    <td>${className}</td>
                                    <td>
                                        <a href="ClassNumUpdate.action?class_num=${className}">変更</a>
                                    </td>
                                    <td>
                                        <a href="ClassNumDelete.action?class_num=${className}">削除</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="3">クラスが登録されていません。</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </c:param>
</c:import>
