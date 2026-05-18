<%-- 作成：上原/諸星 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
	<c:param name="title">学生情報変更</c:param>
	<c:param name="scripts"></c:param>
	<c:param name="content">
	<!-- タイトル -->
	<section class="me-4">
		<h2 class="h3 mb-3 fw-bold bg-light text-dark py-2 px-4">学生情報変更</h2>
		<!-- 変更完了メッセージ -->
		<div class="alert alert-success text-dark px-4 text-center" style="border-radius: 0; margin-bottom: 80px;" role="alert">
			変更が完了しました
		</div>
		<!-- 学生一覧リンク（左寄せ） -->
		<div class="px-4 mb-2">
			<a href="StudentList.action">学生一覧</a>
		</div>
	</section>
</c:param>
</c:import>