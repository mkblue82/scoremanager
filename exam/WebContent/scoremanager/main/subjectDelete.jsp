<%-- 作成：大島 --%>
<%-- 科目削除JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:import url="/common/base.jsp">
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="content">
		<section class="w-100 pb-3">
			<form action = "SubjectDeleteExecute.action" method="post">
				<div id="wrap_box">
					<h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">科目情報削除</h2>

					<c:if test="${errors.size()>0}">
						<div>
							<ul>
								<c:forEach var="error" items="${errors}">
									<li>${error}</li>
								</c:forEach>
							</ul>
						</div>
					</c:if>
					<p class="pt-3 px-4">
						「${subject.name} (${subject.cd}) 」を削除してもよろしいですか
					</p>
					<input type="hidden" name="cd" value="${subject.cd}" />
					<input type="submit" class="btn btn-danger mb-5 mx-3" value="削除" />
					<div class="mt-5 px-4">
						<a href="SubjectList.action">戻る</a>
					</div>
				</div>
			</form>
		</section>
	</c:param>
</c:import>
