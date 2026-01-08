package TaskThree;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Operations {

    static void addUser(Connection conn, Scanner sc) throws SQLException {
        String insert="insert into employeee values(?,?,?,?,?);";
        PreparedStatement stmt=conn.prepareStatement(insert);
        System.out.println("Enter your ID:");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your Name:");
        String name=sc.next();

        System.out.println("Enter your Email:");
        String email=sc.next();

        System.out.println("Enter your City:");
        String city=sc.next();

        System.out.println("Enter your Contact Number:");
        String contact=sc.next();

        stmt.setInt(1,id);
        stmt.setString(2,name);
        stmt.setString(3,email);
        stmt.setString(4,city);
        stmt.setString(5,contact);

        int numberOfRowsAffected=stmt.executeUpdate();
        if(numberOfRowsAffected>0){
            System.out.println("User Added Succesfully....");
        }
        else{
            System.out.println("Some error in adding user informtion");
        }

    }


    static  void updateUserContact(Connection conn,Scanner sc) throws SQLException {
        String updateContactById="update  employeee set contact=? where id=?;";
        PreparedStatement stmt=conn.prepareStatement(updateContactById);
        System.out.println("Enter Your ID:");
        int id=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Your contact Number:");
        String contact=sc.next();

        stmt.setString(1,contact);
        stmt.setInt(2,id);

        int numberOfRowsAffected=stmt.executeUpdate();
        if(numberOfRowsAffected>0){
            System.out.println("User Contact Updated Succesfully....");
        }
        else{
            System.out.println("Some error in Updating  user Contact...");
        }

    }


    static  void getInfoByCity(Connection conn,Scanner sc) throws SQLException {
        String getInfoId="select * from employeee where city=?;";
        PreparedStatement stmt=conn.prepareStatement(getInfoId);
        System.out.println("Enter City:");
        String city=sc.next();


        stmt.setString(1,city);

        ResultSet rs =stmt.executeQuery();
        while(rs.next()) {
            System.out.print("ID:" + rs.getInt(1));
            System.out.print("\tNAME:" + rs.getString(2));
            System.out.print("\tEMAIL:" + rs.getString(3));
            System.out.print("\tCITY:" + rs.getString(4));
            System.out.println("\tCONTACT:" + rs.getString(5));
        }

    }


}
