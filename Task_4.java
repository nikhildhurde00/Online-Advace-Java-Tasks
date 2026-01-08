package TaskFour;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

/*

Task-4: WAP to execute following DB Operations
Task – 4-jan-26:

*/
public class Task_4 {
    public static void main(String[] args) throws SQLException {
        Scanner sc=new Scanner(System.in);
        Connection conn=DB.databaseConnection();
        int choice;
        boolean b=true;
        while(b){
            try{
                System.out.println("1.Create Table.\n2.Insert Values.\n3.Update Values\n4.Delete Record.\n5.Exit");
                choice=sc.nextInt();
                switch (choice){
                    case 1:{
                        Operations.createTable(conn,sc);
                        break;
                    }

                    case 2:{
                        Operations.insertValues(conn,sc);
                        break;
                    }

                    case 3:{
                        Operations.updateValues(conn,sc);
                        break;
                    }

                    case 4:{
                        Operations.deleteValues(conn,sc);
                        break;
                    }

                    case 5:{
                        b=false;
                        break;
                    }

                    default:{
                        System.out.println("Invalid Input.....!");
                    }
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        conn.close();
    }
}
class Operations {


    //    a. WAP to create a table product with column as id(int), name(string), price(double), quantity(int).
    static void createTable(Connection conn, Scanner sc) throws SQLException {
        String create = "Create table IF NOT EXISTS product(id int primary key,name varchar(20),price double , quantity int );";
        PreparedStatement stmt = conn.prepareStatement(create);
        int i = stmt.executeUpdate();
        if (i == 0) {
            System.out.println("Table created succesfuly.....!");
        } else {
            System.out.println("Some error in creating TABLE");
        }

    }



    //    b. WAP to accept the product details from the user and insert into table.
    static void insertValues(Connection conn, Scanner sc) throws SQLException {

        String insert = "insert into product values(?,?,?,?);";
        PreparedStatement stmt = conn.prepareStatement(insert);

        System.out.println("Enter your id:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter name:");
        String name = sc.next();

        System.out.println("Enter price:");
        double price = sc.nextDouble();

        System.out.println("Enter Quantity:");
        int quantity = sc.nextInt();
        sc.nextLine();

        stmt.setInt(1, id);
        stmt.setString(2, name);
        stmt.setDouble(3, price);
        stmt.setInt(4, quantity);

        int i = stmt.executeUpdate();
        if (i >0) {
            System.out.println("Value inserted  succesfully.....!");
        } else {
            System.out.println("Some error in storing values in TABLE");
        }


    }


//    c. WAP to accept the id and quantity of the product from user and update the details in the product table.
    static void updateValues(Connection conn, Scanner sc) throws SQLException {

        String update = "update product set quantity=? where id=?;";
        PreparedStatement stmt = conn.prepareStatement(update);

        System.out.println("Enter your id:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Quantity to update:");
        int quantity = sc.nextInt();
        sc.nextLine();

        stmt.setInt(1, quantity);
        stmt.setInt(2, id);

        int i = stmt.executeUpdate();
        if (i > 0) {
            System.out.println("Quantity updated succesfully.....!");
        } else {
            System.out.println("Some error in updating values in TABLE");
        }

    }


//    d. WAP to accept the id of the product from user and delete the product of that id from table
    static void deleteValues(Connection conn, Scanner sc) throws SQLException {


        String delete = "delete from product where id=?";
        PreparedStatement stmt = conn.prepareStatement(delete);

        System.out.println("Enter your id:");
        int id = sc.nextInt();
        sc.nextLine();

        stmt.setInt(1, id);

        int i = stmt.executeUpdate();
        if (i >0) {
            System.out.println("Deleted data  succesfully.....!");
        } else {
            System.out.println("Some error in deleting record");
        }

    }

}