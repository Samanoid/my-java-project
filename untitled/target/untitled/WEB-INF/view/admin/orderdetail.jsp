<%--
  Created by IntelliJ IDEA.
  User: anoro
  Date: 17.08.2025
  Time: 11:12
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <h2>Заказ №${order.id}</h2>
  <p>Дата: ${order.orderDate}</p>
  <p>Статус: ${order.status}</p>
  <p>Сумма: ${order.totalPrice}</p>

  <h3>Товары</h3>
  <table border="1">
    <tr>
      <th>Товар</th>
      <th>Кол-во</th>
      <th>Цена</th>
      <th>Итого</th>
    </tr>
    <c:forEach var="item" items="${}">
      <tr>
        <td>${item.product.title}</td>
        <td>${item.qty}</td>
        <td>${item.price / item.qty}</td>
        <td>${item.price}</td>
      </tr>
    </c:forEach>
  </table>
</head>
<body>

</body>
</html>
