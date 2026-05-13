<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    table {
        margin-left: auto;
        margin-right: auto;
    }
	td {
        width: 200px;
    }
</style>
</head>
<body>
<div>
	<table border="1">
        <tr>
            <td>상품명</td>        
            <td>가격</td>        
            <td>설명</td>        
        </tr>
        <c:forEach items="${list}" var="dto">
            <tr>
                <td>${dto.name}</td>        
                <td>${dto.price}</td>        
                <td>${dto.description}</td>        
            </tr>
        </c:forEach>
    </table>
    <br>
    <p><a href="item_write">다시 입력하기</a></p>
</div>
</body>
</html>