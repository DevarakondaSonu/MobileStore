package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLDataException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.Util.DBConnections;
import com.codegnan.dto.Moblie;
import com.codegnan.exceptions.MoblieNotFoundException;

public class MoblieDaoImp implements MoblieDao {
	private List<Moblie> moblieList = new ArrayList<>();

	@Override
	public void add(Moblie mobile) throws MoblieNotFoundException {
		try (Connection con = DBConnections.getConnection();
				PreparedStatement ps = con
						.prepareStatement("insert into mobilestore(id,name,rate,stock) values(?,?,?,?)")) {
			ps.setInt(1, mobile.getId());
			ps.setString(2, mobile.getName());
			ps.setDouble(3, mobile.getRate());
			ps.setInt(4, mobile.getStock());
			int rows = ps.executeUpdate();
			if (rows > 0) {
				System.out.println("Moblie Phone are added to Store");
			} else {
				System.out.print("No Mobile is added");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Moblie> getAllMoblies() {
		try (Connection con = DBConnections.getConnection();
				PreparedStatement ps = con.prepareStatement("select * from mobilestore")) {
			
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				Moblie m = new Moblie();
				m.setId(rs.getInt(1));
				m.setName(rs.getString(2));
				m.setRate(rs.getDouble(3));
				m.setStock(rs.getInt(4));
				
				moblieList.add(m);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return moblieList;
	}

	@Override
	public Moblie findById(int id) throws MoblieNotFoundException {
		Moblie m = new Moblie();
		try(Connection con = DBConnections.getConnection();
				PreparedStatement ps = con.prepareStatement("select * from mobilestore where id = ?")){
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				m.setId(rs.getInt(1));
				m.setName(rs.getString(2));
				m.setRate(rs.getDouble(3));
				m.setStock(rs.getInt(4));
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return m;
	}

	@Override
	public Moblie updateById(Moblie moblie) throws MoblieNotFoundException {
		try(Connection con = DBConnections.getConnection();
				PreparedStatement ps = con.prepareStatement("update mobilestore set name = ?, rate = ?,stock =? where id = ?")){
			ps.setString(1, moblie.getName());
			ps.setDouble(2, moblie.getRate());
			ps.setInt(3, moblie.getStock());
			ps.setInt(4, moblie.getId());
			
			int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("updated successfully: ID : " + moblie.getId() +" Name : "+ moblie.getName()
                        +" Rate : "+ moblie.getRate() +" Stock : "+ moblie.getStock());
            } else {
                throw new MoblieNotFoundException("id not found " + moblie.getId());
            }
			
		}catch(SQLException e) {
			System.out.print(e.getMessage());
		}
		return null;
	}

	@Override
	public void deleteById(int id) throws MoblieNotFoundException {
		try(Connection con = DBConnections.getConnection();
				PreparedStatement ps = con.prepareStatement("delete from mobilestore where id = ?")){
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println("successfully deleted by id : "+id);
			}else {
				System.out.print("not deleted ");
			}
			
		}catch(SQLException e) {
			e.getMessage();
		}
	}

	@Override
	public void sellByName(String str, int count) throws MoblieNotFoundException {
		
		boolean isAvailable = false;
		for (Moblie moblie : moblieList) {
			if (moblie.getName().equalsIgnoreCase(str)) {
				int temp = moblie.getStock() - count;
				moblie.setStock(temp);
				isAvailable = true;
				salesByStock(moblie.getName(), count);
				System.out.println("Moblie phone is saled " + str + " , " + count);
				break;
			}
		}
		if (!isAvailable)
			throw new MoblieNotFoundException("Moblie is not found of name " + str + " you provided");
		
		/*try(Connection con = DBConnections.getConnection();
				PreparedStatement ps = con.prepareStatement("")){
			
			
		}catch(SQLException e) {
			e.getMessage();
		}
		*/
	}

	@Override
	public int salesByStock(String name, int count) throws MoblieNotFoundException {
		boolean noSales = false;
		int sales = 0;
		for (int i = 0; i < moblieList.size(); i++) {
			if (moblieList.get(i).getName() == name) {
				double temp = moblieList.get(i).getRate();
				sales += (int) temp * count;
				noSales = true;
			}
		}
		if (!noSales) {
			throw new MoblieNotFoundException("sales are not occured upto now ");
		}
		return sales;
	}

	@Override
	public void deleteAll() {
		try(Connection con = DBConnections.getConnection();
				PreparedStatement ps = con.prepareStatement("truncate table mobilestore")){
			ps.executeUpdate();
			System.out.print("All mobiles deleted successfully");
		}catch(SQLException e) {
			System.out.print(e.getMessage());
		}
	}
}