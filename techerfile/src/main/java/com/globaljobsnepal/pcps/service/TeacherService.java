package com.globaljobsnepal.pcps.service;

import com.globaljobsnepal.pcps.db.DbConnection;
import com.globaljobsnepal.pcps.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * -------------------------------------------------------------
 * |   Author      : Himal Rai
 * |   Department  : JAVA
 * |   Company     : DIGI Hub
 * |   Created     : 6/8/2026
 * -------------------------------------------------------------
 */
public class TeacherService {

    public void createTable() throws Exception {
        String sql = "create table teacher(id int, name varchar(50), age int, gender varchar(50), faculty varchar(100), designation varchar(100), email varchar(100))";
        Connection connection = DbConnection.getConnection();
        Statement statement = connection.createStatement();
        boolean execute = statement.execute(sql);
        System.out.println(execute);
    }

    public void insert(Teacher teacher) throws Exception {
        Connection conn = DbConnection.getConnection();
        String sql = "insert into teacher values(?,?,?,?,?,?,?)";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setInt(1, teacher.getId());
        preparedStatement.setString(2, teacher.getName());
        preparedStatement.setInt(3, teacher.getAge());
        preparedStatement.setString(4, teacher.getGender());
        preparedStatement.setString(5, teacher.getFaculty());
        preparedStatement.setString(6, teacher.getDesignation());
        preparedStatement.setString(7, teacher.getEmail());

        int i = preparedStatement.executeUpdate();
        System.out.println("Inserted " + i + " rows into database");
    }

    public Teacher getTeacher(int id) throws Exception {
        Connection conn = DbConnection.getConnection();
        String sql = "select * from teacher where id=?";
        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setInt(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {
            Teacher teacher = new Teacher();
            teacher.setId(resultSet.getInt("id"));
            teacher.setName(resultSet.getString("name"));
            teacher.setAge(resultSet.getInt("age"));
            teacher.setGender(resultSet.getString("gender"));
            teacher.setFaculty(resultSet.getString("faculty"));
            teacher.setDesignation(resultSet.getString("designation"));
            teacher.setEmail(resultSet.getString("email"));

            return teacher;
        }

        return null;
    }

    public void updateTeacher(Teacher teacher) throws Exception {
        String sql = "update teacher set name=?, age=?, gender=?, faculty=?, designation=?, email=? where id=?";

        Connection connection = DbConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, teacher.getName());
        preparedStatement.setInt(2, teacher.getAge());
        preparedStatement.setString(3, teacher.getGender());
        preparedStatement.setString(4, teacher.getFaculty());
        preparedStatement.setString(5, teacher.getDesignation());
        preparedStatement.setString(6, teacher.getEmail());
        preparedStatement.setInt(7, teacher.getId());

        int i = preparedStatement.executeUpdate();
        System.out.println("Updated " + i + " rows into database");
    }

    public void deleteTeacher(int id) throws Exception {
        Connection connection = DbConnection.getConnection();
        String sql = "delete from teacher where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);

        int i = preparedStatement.executeUpdate();
        System.out.println("Deleted " + i + " rows from database");
    }
}