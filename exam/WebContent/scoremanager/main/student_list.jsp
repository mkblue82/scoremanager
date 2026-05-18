<%-- 作成：上原/諸星 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.TreeSet" %>
<%@ page import="java.util.Set" %>

<%
  // 現在の年を取得
  Calendar cal = Calendar.getInstance();
  int currentYear = cal.get(Calendar.YEAR);

  // 現在の年を中心に±10年の範囲を生成
  Set<Integer> yearSet = new TreeSet<>();
  for (int i = currentYear - 10; i <= currentYear + 10; i++) {
    yearSet.add(i);
  }

  // リクエスト属性として設定
  request.setAttribute("ent_year_set", yearSet);

  // クラスのみが指定されたときのバリデーション
  String f1 = request.getParameter("f1");
  String f2 = request.getParameter("f2");

  // クラスが指定されていて（0以外）、入学年度が指定されていない（0または空）場合
  boolean hasClassWithoutYear = ((f2 != null && !f2.equals("0")) && (f1 == null || f1.equals("0")));
  request.setAttribute("hasClassWithoutYear", hasClassWithoutYear);
%>

<c:import url="/common/base.jsp">
	<c:param name="title">得点管理システム</c:param>
	<c:param name="scripts"></c:param>
	<c:param name="content">
		<section class="me-4">
			<h2 class="h3 mb-3 fw-bold bg-light text-dark py-2 px-4">学生管理</h2>
			<div class="my-2 text-end px-4">
				<a href="StudentCreate.action">新規登録</a>
			</div>
			<form method="get">
				<div class="row g-2 align-items-end px-4 border rounded p-3 mb-3" id="filter-box">
					<div class="col-3">
						<label class="form-label" for="student-f1-select">入学年度</label>
						<select class="form-select " id="student-f1-select" name="f1">
							<option value="0">-------</option>
							<c:forEach var="year" items="${ent_year_set}">
								<%--現在のyearと選択されていたf1が一致していた場合selectedを追記 --%>
								<option value="${year}" <c:if test="${year==f1}">selected</c:if>>${year}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-3">
						<label class="form-label" for="student-f2-select">クラス</label>
						<select class="form-select " id="student-f2-select" name="f2">
							<option value="0">-------</option>
							<c:forEach var="num" items="${class_num_set}">
								<%-- 現在のnumと選択されていたf2が一致していた場合selectedを追記 --%>
								<option value="${num}" <c:if test="${num==f2}">selected</c:if>>${num}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-2 d-flex align-items-center">
						<div class="form-check">
							<input class="form-check-input" type="checkbox"id="student-f3-check-input" name="f3" value="checkbox"
								<c:if test="${!empty f3}">checked</c:if> />
							<label class="form-check-label" for="student-f3-check">在学中</label>
						</div>
					</div>
					<div class="col-md-2">
						<button type="submit" class="btn btn-secondary w-80">絞込み</button>
					</div>
					<div class="m-2 text-warning">${errors.get("f1")}</div>
				</div>
			</form>

			<%-- バリデーションエラーメッセージ --%>
			<c:if test="${hasClassWithoutYear eq true}">
				<div>クラスを指定する場合は入学年度も指定してください</div>
			</c:if>

			<c:choose>
				<c:when test="${hasClassWithoutYear ne true && students.size()>0}">
					<div>検索結果：${students.size()}件</div>
					<table class="table table-hover">
						<tr>
							<th>入学年度</th>
							<th>学生番号</th>
							<th>氏名</th>
							<th>クラス</th>
							<th class="text-center">在学中</th>
							<th></th>
							<th></th>
						</tr>
						<c:forEach var="student" items="${students}">
							<tr>
								<td>${student.entYear}</td>
								<td>${student.no}</td>
								<td>${student.name}</td>
								<td>${student.classNum}</td>
								<td class="text-center">
									<%-- 在学フラグが立っている場合「〇」それ以外は「×」を表示 --%>
									<c:choose>
										<c:when test="${student.isAttend()}">〇</c:when>
										<c:otherwise>×</c:otherwise>
									</c:choose>
								</td>
								<td><a href="StudentUpdate.action?studentNo=${student.no}">変更</a></td>
							</tr>
						</c:forEach>
					</table>
				</c:when>
				<c:when test="${hasClassWithoutYear ne true}">
					<div>学生情報が存在しませんでした</div>
				</c:when>
			</c:choose>
		</section>
	</c:param>
</c:import>
<style>
	#filter select,
	#filter .form-check-input {
		background-color: #fff;
	}
	#filter .btn {
		box-shadow: none;
	}
	#filter-box {
		background-color: #fff;
		border-color: #ced4da;
		padding: 0 !important;
	}
	.col-md-2 button.btn-secondary{
		float: right;
		width: auto;
	}
	#filter-box .row{
		padding: 1rem;
	}
</style>