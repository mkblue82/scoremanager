<%-- 作成：田元 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">
        得点管理システム
    </c:param>

    <c:param name="content">
        <section class="w-100 pb-3">
            <div id="wrap_box">
                <!-- ①タイトル表示 -->
                <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">科目情報登録</h2>

                <!-- ②成功メッセージ -->
                <div class = "alert alert-success text-center rounded-0 mb-5" role = "alert">
                    登録が完了しました
                </div>

                <!-- ③科目一覧へリンク -->
                <div class="mx-4 pt-5">
                	<a href="SubjectCreateExecute.action">戻る</a>
                    &nbsp;&nbsp;<a href="SubjectList.action" class="ms-5">科目一覧</a>
                </div>
            </div>
        </section>
    </c:param>
</c:import>