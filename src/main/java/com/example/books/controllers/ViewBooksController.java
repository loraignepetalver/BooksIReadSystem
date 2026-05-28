package com.example.books.controllers;

import com.example.books.config.DBConnection;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewBooksController {

    @FXML
    private ListView<String> bookListView;

    @FXML
    public void initialize() {
        loadBooks();
    }

    private void loadBooks() {

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT title, author, rating, date_finished FROM books";

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                String item =
                        rs.getString("title") +
                                " | " +
                                rs.getString("author") +
                                " | " +
                                rs.getInt("rating") +
                                " | " +
                                rs.getString("date_finished");

                bookListView.getItems().add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}