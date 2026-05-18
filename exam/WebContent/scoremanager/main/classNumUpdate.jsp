<%-- 作成：大島 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="content">
        <section class="w-100 pb-3">
            <form action="ClassNumUpdateExecute.action" method="post">
                <div id="wrap_box">
                    <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2">　クラス情報変更</h2>

                    <c:if test="${errors != null && errors.size() > 0}">
                        <div class="text-danger px-4">
                            <ul>
                                <c:forEach var="error" items="${errors}">
                                    <li>${error}</li>
                                </c:forEach>
                            </ul>
                        </div>
                    </c:if>

                    <div class="form-group row">
                        <label class="col-auto col-form-label px-4">現在のクラス番号</label>
                        <div class="col-sm-10">
                            <input type="text" name="old_class_num" value="${classNum.class_num}" readonly
                                style="border: none; background: transparent;" class="mx-4"/>
                        </div>
                    </div>

                    <div class="form-group row mt-3">
                        <label class="col-auto col-form-label px-4">新しいクラス番号</label>
                        <div class="col-sm-10">
                            <input type="text" name="new_class_num" class="w-100 mx-4 form-control px-3"
                                placeholder="新しいクラス番号を入力" required maxlength="20"/>
                        </div>
                    </div>

                    <div class="form-group row mt-3">
                        <div class="ofset-sm-2 col-sm-10">
							<input class="btn btn-primary mx-4" type="submit" value="変更" class="btn" />
						</div>
                        <div class="mt-3 px-5">
                            <a href="ClassNumList.action">戻る</a>
                        </div>
                    </div>
                </div>
            </form>
        </section>
    </c:param>
</c:import>
