package com;

import java.sql.*;
import java.util.Scanner;

public class LibraryService {

    // ADD BOOK
    public void addBook(String title, String author) {

        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.executeUpdate();

            System.out.println("Book Added Successfully.");

        } catch (SQLException e) {
            System.out.println("Error Adding Book: " + e.getMessage());
        }
    }

    // VIEW BOOKS
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        " | Title: " + rs.getString("title") +
                        " | Author: " + rs.getString("author") +
                        " | Available: " + rs.getBoolean("available"));
            }

        } catch (SQLException e) {
            System.out.println("Error Viewing Books: " + e.getMessage());
        }
    }

    // BORROW BOOK
    public void borrowBook(int id) {

        String sql = "UPDATE books SET available = FALSE WHERE id = ? AND available = TRUE";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Borrowed Successfully.");
            } else {
                System.out.println("Book Not Available.");
            }

        } catch (SQLException e) {
            System.out.println("Error Borrowing Book: " + e.getMessage());
        }
    }

    // RETURN BOOK
    public void returnBook(int id) {

        String sql = "UPDATE books SET available = TRUE WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Book Returned Successfully.");

        } catch (SQLException e) {
            System.out.println("Error Returning Book: " + e.getMessage());
        }
    }
}

