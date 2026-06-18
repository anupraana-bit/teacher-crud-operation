package com.globaljobsnepal.pcps.service;

import com.globaljobsnepal.pcps.db.DbConnection;
import com.globaljobsnepal.pcps.model.Student;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * -------------------------------------------------------------
 * |   Author      : Himal Rai
 * |   Department  : JAVA
 * |   Company     : DIGI Hub
 * |   Created     : 6/8/2026 7:29 AM
 * -------------------------------------------------------------
 */
public class StudentService {

   public void insert(Student student) throws Exception {

        Connection conn = DbConnection.getConnection();
        String sql = "insert into student values(?,?,?,?)";


        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setInt(1, student.getId());
        preparedStatement.setString(2, student.getName());
        preparedStatement.setInt(3, student.getAge());
        preparedStatement.setString(4, student.getGender());

        int i = preparedStatement.executeUpdate();
        System.out.println("Inserted " + i + " rows into database");

    }

  public void createTable() throws Exception {

        String sql = "create table student(id int,name varchar(50),age int, gender varchar(50))";
        Connection connection = DbConnection.getConnection();
        Statement statement = connection.createStatement();
        boolean execute = statement.execute(sql);

        System.out.println(execute);

    }

    public Student getStudent(int id) throws Exception {
       Connection conn = DbConnection.getConnection();
       String sql = "select * from student where id=?";
       PreparedStatement preparedStatement = conn.prepareStatement(sql);
       preparedStatement.setInt(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {
            Student student = new Student();
            student.setId(resultSet.getInt("id"));
            student.setName(resultSet.getString("name"));
            student.setGender(resultSet.getString("gender"));
            student.setAge(resultSet.getInt("age"));

            return student;
        }

        return null;
    }

    public void deleteStudent(int id) throws Exception {
        Connection connection = DbConnection.getConnection();
        String sql = "delete from student where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);


        int i = preparedStatement.executeUpdate();
        System.out.println("Deleted " + i + " rows from database");
    }

    public void updateStudent(Student student) throws Exception {
       String sql = "update student set name=?,gender=?,age=? where id=?";

        Connection connection = DbConnection.getConnection();

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, student.getName());
        preparedStatement.setString(2, student.getGender());
        preparedStatement.setInt(3, student.getAge());
        preparedStatement.setInt(4, student.getId());

        int i = preparedStatement.executeUpdate();
        System.out.println("Updated " + i + " rows into database");

    }

}
