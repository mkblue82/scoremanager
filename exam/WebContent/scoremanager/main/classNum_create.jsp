<%-- 作成：上原 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
	<c:param name="title">得点管理システム</c:param>
	<c:param name="content">
		<section class="w-100 pb-3">
			<form action="ClassNumCreateExecute.action" method="post">
				<div id="wrap_box">
					<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">クラス情報登録</h2>
					<div class="form-group row">
						<label class="col-auto col-form-label px-4">クラス番号</label>
					</div>
					<div class="col-sm-10">
						<input class="form-control px-3 mx-3" type="text" name="class_num" value="${class_num}" maxlength="10" placeholder="クラス番号を入力してください" required />
						<c:if test="${not empty classNumError}">
							<div class="mt-1 text-warning mx-3">${classNumError}</div>
						</c:if>
					</div>
					<div class="form-group row mt-3">
						<div class="col-sm-10">
							<input class="btn btn-primary mx-3" type="submit" value="登録" />
						</div>
						<div class="mt-3 mx-4">
							<a href="ClassNumList.action">戻る</a>
						</div>
					</div>
				</div>
			</form>
		</section>
	</c:param>
</c:import>