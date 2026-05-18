<%-- 作成：大島 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" session="true"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts">
	</c:param>

	<c:param name="content">
		<h2 class = "h3 mb-3 bg-secondary bg-opacity-10 py-2 px-4">ログアウト</h2>
		<div class = "alert alert-success text-center rounded-0 mb-5" role = "alert">ログアウトしました</div>
		<a href = "login.jsp">ログイン</a>
	</c:param>
</c:import>
