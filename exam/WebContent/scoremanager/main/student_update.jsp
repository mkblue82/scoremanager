<%-- 作成：上原/諸星 --%>

<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:import url="/common/base.jsp">
  <c:param name="title">学生情報変更</c:param>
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
        /* 中央配置のまま */
        top: 100%;
        left: 50%;
        transform: translateX(-50%);
        margin-top: 5px;
        font-size: 0.875rem;
        white-space: nowrap;
      }

      /* 吹き出しの三角形部分 - 左側上部から出るように */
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
    </style>

    <script>
      document.addEventListener('DOMContentLoaded', function() {
        const nameInput = document.getElementById('name');
        const nameWarning = document.getElementById('nameWarning');

        // 初期状態では警告を表示（名前が空の場合のみ）
        if (!nameInput.value.trim()) {
          nameWarning.style.display = 'block';
        } else {
          nameWarning.style.display = 'none';
        }

        // 名前フィールドのバリデーション
        function validateName() {
          if (!nameInput.value.trim()) {
            nameWarning.style.display = 'block';
            return false;
          } else {
            nameWarning.style.display = 'none';
            return true;
          }
        }

        // 入力時のバリデーション
        nameInput.addEventListener('input', validateName);
        nameInput.addEventListener('blur', validateName);

        // フォーム送信時のバリデーション
        const form = document.querySelector('form');
        form.addEventListener('submit', function(event) {
          const isNameValid = validateName();

          if (!isNameValid) {
            event.preventDefault();
          }
        });
      });
    </script>
  </c:param>
  <c:param name="content">
    <!-- タイトル -->
    <section class="me-4">
      <h2 class="h3 mb-3 fw-bold bg-light text-dark py-2 px-4">学生情報変更</h2>
      <!-- 入力フォーム -->
      <form action="StudentUpdateExecute.action" method="post">
        <div class="row g-3 px-4 rounded p-4 mb-3">
          <!-- 入学年度 -->
          <div class="col-12">
            <label class="form-label">入学年度</label>
            <!-- 入学年度をプレーンテキストとして表示 -->
            <div class="mt-1 ps-3">
              <c:out value="${student.entYear}"/>年
            </div>
            <!-- 非表示フィールドで値を送信 -->
            <input type="hidden" name="entYear" value="${student.entYear}">
          </div>
          <!-- 学生番号 -->
          <div class="col-12">
            <label class="form-label">学生番号</label>
            <!-- 学生番号表示 -->
            <div class="mt-1 ps-3">
              <c:out value="${student.no}"/>
            </div>
            <!-- 非表示フィールドで値を送信 -->
            <input type="hidden" name="studentNo" value="${student.no}">
          </div>
          <!-- 氏名 -->
          <div class="col-12" style="position: relative;">
            <label class="form-label" for="name">氏名</label>
            <!-- 氏名入力 -->
            <input type="text" class="form-control" id="name" name="name" value="${student.name}" placeholder="氏名を入力してください" maxlength="30">
            <!-- 警告吹き出し -->
            <div id="nameWarning" class="warning-tooltip">
              <span class="warning-icon">！</span> このフィールドを入力してください。
            </div>
          </div>
          <!-- クラス -->
          <div class="col-12">
            <label class="form-label" for="classNum">クラス</label>
            <!-- クラス選択 -->
            <select class="form-select" id="classNum" name="classNum">
              <c:forEach var="num" items="${classNumList}">
                <option value="${num}" <c:if test="${num == student.classNum}">selected</c:if>>${num}</option>
              </c:forEach>
            </select>
          </div>
          <!-- 在学中 -->
          <div class="col-12">
            <div class="d-flex align-items-center">
              <label class="me-2" for="isAttend">在学中</label>
              <input class="form-check-input" type="checkbox" id="isAttend" name="isAttend" value="true"
                <c:if test="${student.attend}">checked</c:if>>
              <!-- チェックされていない場合のデフォルト値 -->
              <input type="hidden" name="_isAttend" value="false">
            </div>
          </div>
          <!-- 変更 -->
          <div class="col-md-2">
            <button type="submit" class="btn btn-primary w-80">変更</button>
          </div>
          <!-- 戻る -->
          <div class="col-12">
            <a href="StudentList.action" class="btn btn-link">戻る</a>
          </div>
        </div>
      </form>
    </section>
  </c:param>
</c:import>