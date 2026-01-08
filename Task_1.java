package TaskOne;
/*

* TaskOne.Task_1:---> 30-12-2025
* Create a Database Connection Code

*/

import java.sql.Connection;
import java.sql.DriverManager;
public class Task_1 {
    public static void main(String[] args) {
        String mySqlDriver="com.mysql.cj.jdbc.Driver";
        String mySqlurl="jdbc:mysql://localhost:3306/advjava";
        String userName="root";
        String password="nikhil1234";

        try{
            Class.forName(mySqlDriver);
            Connection conn= DriverManager.getConnection(mySqlurl,userName,password);
            System.out.println("Databases Connected succesfully...!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

