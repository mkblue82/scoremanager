<%-- 上原/諸星 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.TreeSet" %>
<%@ page import="java.util.Set" %>

<%
  // 現在の年を取得して±10年の範囲を生成
  Calendar cal = Calendar.getInstance();
  int currentYear = cal.get(Calendar.YEAR);

  Set<Integer> yearSet = new TreeSet<>();
  for (int i = currentYear - 10; i <= currentYear + 10; i++) {
    yearSet.add(i);
  }
  request.setAttribute("yearList", yearSet);

  // 検索パラメータの取得
  String f1 = request.getParameter("f1");
  String f2 = request.getParameter("f2");
  String f3 = request.getParameter("f3");
  String f4 = request.getParameter("f4");

  // フォームが送信されたかどうか
  boolean isFormSubmitted = request.getMethod().equalsIgnoreCase("GET") &&
                            (f1 != null || f2 != null || f3 != null || f4 != null);

  // バリデーション - いずれかのフィールドが選択されていない場合
  boolean isFieldMissing = isFormSubmitted &&
                          (f1 == null || f1.equals("0") ||
                           f2 == null || f2.equals("0") ||
                           f3 == null || f3.equals("0") ||
                           f4 == null || f4.equals("0"));

  request.setAttribute("isFormSubmitted", isFormSubmitted);
  request.setAttribute("isFieldMissing", isFieldMissing);
%>

<c:import url="/common/base.jsp">
    <c:param name="title">得点管理システム</c:param>
    <c:param name="scripts"></c:param>
    <c:param name="content">

        <!-- スタイル追加 - テキストボックスの背景色を白に -->
        <style>
          /* 点数入力フィールドのスタイル */
          input[name^="scoreMap"] {
            background-color: #ffffff !important;
            background-image: none !important;
          }

          /* フォーカス時のスタイル */
          input[name^="scoreMap"]:focus {
            background-color: #ffffff !important;
          }

          /* 入力済み状態のスタイル */
          input[name^="scoreMap"]:not(:placeholder-shown) {
            background-color: #ffffff !important;
          }

          /* Autofill時のスタイル (ChromeとSafari向け) */
          input[name^="scoreMap"]:-webkit-autofill,
          input[name^="scoreMap"]:-webkit-autofill:hover,
          input[name^="scoreMap"]:-webkit-autofill:focus {
            -webkit-box-shadow: 0 0 0px 1000px white inset !important;
            transition: background-color 5000s ease-in-out 0s;
          }
        </style>

        <!-- 成績管理 -->
        <section class="me-4">
            <!-- タイトル -->
            <h2 class="h3 mb-3 fw-bold bg-light text-dark py-2 px-4">成績管理</h2>

            <!-- 検索 -->
            <form method="get" action="TestRegist.action" id="searchForm">
                <div class="row g-2 align-items-end px-4 border rounded p-3 mb-3" id="filter-box">

                    <!-- 入学年度 -->
                    <div class="col-md-3">
                        <label class="form-label" for="grade-f1">入学年度</label>
                        <select class="form-select" id="grade-f1" name="f1">
                            <option value="0">-------</option>
                            <c:forEach var="year" items="${yearList}">
                                <option value="${year}" <c:if test="${year == f1}">selected</c:if>>${year}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- クラス -->
                    <div class="col-md-2">
                        <label class="form-label" for="grade-f2">クラス</label>
                        <select class="form-select" id="grade-f2" name="f2">
                            <option value="0">-------</option>
                            <c:forEach var="cls" items="${classNumList}">
                                <option value="${cls}" <c:if test="${cls == f2}">selected</c:if>>${cls}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- 科目 -->
                    <div class="col-md-3">
                        <label class="form-label" for="grade-f3">科目</label>
                        <select class="form-select" id="grade-f3" name="f3">
                            <option value="0">-------</option>
                            <c:forEach var="sub" items="${subjectList}">
                                <option value="${sub.cd}" <c:if test="${sub.cd == f3}">selected</c:if>>${sub.name}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- 回数 -->
                    <div class="col-md-2">
                        <label class="form-label" for="grade-f4">回数</label>
                        <select class="form-select" id="grade-f4" name="f4">
                            <option value="0">-------</option>
                            <c:forEach var="cnt" items="${count_set}">
                                <option value="${cnt}" <c:if test="${cnt == f4}">selected</c:if>>${cnt}</option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- 検索 -->
                    <div class="col-md-2">
                        <label class="form-label d-block">&nbsp;</label>
                        <button type="submit" class="btn btn-secondary w-100">検索</button>
                    </div>
                </div>
            </form>

            <!-- バリデーションメッセージ -->
            <c:if test="${isFieldMissing}">
                <div class="px-4">入学年度とクラスと科目と回数を選択してください。</div>
            </c:if>

            <!-- 成績入力 -->
            <c:if test="${not empty students}">
                <form method="post" action="TestRegistExecute.action" id="scoreForm" onsubmit="return validateForm()">
                    <!-- 科目と回数 -->
                    <div class="px-4 mb-3">
                        <strong>科目：</strong>${subjectName}（${f4}回）
                    </div>

                    <!-- 成績入力テーブル -->
                    <div class="px-4">
                        <table class="table table-bordered">
                            <thead class="table-light">
                                <tr>
                                    <th>入学年度</th>
                                    <th>クラス</th>
                                    <th>学生番号</th>
                                    <th>氏名</th>
                                    <th>点数</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="student" items="${students}">
                                    <tr>
                                        <td>${student.entYear}</td>
                                        <td>${student.classNum}</td>
                                        <td>${student.no}</td>
                                        <td>${student.name}</td>
                                        <td>
                                            <input type="text" class="form-control score-input"
                                                   name="scoreMap[${student.no}]"
                                                   value="${empty scoreMap[student.no] ? '' : scoreMap[student.no]}"
                                                   placeholder=" "
                                                   min="0" max="100" />

                                            <!-- エラー表示 -->
                                            <c:if test="${not empty errorsMap[student.no]}">
                                                <div class="small" style="color: #FFC107;">
                                                    ${errorsMap[student.no]}
                                                </div>
                                            </c:if>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <!-- 隠しフィールド -->
                    <input type="hidden" name="entYear" value="${f1}">
                    <input type="hidden" name="classNum" value="${f2}">
                    <input type="hidden" name="subjectId" value="${f3}">
                    <input type="hidden" name="testNum" value="${f4}">

                    <!-- 登録ボタン -->
                    <div class="px-4 mt-3">
                        <button type="submit" class="btn btn-secondary" style="background-color: #6c757d; color: white;">登録して終了</button>
                    </div>
                </form>
            </c:if>
        </section>

        <script>
        document.addEventListener('DOMContentLoaded', function() {
            var scoreInputs = document.querySelectorAll('input[name^="scoreMap"]');
            var scoreForm = document.getElementById('scoreForm');

            // エンターキーで検索フォームが送信されないようにする
            document.addEventListener('keydown', function(event) {
                if (event.key === 'Enter' && document.activeElement.matches('input[name^="scoreMap"]')) {
                    event.preventDefault();
                    validateScore(document.activeElement);
                }
            });

            // すべての入力フィールドの背景色を白に設定
            scoreInputs.forEach(function(input) {
                input.style.backgroundColor = '#ffffff';
                input.style.backgroundImage = 'none';

                // 入力時の処理
                input.addEventListener('input', function() {
                    this.style.backgroundColor = '#ffffff';
                });

                // フォーカス時の処理
                input.addEventListener('focus', function() {
                    this.style.backgroundColor = '#ffffff';
                });

                // フォーカスが外れた時の処理
                input.addEventListener('blur', function() {
                    this.style.backgroundColor = '#ffffff';
                    validateScore(this);
                });
            });

            // フォーム送信前のバリデーション
            window.validateForm = function() {
                var isValid = true;
                scoreInputs.forEach(function(input) {
                    var value = input.value.trim();

                    // 空欄はOK
                    if (value === '') {
                        return;
                    }

                    // 数値かどうか確認
                    if (!/^\d+$/.test(value)) {
                        isValid = false;
                        return;
                    }

                    // 範囲チェック
                    var score = parseInt(value);
                    if (score < 0 || score > 100) {
                        isValid = false;
                        return;
                    }
                });

                return isValid;
            };

            // 点数のバリデーション関数
            function validateScore(input) {
                var value = input.value.trim();

                // まず既存のエラーメッセージ要素を探す
                var errorDiv = input.nextElementSibling;

                // ServerサイドのエラーメッセージとJavaScriptのエラーメッセージを区別するため
                // ServerサイドのメッセージがあればそれをJS用のエラー表示の後に移動
                if (errorDiv && errorDiv.tagName === 'DIV' && errorDiv.style.color === 'rgb(255, 193, 7)') {
                    errorDiv.className = 'js-error-message small';
                } else {
                    // エラー表示要素がない場合や別の要素の場合は作成
                    var newErrorDiv = document.createElement('div');
                    newErrorDiv.className = 'js-error-message small';
                    newErrorDiv.style.color = '#FFC107';

                    // 既存のエラー要素があれば削除
                    var oldErrorDiv = input.parentNode.querySelector('.js-error-message');
                    if (oldErrorDiv) {
                        oldErrorDiv.remove();
                    }

                    // 新しいエラー要素を追加
                    input.parentNode.insertBefore(newErrorDiv, input.nextSibling);
                    errorDiv = newErrorDiv;
                }

                // 空欄はOK
                if (value === '') {
                    errorDiv.textContent = '';
                    return;
                }

                // 数値かどうか確認
                if (!/^\d+$/.test(value)) {
                    errorDiv.textContent = '数値で入力してください';
                    return;
                }

                // 範囲チェック
                var score = parseInt(value);
                if (score < 0 || score > 100) {
                    errorDiv.textContent = '0～100の範囲で入力してください';
                    return;
                }

                // エラーなし
                errorDiv.textContent = '';
            }
        });
        </script>

    </c:param>
</c:import>