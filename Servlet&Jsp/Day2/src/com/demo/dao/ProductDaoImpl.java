package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;


import com.demo.beans.MyProduct;

public class ProductDaoImpl implements ProductDao {
	static Connection conn;
	static PreparedStatement insprod,findAllProd,findById,modifyById,deleteById,sortByPrice;
	static {
		try {
			conn = DBUtil.getMyConnection();
			insprod = conn.prepareStatement("insert into myproduct values(?,?,?,?,?)");
			findAllProd= conn.prepareStatement("select * from myproduct");
			findById= conn.prepareStatement("select * from myproduct where pid=?");
			modifyById= conn.prepareStatement("update myproduct set price=?,qty=? where pid =?");
			deleteById = conn.prepareStatement("delete from myproduct where pid=?");
			sortByPrice= conn.prepareStatement("select * from myproduct order by price");
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
	
	@Override
	public boolean save(MyProduct p) {
		try {
			insprod.setInt(1, p.getPid());
			insprod.setString(2, p.getPname());
			insprod.setInt(3, p.getQty());
			insprod.setDouble(4, p.getPrice());
			insprod.setDate(5,java.sql.Date.valueOf(p.getMfsdate()) );
			int n= insprod.executeUpdate();
			return n>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<MyProduct> displayAll() {
		List<MyProduct> plist = new ArrayList<>();
		try {
			ResultSet rs =findAllProd.executeQuery();
			while(rs.next()) {
				if(rs.getDate(5)!=null) {
					plist.add(new MyProduct (rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate()));
				}else {
					plist.add(new MyProduct (rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),null));
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(plist.size()>0) {
			return plist;
		}
		else {
			return null;
		}
		
	}

	@Override
	public MyProduct findById(int pid) {
		MyProduct p = null;
		try {
			findById.setInt(1,pid);
			ResultSet rs = findById.executeQuery();
			if(rs.next()) {
				if(rs.getDate(5)!=null) {
					p= new MyProduct (rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate());
				}else {
					new MyProduct (rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),null);
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return p;
	}

	@Override
	public boolean modifyById(double price, int qty, int pid) {
		try {
			modifyById.setDouble(1,price);
			modifyById.setInt(2, qty);
			modifyById.setInt(3, pid);
			int n=modifyById.executeUpdate();
			if(n>0) {
				return true;
			}
			} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteById(int pid) {
		try {
			deleteById.setInt(1, pid);
			int n=deleteById.executeUpdate();
			if(n>0) {
				return true;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<MyProduct> sortByPrice() {
		List<MyProduct> plist=new ArrayList<>();
        try {
			ResultSet rs=sortByPrice.executeQuery();
			while(rs.next()) {
				if(rs.getDate(5)!=null) {
				   plist.add(new MyProduct(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate()));
				}else{
					plist.add(new MyProduct(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),null));
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(plist.size()>0) {
			return plist;
		}
		return null;}
	

}
