
/*

Task – 02-Jan-26
Create a following table by executing create table query from java application
Table: employee
Columns: id pk, name, email, city, contact
Perform insert, update, delete DB operations using queries from java application.

*/
package TaskTwo;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) throws SQLException {
        Connection conn=DB.databaseConnection();

        // Create table if not exists
        Operations.createTable(conn);

        // Insert Values into table
        Operations.insertValues(conn);

        // showing information by id
        Operations.showInformation(conn);

        // update values of city by id
        Operations.updateValues(conn);

        // showing information by id
        Operations.showInformation(conn);

        // delete record from table by id
        Operations.deleteValues(conn);
    }
}
