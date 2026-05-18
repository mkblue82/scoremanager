<%-- 作成：上原/諸星 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:import url="/common/base.jsp">
  <c:param name="title">学生情報登録</c:param>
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

      /* テキスト警告メッセージ */
      .text-warning-message {
        color: #ffc107;
        font-size: 0.875rem;
        margin-top: 0.25rem;
      }
    </style>

    <script>
      document.addEventListener('DOMContentLoaded', function() {
        // 入力フィールドとその警告メッセージの取得
        const entYearSelect = document.getElementById('entYear');
        const entYearWarning = document.getElementById('entYearWarning');
        const studentNoInput = document.getElementById('studentNo');
        const studentNoEmptyWarning = document.getElementById('studentNoEmptyWarning');
        const studentNoDuplicateWarning = document.getElementById('studentNoDuplicateWarning');
        const nameInput = document.getElementById('name');
        const nameWarning = document.getElementById('nameWarning');

        // 入学年度のリアルタイム検証
        if (entYearSelect && entYearWarning) {
          entYearSelect.addEventListener('change', function() {
            if (this.value) {
              entYearWarning.style.display = 'none';
            }
          });
        }

        // 学生番号のリアルタイム検証
        if (studentNoInput && studentNoEmptyWarning) {
          studentNoInput.addEventListener('input', function() {
            if (this.value.trim()) {
              studentNoEmptyWarning.style.display = 'none';
            }
          });
        }

        // 学生番号の重複警告（入力があっても消さない）

        // 氏名のリアルタイム検証
        if (nameInput && nameWarning) {
          nameInput.addEventListener('input', function() {
            if (this.value.trim()) {
              nameWarning.style.display = 'none';
            }
          });
        }
      });
    </script>
  </c:param>
  <c:param name="content">
    <!-- タイトル -->
    <section class="me-4">
      <h2 class="h3 mb-3 fw-bold bg-light text-dark py-2 px-4">学生情報登録</h2>
      <!-- 入力フォーム -->
      <form action="StudentCreateExecute.action" method="post" novalidate>
        <div class="row g-3 px-4 rounded p-4 mb-3">
          <!-- 入学年度 -->
          <div class="col-12">
            <label class="form-label" for="entYear">入学年度</label>
            <!-- 入学年度 -->
            <select class="form-select" id="entYear" name="entYear">
              <option value="">--------</option>
              <c:forEach var="year" items="${ent_year_set}">
                <option value="${year}" <c:if test="${entYear == year || student.entYear == year}">selected</c:if>>${year}</option>
              </c:forEach>
            </select>
            <!-- テキスト警告メッセージ -->
            <c:if test="${not empty errors.entYear}">
              <div id="entYearWarning" class="text-warning-message">
               	入学年度を選択してください
              </div>
            </c:if>
          </div>
          <!-- 学生番号 -->
          <div class="col-12" style="position: relative;">
            <label class="form-label" for="studentNo">学生番号</label>
            <!-- 学生番号入力 -->
            <input type="text" class="form-control" id="studentNo" name="studentNo" placeholder="学生番号を入力してください" maxlength="10" value="${student.no != null ? student.no : studentNo}">
            <!-- 空の場合の吹き出し警告 -->
            <c:if test="${not empty errors.studentNo}">
              <div id="studentNoEmptyWarning" class="warning-tooltip">
                <span class="warning-icon">！</span> このフィールドを入力してください
              </div>
            </c:if>
            <!-- 重複している場合のテキスト警告 -->
            <c:if test="${isDuplicate eq true}">
              <div id="studentNoDuplicateWarning" class="text-warning-message">
                学生番号が重複しています
              </div>
            </c:if>
          </div>
          <!-- 氏名 -->
          <div class="col-12" style="position: relative;">
            <label class="form-label" for="name">氏名</label>
            <!-- 氏名入力 -->
            <input type="text" class="form-control" id="name" name="name" placeholder="氏名を入力してください" maxlength="30" value="${student.name != null ? student.name : name}">
            <!-- 吹き出し警告 -->
            <c:if test="${not empty errors.name}">
              <div id="nameWarning" class="warning-tooltip">
                <span class="warning-icon">！</span> このフィールドを入力してください。
              </div>
            </c:if>
          </div>
          <!-- クラス -->
          <div class="col-12">
            <label class="form-label" for="classNum">クラス</label>
            <!-- クラスドロップダウン -->
            <select class="form-select" id="classNum" name="classNum">
              <c:forEach var="num" items="${class_num_set}">
                <option value="${num}" <c:if test="${classNum == num || student.classNum == num}">selected</c:if>>${num}</option>
              </c:forEach>
            </select>
          </div>
          <!-- 在学フラグ(非表示) -->
          <input type="hidden" name="isAttend" value="true">
          <!-- 登録ボタン -->
          <div class="col-md-3">
            <button type="submit" class="btn btn-secondary w-80">登録して終了</button>
          </div>
          <!-- 戻る -->
          <div class="col-12">
            <a href="StudentList.action">戻る</a>
          </div>
        </div>
      </form>
    </section>
  </c:param>
</c:import>