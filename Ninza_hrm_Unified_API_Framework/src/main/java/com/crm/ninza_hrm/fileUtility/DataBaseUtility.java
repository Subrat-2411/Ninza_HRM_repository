package com.crm.ninza_hrm.fileUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

/**
 * @author Subrat Kumar Sahoo
 * 
 *         This class contains all the reusable methods related to the Database.
 */
public class DataBaseUtility {

	FileUtility futil = new FileUtility();

	static Connection con;

	/**
	 * This method is used to connect to the database.
	 * 
	 * @throws SQLException
	 * @throws IOException
	 */
	public void getDBConnection() throws SQLException, IOException {

		try {
			Driver driver = new Driver();

			DriverManager.registerDriver(driver);

			con = DriverManager.getConnection(futil.getDataFromPropertyFile("DBURI"),
					futil.getDataFromPropertyFile("DBUserName"), futil.getDataFromPropertyFile("DBPassword"));
			
			System.out.println("Connection is done Successfully.");
			
			
		} catch (Exception e) {
			
			System.out.println("Connection is to be happened");
		} 
		

	}
	
	 /**
	  * This method is used to close the database Connection.
	  */
	public void closeDBConnection()
	{
		
		try {
			con.close();
			
			System.out.println("Connection is closed");
		} 
		
		catch (SQLException e) {

			System.out.println("Connection is not yet closed.");

		}
	}
	
	/**
	 * This method is used to execute non-select query like insertion,updation,creation etc.
	 * @param query
	 * @throws SQLException
	 */
	public void executeNonSelectQuery(String query) throws SQLException
	{
		
		try {
			Statement st=con.createStatement();
			
			int res = st.executeUpdate(query);
			
			
			if(res==1)
			
				System.out.println("Data is Successfully Inserted into the Table");
			else
				
				System.out.println("Failed to insert Data.");
		}
		
		catch (SQLException e) {
			
			
			System.out.println("Data is not inserted into the Database.");
			
		}
		
		
		
	}
	
	/**
	 * This method is used to verify the data in the database.
	 * @param query
	 * @param columnIndex
	 * @param expectedData
	 * @return
	 * @throws SQLException
	 */
	@SuppressWarnings("unused")
	public void verifyData(String query,int columnIndex,String expectedData) throws SQLException
	{
		
		Statement st=con.createStatement();
		
		ResultSet res=st.executeQuery(query);
		
		boolean flag=false;
		
		while(res.next())
		{
			
			if(res.getString(columnIndex).equals(expectedData))
			{
				
				flag=true;
			}
		}
		
		if(flag=false)
			System.out.println(expectedData+" is not Available in the Database");
		
		else
			System.out.println(expectedData+" is Available in the Database");
		
		
		
	}

}
