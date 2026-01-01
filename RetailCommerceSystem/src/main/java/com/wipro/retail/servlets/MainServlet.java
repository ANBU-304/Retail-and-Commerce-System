package com.wipro.retail.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.wipro.retail.bean.RetailBean;
import com.wipro.retail.service.Administrator;

@WebServlet("/MainServlet")  
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public String addRecord(HttpServletRequest request) {
        try {
            RetailBean bean = new RetailBean();

            bean.setCustomerName(request.getParameter("customerName"));
            bean.setProductName(request.getParameter("productName"));

            Date purchaseDate = new SimpleDateFormat("yyyy-MM-dd")
                    .parse(request.getParameter("purchaseDate"));
            bean.setPurchaseDate(purchaseDate);

            bean.setQuantity(Integer.parseInt(request.getParameter("quantity")));
            bean.setPrice(Double.parseDouble(request.getParameter("price")));
            bean.setRemarks(request.getParameter("remarks"));

            Administrator admin = new Administrator();
            return admin.addRecord(bean);

        } catch (Exception e) {
            e.printStackTrace(); 
            return "FAIL";
        }
    }

    public RetailBean viewRecord(HttpServletRequest request) {
        try {
            String customerName = request.getParameter("customerName");
            Date purchaseDate = new SimpleDateFormat("yyyy-MM-dd")
                    .parse(request.getParameter("purchaseDate"));

            Administrator admin = new Administrator();
            return admin.viewRecord(customerName, purchaseDate);

        } catch (Exception e) {
            e.printStackTrace(); 
            return null;
        }
    }

    public List<RetailBean> viewAllRecords(HttpServletRequest request) {
        Administrator admin = new Administrator();
        return admin.viewAllRecords();
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String operation = req.getParameter("operation");
        RequestDispatcher rd;

        if ("newRecord".equals(operation)) {

            String status = addRecord(req);

            if ("FAIL".equals(status) || status.contains("INVALID")) {
                rd = req.getRequestDispatcher("error.html");
            } else {
                rd = req.getRequestDispatcher("success.html");
            }
            rd.forward(req, resp);

        } else if ("viewRecord".equals(operation)) {

            RetailBean bean = viewRecord(req);

            if (bean == null) {
                req.setAttribute("msg",
                        "No matching records exists! Please try again!");
            } else {
                req.setAttribute("bean", bean);
            }

            rd = req.getRequestDispatcher("displayRetailTransaction.jsp");
            rd.forward(req, resp);

        } else if ("viewAllRecords".equals(operation)) {

            List<RetailBean> list = viewAllRecords(req);

            if (list == null || list.isEmpty()) {
                req.setAttribute("msg", "No records available!");
            } else {
                req.setAttribute("list", list);
            }

            rd = req.getRequestDispatcher("displayAllRetailTransactions.jsp");
            rd.forward(req, resp);
        }
    }
}