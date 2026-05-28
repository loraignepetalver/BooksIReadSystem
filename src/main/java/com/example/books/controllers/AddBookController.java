package com.example.books.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import com.example.books.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddBookController {

    @FXML
    private TextField titleField;

    @FXML
    private TextField authorField;

    @FXML
    private TextField ratingField;

    @FXML
    private TextField dateField;

    @FXML
    private void saveBook() {

        System.out.println("SAVE BUTTON CLICKED");

        try (Connection conn = DBConnection.getConnection()) {

            String sql = "INSERT INTO books (title, author, rating, date_finished) VALUES (?, ?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, titleField.getText());
            stmt.setString(2, authorField.getText());
            stmt.setInt(3, Integer.parseInt(ratingField.getText()));
            stmt.setString(4, dateField.getText());

            int rows = stmt.executeUpdate();

            System.out.println("ROWS INSERTED: " + rows);

        } catch (Exception e) {
            System.out.println("DATABASE ERROR");
            e.printStackTrace();
        }
    }
}