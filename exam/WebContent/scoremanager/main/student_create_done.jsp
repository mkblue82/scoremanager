<%-- 作成：諸星/上原 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
  <c:param name="title">学生情報登録</c:param>
  <c:param name="scripts"></c:param>
  <c:param name="content">
    <!-- タイトル -->
    <section class="me-4">
        <h2 class="h3 mb-3 fw-bold bg-light text-dark py-2 px-4">学生情報登録</h2>
      <!-- 完了 -->
      <div class="alert alert-success text-dark px-4 text-center" role="alert">
        登録が完了しました
      </div>
      <!-- 戻る -->
      <div class="px-4 mb-2">
        <a href="StudentCreateExecute.action">戻る</a>
        <!-- 学生一覧 -->
        &nbsp;&nbsp;<a href="StudentList.action">学生一覧</a>
      </div>
    </section>
  </c:param>
</c:import>