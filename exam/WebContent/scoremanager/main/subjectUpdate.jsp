<%-- 作成：大島 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="content">
		<section class="w-100 pb-3">
			<form action = "SubjectUpdateExecute.action" method="post">
				<div id="wrap_box">
					<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">科目情報変更</h2>

					<c:if test="${errors.size()>0}">
						<div>
							<ul>
								<c:forEach var="error" items="${errors}">
									<li>${error}</li>
								</c:forEach>
							</ul>
						</div>
					</c:if>
					<div>
						<div class="form-group row">
							<label class="col-auto col-form-label px-4">科目コード</label>
						</div>
						<div class="col-sm-10">
							<input class="mx-4" type="text" name="cd" value="${subject.cd}" readonly style="border: none; background: transparent;"/>
							<c:if test="${errors != null && errors.size() > 0}">
							    <div class="text-danger mt-1">
							        <c:forEach var="error" items="${errors}">
							            <div>${error}</div>
							        </c:forEach>
							    </div>
							</c:if>
						</div>
					</div>
					<div>
						<div class="form-group row">
							<label class="col-auto col-form-label px-4">科目名</label>
						</div>
						<div class="col-sm-10">
							<input class="w-100 mx-4 form-control px-3" type="text" name="name" value="${subject.name}" maxlength="20" placeholder="科目名を入力してください" required />
						</div>
						<div class="form-group row mt-3">
							<div class="ofset-sm-2 col-sm-10">
								<input class="btn btn-primary mx-4" type="submit" value="変更" class="btn" />
							</div>
							<div class="mt-3">
								<a href="SubjectList.action" class="mx-4">戻る</a>
							</div>
						</div>
					</div>
				</div>
			</form>
		</section>
	</c:param>
</c:import>
