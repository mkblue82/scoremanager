<%-- 作成：上原 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:import url="/common/base.jsp">
	<c:param name="title">得点管理システム</c:param>
	<c:param name="scripts"></c:param>
	<c:param name="content">

		<!-- 成績管理 -->
		<section class="w-100 pb-3">
			<div id="wrap_box">
				<!-- タイトル -->
				<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">成績管理</h2>

				<!-- 登録完了メッセージ -->
				<div class="alert alert-success text-center rounded-0 mb-5" role="alert">
					登録が完了しました
				</div>

				<!-- 戻る -->
				<div class="mx-4 pt-5">
					<a href="TestRegist.action">戻る</a>
					<a href="TestList.action" class="ms-5">成績参照</a>
				</div>
			</div>
		</section>

	</c:param>
</c:import>
