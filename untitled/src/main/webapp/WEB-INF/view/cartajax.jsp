<%--
  Created by IntelliJ IDEA.
  User: anoro
  Date: 10.08.2025
  Time: 9:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">

<html>
<head>
    <title>Title</title>
</head>
<body>

        <div class="table-responsive cart_info">
            <table class="table table-condensed">
                <thead>

<%--                <c:if test="${empty cart}">--%>
<%--                    <p style="font-weight: bold; color: red;">No product in your cart</p>--%>
<%--                </c:if>--%>

<%--                <c:if test="${not empty cart}">--%>


                <tr class="cart_menu">
                    <td class="image">Item</td>
                    <td class="description"></td>
                    <td class="price">Price</td>
                    <td class="quantity">Quantity</td>
                    <td class="total">Total</td>
                    <td></td>
                </tr>
                </thead>
                <tbody>



                <c:forEach var="c" items="${cart}">
                    <tr>
                        <td class="cart_product">
                            <a href=""><img src="${pageContext.request.contextPath}/images/download.jpg" alt="" width="75"></a>
                        </td>
                        <td class="cart_description">
                            <h4><a style="margin-left: 50px;" href="">${c.title}</a></h4>
                        </td>
                        <td class="cart_price">
                            <p>$ ${c.price}</p>
                        </td>
                        <td class="cart_quantity">
                            <div class="cart_quantity_button">
                                <a  class="qty-btn"  style="cursor: pointer" onclick="plus(${c.id})">+</a>
                                <input type="text" value="${c.qty}" size="2" readonly>
                                <a  class="qty-btn"  style="cursor: pointer" onclick="minus(${c.id})">-</a>
                            </div>
                        </td>
                        <td class="cart_total">
                            <h4>Итого: <p class="cart_total_price">$ ${c.price * c.qty}</p></h4>
                        </td>
                        <td class="cart_delete">
                            <a  class="cart_quantity_delete"  style="cursor: pointer" onclick="deletep(${c.id})">+</a>
                            </a>
                        </td>
                    </tr>


                </c:forEach>


                <c:if test="${not empty cartItems}">
                    <form action="${pageContext.request.contextPath}/checkout" method="post">
                        <button type="submit">Оформить заказ</button>
                    </form>
                </c:if>



                </tbody>
<%--                </c:if>--%>
            </table>
        </div>

</body>
</html>
