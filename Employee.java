package myPackage;

import java.sql.*;
import java.util.Scanner;

public class Employee {

	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		try {
			System.out.println("1.addEmployee \n2.DisplayDetails \n3.update salary \n4.delete\n5.display column details\n6.Give any other to return");
			int n=scan.nextInt();
			switch(n) {
				case 1:
					AddEmployee.addEmployee();
					break;
				case 2:
					DisplayDetails.dispalyDetails();
					break;
				case 3:
					UpdateSalary.updateSalary();
					break;
				case 4:
					Delete.delete();
					break;
				case 5:
					DisplayColumnDetails.displayColumnDetails();
					break;
				default:
					System.out.println("Execution stopped");
					return;
			}
			}
		
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}



class AddEmployee {


	public static void addEmployee(){
		Scanner scan =new Scanner(System.in);
		try {
			String url="jdbc:mysql://localhost:3306/yaswanth";
			String userName="root";
			String pass="Varun@123";
			Connection conn=DriverManager.getConnection(url,userName,pass);
			
			
			String q = "insert into Employee values(?,?,?,?)";
	        PreparedStatement ps = conn.prepareStatement(q);
	        System.out.println("Enter id,empName,Jobrole,salary");
	        int id=scan.nextInt();
	        String name =scan.next();
	        String jobrole= scan.next();
	        int salary=scan.nextInt();

	        ps.setInt(1, id);
	        ps.setString(2, name);
	        ps.setString(3, jobrole);
	        ps.setInt(4, salary);

	        int rows = ps.executeUpdate();
	        System.out.println(rows+ " rows get updated");
	        conn.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
}






class DisplayDetails {

	public static void dispalyDetails(){
		
		try {
			String url="jdbc:mysql://localhost:3306/yaswanth";
			String userName="root";
			String pass="Varun@123";
			Connection conn=DriverManager.getConnection(url,userName,pass);
			
			
			String query="select * from Employee";
			
			Statement stmt=conn.createStatement();
			ResultSet rs=stmt.executeQuery(query);
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+ rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
			}
			
			conn.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}





class Delete {

	public static void delete() {
		Scanner scan=new Scanner(System.in);
		try {
			String url="jdbc:mysql://localhost:3306/yaswanth";
			String userName="root";
			String pass="Varun@123";
			Connection conn=DriverManager.getConnection(url,userName,pass);
			System.out.println("Enter id ");
			int id=scan.nextInt();
			String query="delete from employee where emp_id=?"; 
			
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setInt(1, id);
			
			int rows = ps.executeUpdate();
	        System.out.println(rows+ " rows get updated");
	        conn.close();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}




class UpdateSalary {
	public static void updateSalary() {
		Scanner scan =new Scanner(System.in);
		try {
			String url="jdbc:mysql://localhost:3306/yaswanth";
			String userName="root";
			String pass="Varun@123";
			Connection conn=DriverManager.getConnection(url,userName,pass);
			
			System.out.println("Enter Id to update");
			int id=scan.nextInt();
			System.out.println("Enter salary to update");
			int salary=scan.nextInt();
			String query="update employee SET salary = ? where emp_id = ?";
			
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setInt(1, salary);
			ps.setInt(2, id);
			int rows = ps.executeUpdate();
	        System.out.println(rows+ " rows get updated");
	        conn.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}



class DisplayColumnDetails {
	public static void displayColumnDetails() {
		Scanner scan =new Scanner(System.in);
		try {
			String url="jdbc:mysql://localhost:3306/yaswanth";
			String userName="root";
			String pass="Varun@123";
			Connection conn=DriverManager.getConnection(url,userName,pass);
			
			System.out.println("Enter Column Name");
	        String col = scan.next();

	        Statement s = conn.createStatement();

	        ResultSet rs = s.executeQuery("select " + col + " from employee");

	        while (rs.next()) {
	            System.out.println(rs.getString(1));
	        }
	        conn.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		
		}
	}
}
