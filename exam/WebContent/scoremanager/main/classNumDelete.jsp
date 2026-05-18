<%-- 作成：大島 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="content">
        <section class="w-100 pb-3">
            <form action="ClassNumDeleteExecute.action" method="post">
                <div id="wrap_box">
                    <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">クラス情報削除</h2>

                    <c:if test="${errors != null && errors.size() > 0}">
                        <div class="text-danger px-4">
                            <ul>
                                <c:forEach var="error" items="${errors}">
                                    <li>${error}</li>
                                </c:forEach>
                            </ul>
                        </div>
                    </c:if>

                    <p class="pt-3 px-4">
                        「${classNum.class_num}」を削除してもよろしいですか？
                    </p>
                    <input type="hidden" name="class_num" value="${classNum.class_num}" />
                    <input type="submit" class="btn btn-danger mb-5 mx-3" value="削除" />
                    <div class="mt-5 px-4">
                        <a href="ClassNumList.action">戻る</a>
                    </div>
                </div>
            </form>
        </section>
    </c:param>
</c:import>
