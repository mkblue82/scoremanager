<%-- 作成：諸星/田元/上原 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="scripts">
    <style>
      /* 吹き出しスタイルの警告表示 */
      .warning-tooltip {
        position: absolute;
        background-color: white;
        border: 1px solid #ccc;
        box-shadow: 0 2px 5px rgba(0,0,0,0.2);
        padding: 8px 10px;
        border-radius: 4px;
        z-index: 1000;
        top: 100%;
        left: 50%;
        transform: translateX(-50%);
        margin-top: 5px;
        font-size: 0.875rem;
        white-space: nowrap;
      }

      /* 吹き出しの三角形部分 */
      .warning-tooltip:after {
        content: "";
        position: absolute;
        top: -10px;
        left: 20px;
        border-width: 0 10px 10px;
        border-style: solid;
        border-color: transparent transparent white;
      }

      /* 吹き出しの枠線の三角形 */
      .warning-tooltip:before {
        content: "";
        position: absolute;
        top: -11px;
        left: 20px;
        border-width: 0 11px 11px;
        border-style: solid;
        border-color: transparent transparent #ccc;
      }

      /* 警告アイコン */
      .warning-icon {
        display: inline-block;
        width: 24px;
        height: 24px;
        background-color: #ff9800;
        color: white;
        text-align: center;
        line-height: 24px;
        font-weight: bold;
        margin-right: 8px;
        vertical-align: middle;
      }

      /* 隠しクラス */
      .hidden {
        display: none !important;
      }
    </style>
    <script>
      document.addEventListener('DOMContentLoaded', function() {
        // 学生情報検索フォームのバリデーション
        const studentForm = document.getElementById('studentSearchForm');
        const studentNoInput = document.getElementById('studentNo');
        const studentNoWarning = document.getElementById('studentNoWarning');

        // 警告は初期状態で必ず非表示
        if (studentNoWarning) {
          studentNoWarning.className = studentNoWarning.className + ' hidden';
        }

        // 学生検索ボタンのクリックイベント
        const studentSearchBtn = document.getElementById('studentSearchBtn');
        if (studentSearchBtn) {
          studentSearchBtn.addEventListener('click', function(event) {
            // 学生番号が空の場合
            if (!studentNoInput.value.trim()) {
              event.preventDefault(); // フォーム送信をキャンセル
              if (studentNoWarning) {
                studentNoWarning.classList.remove('hidden'); // 警告を表示
              }
            }
          });
        }

        // 入力時に警告を非表示
        if (studentNoInput && studentNoWarning) {
          studentNoInput.addEventListener('input', function() {
            if (this.value.trim()) {
              studentNoWarning.classList.add('hidden');
            }
          });
        }
      });
    </script>
    </c:param>
    <c:param name="content">
        <section class="me-4">
            <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">成績参照</h2>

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

                <%-- 学生情報部分 --%>
                <form method="get" id="studentSearchForm" action="TestListStudentExecute.action">
                    <div class="row">
                        <div class="col-2 mt-3 text-center">
                            <p>学生情報</p>
                        </div>
                        <div class="col-4" style="position: relative;">
                            <label class="form-label">学生番号</label>
                            <input type="text" name="studentNo" id="studentNo" class="form-control" placeholder="学生番号を入力してください" value="${studentNo}" />
                            <%-- 学生番号未入力の警告 --%>
                            <div id="studentNoWarning" class="warning-tooltip">
                                <span class="warning-icon">！</span> このフィールドを入力してください。
                            </div>
                        </div>
                        <div class="col-2 mt-3 text-center">
                            <button type="submit" class="btn btn-secondary" id="studentSearchBtn">検索</button>
                            <input type="hidden" name="submitted" value="true" id="studentSubmitted">
                        </div>
                    </div>
                </form>
            </div>

            <%-- ヒントメッセージ --%>
            <div class="px-4 py-2 text-info">
                科目情報を選択または学生情報を入力して検索ボタンをクリックしてください
            </div>

            <%-- 検索結果表示エリア（必要に応じて追加） --%>
            <c:if test="${param.submitted eq 'true' && empty studentNo}">
                <div class="mx-4 mt-3 text-danger">
                    学生番号を入力してください
                </div>
            </c:if>
        </section>
    </c:param>
</c:import>

<style>
    #filter {
        background-color: #fff;
        border-color: #ced4da;
    }

    #filter .form-label {
        font-weight: normal;
    }

    #filter select,
    #filter input {
        background-color: #fff;
    }

    #filter .btn {
        box-shadow: none;
    }

    .table th {
        background-color: #f8f9fa;
        vertical-align: middle;
    }

    .table td {
        vertical-align: middle;
    }

    /* ここでも非表示クラスを定義して確実に非表示にする */
    .hidden {
        display: none !important;
    }
</style>