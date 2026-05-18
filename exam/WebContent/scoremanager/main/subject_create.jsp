<%-- 作成：田元 --%>
<%-- 科目登録JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="content">
        <section class="w-100 pb-3">
            <form action="SubjectCreateExecute.action" method="post">
                <div id="wrap_box">
                    <h2 class="h3 mb-3 fw-normal bg-secondary bg-opacity-10 py-2">　科目情報登録</h2>
                    <!-- 科目コード入力 -->
                    <div>
                        <div class="form-group row">
                            <label class="col-auto col-form-label px-4">科目コード</label>
                        </div>
                        <div class="col-sm-10">
                            <input class="w-100 mx-4 form-control px-3"
                                   type="text"
                                   name="cd"
                                   value="${cd}"
                                   maxlength="3"
                                   placeholder="科目コードを入力してください"
                                   required />
                            <c:if test="${not empty cdError}">
                                <div class="mx-4 mt-1 text-warning">${cdError}</div>
                            </c:if>
                        </div>
                    </div>
                    <!-- 科目名入力 -->
                    <div class="mt-3">
                        <div class="form-group row">
                            <label class="col-auto col-form-label px-4">科目名</label>
                        </div>
                        <div class="col-sm-10">
                            <input class="w-100 mx-4 form-control px-3"
                                   type="text"
                                   name="name"
                                   value="${name}"
                                   maxlength="30"
                                   placeholder="科目名を入力してください"
                                   required />
                            <c:if test="${not empty nameError}">
                                <div class="mx-4 mt-1 text-warning">${nameError}</div>
                            </c:if>
                        </div>
                    </div>
                    <!-- 登録・戻るボタン -->
                    <div class="form-group row mt-4">
                        <div class="col-sm-10 mx-4">
                            <input class="btn btn-primary" type="submit" value="登録" />
                        </div>
                        <div class="mt-3">
                            <a href="SubjectList.action" class="mx-4">戻る</a>
                        </div>
                    </div>
                </div>
            </form>
        </section>
    </c:param>
</c:import>