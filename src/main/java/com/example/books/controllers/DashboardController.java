package com.example.books.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import com.example.books.config.DBConnection;

import java.sql.*;

public class DashboardController {

    @FXML
    private ListView<String> bookListView;

    @FXML
    public void initialize() {
        loadBooks();
    }

    private void loadBooks() {

        bookListView.getItems().clear();

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "SELECT title, author FROM books";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String item = rs.getString("title") + " by " + rs.getString("author");
                bookListView.getItems().add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openAddBookWindow() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/add-book.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Add Book");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openViewBooksWindow() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/view-books.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("View Books");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void refresh() {
        loadBooks();
    }
}