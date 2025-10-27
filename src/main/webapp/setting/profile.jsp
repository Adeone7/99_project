<%--
  Created by IntelliJ IDEA.
  User: USER
  Date: 25. 10. 24.
  Time: 오후 5:26
  To change this template use File | Settings | File Templates.
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%com.example.app.model.Member u = (com.example.app.model.Member) session.getAttribute("logonUser");
  if (u == null) { response.sendRedirect("/login"); return; }%>
<html>
<head>
  <title>회원 정보 수정</title>
  <style>
    body {
      background-color: #F6F2F7; /* serenity 기반 연보라 */
      font-family: 'Arial', sans-serif;
      color: #4A4A4A;
      padding: 30px;
    }
    h2 {
      color: #6a688f; /* 더 포인트되는 serenity 계열 */
      border-bottom: 2px solid #E4DAEE;
      padding-bottom: 5px;
    }
    form {
      background: #FFFFFF;
      border: 1px solid #E0D7EE;
      border-radius: 10px;
      padding: 20px;
      margin-bottom: 25px;
      box-shadow: 0 2px 6px rgba(108, 99, 255, 0.08);
      width: 300px;
    }
    input[type=text], input[type=password] {
      width: 90%;
      padding: 8px;
      border: 1px solid #D4CFE3;
      border-radius: 6px;
      margin-top: 6px;
      margin-bottom: 12px;
    }
    button {
      background-color: #FF9EBB;  /* rose quartz 느낌 */
      border: none;
      color: white;
      padding: 8px 14px;
      border-radius: 6px;
      cursor: pointer;
    }
    button:hover {
      background-color: #FF8AAC;
    }
  </style>
</head>
<body>

<h2>프로필 수정</h2>
<form method="post" action="/setting/profile">
  이름: <input name="name" value="<%=u.getName()%>"><br>
  닉네임: <input name="nickname" value="<%=u.getNickname()%>"><br>
  이메일: <input name="email" value="<%=u.getEmail()%>"><br>
  <button type="submit">저장</button>
</form>

<h2>비밀번호 변경</h2>
<form method="post" action="/setting/password" onsubmit="return chkPw();">
  현재 비밀번호: <input type="password" name="currentPw"><br>
  새 비밀번호: <input type="password" name="newPw" id="npw"><br>
  새 비밀번호 확인: <input type="password" id="npw2"><span id="m"></span><br>
  <button type="submit">변경</button>
</form>

<script>
  function chkPw(){
    var a=document.getElementById('npw').value;
    var b=document.getElementById('npw2').value;
    if(a!==b){ alert('새 비밀번호가 다릅니다'); return false; }
    return true;
  }
</script>

<h2>계정 삭제</h2>
<form method="post" action="/setting/delete" onsubmit="return confirm('정말 삭제할까요?');">
  <input type="hidden" name="confirm" value="네">
  <button type="submit">계정 삭제</button>
</form>

</body>
</html>
