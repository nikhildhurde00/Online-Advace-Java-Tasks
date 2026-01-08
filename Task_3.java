

/*
Task-3: Parameterized query

Task – 03-jan-26 :

1. Get the Employee info from the user at application run time using scanner and insert the user provided details into table (using Parameterized query)

2. Get the employee id and contact number from the user and update the employee contact. (using Parameterized query)

3. Get the City from the user and print all the employee details from that city;

 */


package TaskThree;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) throws SQLException {
        Connection conn=DB.databaseConnection();
        Scanner sc=new Scanner(System.in);
        boolean flag=true;
        int choice;
        while(flag){
           try {
               System.out.println("1.Add User\n2.Update Contact Number.\n3.View information By City.\n4.Exit.\n");
               choice=sc.nextInt();
               switch(choice){
                   case 1:{
                       Operations.addUser(conn,sc);
                       break;
                   }

                   case 2:{
                       Operations.updateUserContact(conn,sc);
                       break;
                   }
                   case 3:{
                       Operations.getInfoByCity(conn,sc);
                       break;
                   }
                   case 4:{
                       flag=false;
                   }
                   default:{
                       System.out.println("Invalid Input Try Again...");
                   }
               }
           }catch (InputMismatchException i){
               i.printStackTrace();
           } catch (SQLException e) {
               throw new RuntimeException(e);
           }
        }
        conn.close();
    }
}
