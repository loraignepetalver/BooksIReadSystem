package com.example.books.services;

import com.example.books.database.DatabaseConnection;
import com.example.books.models.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookService {

    public void addBook(String title, String author, int rating, String dateFinished) {

        String sql =
                "INSERT INTO books(title, author, rating, date_finished) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.connect();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setInt(3, rating);
            stmt.setString(4, dateFinished);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Book> getBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books ORDER BY id DESC";

        try (
                Connection conn = DatabaseConnection.connect();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("rating"),
                        rs.getString("date_finished")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return books;
    }
}