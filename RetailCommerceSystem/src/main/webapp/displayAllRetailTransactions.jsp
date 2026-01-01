<%@ page import="java.util.List" %>
<%@ page import="com.wipro.retail.bean.RetailBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Transactions</title>
</head>
<body>

<%
    List<RetailBean> list = (List<RetailBean>) request.getAttribute("list");

    if (list == null || list.isEmpty()) {
%>
        <h3>No records available!</h3>
<%
    } else {
%>
        <h2>All Retail Transactions</h2>
        <table border="1">
            <tr>
                <th>Record ID</th>
                <th>Customer</th>
                <th>Product</th>
                <th>Date</th>
                <th>Quantity</th>
                <th>Price</th>
                <th>Remarks</th>
            </tr>

<%
        for (RetailBean bean : list) {
%>
            <tr>
                <td><%= bean.getRecordId() %></td>
                <td><%= bean.getCustomerName() %></td>
                <td><%= bean.getProductName() %></td>
                <td><%= bean.getPurchaseDate() %></td>
                <td><%= bean.getQuantity() %></td>
                <td><%= bean.getPrice() %></td>
                <td><%= bean.getRemarks() %></td>
            </tr>
<%
        }
%>
        </table>
<%
    }
%>

<br><a href="menu.html">Back to Menu</a>

</body>
</html>
