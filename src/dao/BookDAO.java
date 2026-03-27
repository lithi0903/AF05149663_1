package dao;

import model.Book;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // CREATE
    public void addBook(Book book) {
        String sql = "INSERT INTO books(title, author, price) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book added successfully!");
            else
                System.out.println("Insert failed!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public void updateBook(Book book) {
        String sql = "UPDATE books SET title=?, author=?, price=? WHERE id=?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getId());

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book updated!");
            else
                System.out.println("Update failed!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id=?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Book deleted!");
            else
                System.out.println("Delete failed!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}