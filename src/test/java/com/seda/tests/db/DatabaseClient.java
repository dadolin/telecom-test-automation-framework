package com.seda.tests.db;

import com.seda.framework.config.ConfigReader;
import org.h2.tools.RunScript;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DatabaseClient {


    private Connection openConnection() throws SQLException {
        return DriverManager.getConnection(
                ConfigReader.getProperty("db.url"),
                ConfigReader.getProperty("db.user"),
                ConfigReader.getProperty("db.password"));
    }


    public void runScript(String filePath) throws SQLException, IOException {

        try (Connection connection = openConnection();
             Reader reader = Files.newBufferedReader(Path.of(filePath))) {
            RunScript.execute(connection, reader);
        }
    }


    public List<Integer> findIds(String sql) throws SQLException {
        List<Integer> ids = new ArrayList<>();

        try (Connection connection = openConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {

            while (rows.next()) {
                ids.add(rows.getInt(1));
            }
        }
        return ids;
    }
}