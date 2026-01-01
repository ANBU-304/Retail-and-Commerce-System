package com.wipro.retail.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;
import com.wipro.retail.bean.RetailBean;
import com.wipro.retail.util.DBUtil;

public class RetailDAO {

    public String createRecord(RetailBean bean) {

        String sql =
            "INSERT INTO RETAIL_TB " +
            "(RECORDID, CUSTOMERNAME, PRODUCTNAME, PURCHASE_DATE, QUANTITY, PRICE, REMARKS) " +
            "VALUES (?,?,?,?,?,?,?)";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getCustomerName());
            ps.setString(3, bean.getProductName());
            ps.setDate(4, new java.sql.Date(bean.getPurchaseDate().getTime()));
            ps.setInt(5, bean.getQuantity());
            ps.setDouble(6, bean.getPrice());
            ps.setString(7, bean.getRemarks());

            int i = ps.executeUpdate();
            if (i > 0)
                return bean.getRecordId();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "FAIL";
    }

    public RetailBean fetchRecord(String customerName, Date purchaseDate) {

        RetailBean bean = null;
        String sql =
            "SELECT * FROM RETAIL_TB " +
            "WHERE CUSTOMERNAME=? AND TRUNC(PURCHASE_DATE)=TRUNC(?)";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customerName);
            ps.setDate(2, new java.sql.Date(purchaseDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                bean = new RetailBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setCustomerName(rs.getString("CUSTOMERNAME"));
                bean.setProductName(rs.getString("PRODUCTNAME"));
                bean.setPurchaseDate(rs.getDate("PURCHASE_DATE"));
                bean.setQuantity(rs.getInt("QUANTITY"));
                bean.setPrice(rs.getDouble("PRICE"));
                bean.setRemarks(rs.getString("REMARKS"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return bean;
    }

    public boolean recordExists(String customerName, Date purchaseDate) {

        String sql =
            "SELECT 1 FROM RETAIL_TB " +
            "WHERE CUSTOMERNAME=? AND TRUNC(PURCHASE_DATE)=TRUNC(?)";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customerName);
            ps.setDate(2, new java.sql.Date(purchaseDate.getTime()));

            return ps.executeQuery().next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public String generateRecordID(String customerName, Date purchaseDate) {

        String dateStr = new SimpleDateFormat("yyyyMMdd").format(purchaseDate);
        String prefix = customerName.substring(0, 2).toUpperCase();
        int seq = 0;

        try (Connection con = DBUtil.getDBConnection();
             Statement st = con.createStatement();
             ResultSet rs =
                st.executeQuery("SELECT RETAIL_SEQ.NEXTVAL FROM DUAL")) {

            if (rs.next())
                seq = rs.getInt(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dateStr + prefix + seq;
    }

    public List<RetailBean> fetchAllRecords() {

        List<RetailBean> list = new ArrayList<>();
        String sql = "SELECT * FROM RETAIL_TB ORDER BY PURCHASE_DATE";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                RetailBean bean = new RetailBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setCustomerName(rs.getString("CUSTOMERNAME"));
                bean.setProductName(rs.getString("PRODUCTNAME"));
                bean.setPurchaseDate(rs.getDate("PURCHASE_DATE"));
                bean.setQuantity(rs.getInt("QUANTITY"));
                bean.setPrice(rs.getDouble("PRICE"));
                bean.setRemarks(rs.getString("REMARKS"));
                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
