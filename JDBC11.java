package main.java.mypackage;
import java.sql.*;
import java.util.Scanner;

public class JDBC11 {
    
    		 static String URL = "jdbc:mysql://localhost:3306/pbl"; 
    		 static String USER = "root";  
    		 static String PASS = "Niranjan@2005";  

    public static void main(String[] args) {
        try (
        		
        	Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Scanner scanner = new Scanner(System.in)) {

            
            String createTable = "CREATE TABLE IF NOT EXISTS books (" +
                    "book_id INT PRIMARY KEY," +
                    "title VARCHAR(100)," +
                    "author VARCHAR(100)," +
                    "price DECIMAL(10,2))";
            conn.createStatement().execute(createTable);

            while (true) {
                System.out.println("\nLibrary Menu:");
                System.out.println("1. Add new book");
                System.out.println("2. View all books");
                System.out.println("3. Update book price");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        addBook(conn, scanner);
                        break;
                    case 2:
                        viewBooks(conn);
                        break;
                    case 3:
                        updateBookPrice(conn, scanner);
                        break;
                    case 4:
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    	}

    
    
    
    
    
    
    private static void addBook(Connection conn, Scanner scanner) throws SQLException {
    	
        System.out.print("Enter Book ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        
        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();

        String sql = "INSERT INTO books (book_id, title, author, price) VALUES (?, ?, ?, ?)";
        try (
        	PreparedStatement ps = conn.prepareStatement(sql)) 
        {
            ps.setInt(1, id);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setDouble(4, price);
            int rows = ps.executeUpdate();
            System.out.println(rows + " book(s) added.");
        }
    }
    
    
    

    private static void viewBooks(Connection conn) throws SQLException {
        String sql = "SELECT * FROM books";
        try (
        		
        	 Statement stmt = conn.createStatement();
        		
             ResultSet rs = stmt.executeQuery(sql)) {
        	
            System.out.println("\nAll Books:");
            while (rs.next()) {
                System.out.printf("ID: %d | Title: %s | Author: %s | Price: %.2f\n",
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price"));
            }
        }
    }
    
    
    
    

    private static void updateBookPrice(Connection conn, Scanner scanner) throws SQLException {
        
    	System.out.print("Enter Book ID to update: ");
        int id = scanner.nextInt();
        
        System.out.print("Enter new price: ");
        double price = scanner.nextDouble();

        String sql = "UPDATE books SET price = ? WHERE book_id = ?"; 
        
        try (
        	PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setDouble(1, price);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows + " book(s) updated.");
        }
    }
}
