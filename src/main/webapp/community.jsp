<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: USER
  Date: 25. 10. 21.
  Time: 오후 4:44
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>가제-커뮤니티</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<%@include file="/template/header.jspf" %>
<div class="main">
    <div style="flex:1">
        --유저목록--
    </div>
    <div style="flex: 4;">
        <div>
            이미지 배너
        </div>
        <div>
            네비게이터
            <button onclick="location.href='/community/new'">작성하기</button>
        </div>
        <div>
            <c:forEach items="${articles}" var="one">
                <div class="article-item">
                    <div style="display: flex; justify-content: space-between">
                        <div>
                            <span class="article-topic">${one.topic}</span>
                            <span>${one.writerId}</span>
                            <span>${one.prettyWroteAt}</span>
                        </div>
                        <div>
                            <span>${one.viewCnt}</span>
                            <span>${one.likeCnt}</span>
                        </div>
                    </div>
                    <div>
                            ${one.title}<small>(${one.commentCnt})</small>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    <div style="flex: 1;">
        --인기글--
    </div>
</div>
</body>
</html>
