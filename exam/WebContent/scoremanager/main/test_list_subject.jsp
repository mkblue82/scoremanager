<%-- 作成：田元/諸星/上原 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:import url="/common/base.jsp">
  <c:param name="title">得点管理システム</c:param>
  <c:param name="scripts"></c:param>

  <c:param name="content">
    <section class="me-4">
      <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">成績一覧(科目)</h2>

      <div class="border border-bottom mx-3 mb-2 px-3 py-2 align-items-center rounded" id="filter">

        <%-- 科目情報部分 --%>
                <form action="TestListSubjectExecute.action" method="get">
                    <div class="row">
                        <div class="col-2 mt-4 text-center">
                            <p>科目情報</p>
                        </div>
                        <div class="col-2">
                            <label class="form-label">入学年度</label>
                            <select name="entYear" class="form-select">
                                <option value="">-------</option>
                                <c:forEach var="year" items="${entYearSet}">
                                    <option value="${year}" <c:if test="${year == entYear}">selected</c:if>>${year}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-2">
                            <label class="form-label">クラス</label>
                            <select name="classNum" class="form-select">
                                <option value="">-------</option>
                                <c:forEach var="cls" items="${cNumlist}">
                                    <option value="${cls}" <c:if test="${cls == classNum}">selected</c:if>>${cls}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-4">
                            <label class="form-label">科目</label>
                            <select name="subjectCd" class="form-select">
                                <option value="">-------</option>
                                <c:forEach var="sub" items="${list}">
                                    <option value="${sub.cd}" <c:if test="${sub.cd == subjectCd}">selected</c:if>>${sub.name}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-2 mt-3 text-center">
                            <button type="submit" class="btn btn-secondary">検索</button>
                        </div>

                        <%-- 条件不足のエラーメッセージを表示 --%>
                    <c:if test="${not empty errors.input}">
                        <div class="text-warning mb-3">${errors.input}</div>
                    </c:if>
                    </div>
                    </form>


                <div class="row border-bottom mx-0 mb-3 py-2 align-items-center"></div>

                <%-- ▼ 学生情報（縦） --%>
                 <form method="get" id="studentSearchForm" action="TestListStudentExecute.action">
                    <div class="row">
                        <div class="col-2 mt-3 text-center">
                            <p>学生情報</p>
                        </div>
                        <div class="col-4" style="position: relative;">
                            <label class="form-label">学生番号</label>
                            <input type="text" name="studentNo" id="studentNo" class="form-control" placeholder="学生番号を入力してください" value="${studentNo}" />

                        </div>
                        <div class="col-2 mt-3 text-center">
                            <button type="submit" class="btn btn-secondary" id="studentSearchBtn">検索</button>
                            <input type="hidden" name="submitted" value="true" id="studentSubmitted">
                        </div>
                    </div>
                </form>
            </div>



      <!-- 検索結果エリア -->
      <c:choose>
        <c:when test="${not empty errors['3']}">
          <div class="alert alert-warning mx-4">${errors['3']}</div>
        </c:when>

        <c:when test="${not empty testlist}">
          <div class="mx-4 mb-2">科目：${subject_name}</div>
          <table class="table table-hover mx-4">
            <thead>
              <tr>
                <th>入学年度</th>
                <th>クラス</th>
                <th>学生番号</th>
                <th>氏名</th>
                <th>1回</th>
                <th>2回</th>
              </tr>
            </thead>
            <tbody>
              <c:forEach var="test" items="${testlist}">
                <tr>
                  <td>${test.entYear}</td>
                  <td>${test.classNum}</td>
                  <td>${test.studentNo}</td>
                  <td>${test.studentName}</td>
                  <td>${test.getPoint(1)}</td>
                  <td>
                    <c:choose>
                      <c:when test="${test.getPoint(2) != null and test.getPoint(2) != -1}">
                        ${test.getPoint(2)}
                      </c:when>
                      <c:otherwise>-</c:otherwise>
                    </c:choose>
                  </td>
                </tr>
              </c:forEach>
            </tbody>
          </table>
        </c:when>
        <c:otherwise>
    		<div class="mx-4 mt-3">学生情報が存在しませんでした</div>
  		</c:otherwise>

      </c:choose>
    </section>
  </c:param>
</c:import>
