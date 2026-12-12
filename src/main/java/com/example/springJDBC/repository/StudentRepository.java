package com.example.springJDBC.repository;

import com.example.springJDBC.model.Student;

import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {
    String url ="jdbc:mysql://localhost:3306/jdbc_db";
    String username = "root";
    String password ="Krish@26";

    public void createStudent(Student student){
        try {
            Connection connection = DriverManager.getConnection(url,username,password);


            String sql = """
                    INSERT INTO students(name, email, age) VALUES(?,?,?)
                    """;
            PreparedStatement preparedStatement = connection.prepareStatement(sql);


            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setInt(3,student.getAge());


            int rowAffected = preparedStatement.executeUpdate();

            if(rowAffected==1){
                System.out.println("Student created sucessfully");
            }else{
                System.out.println("execution failed");
            }

            connection.close();
        }
        catch (SQLException e){
            System.out.println("connection failed");
            e.getStackTrace();
        }
    }

    public void deleteStudent(Long id){
        try {
            Connection connection = DriverManager.getConnection(url,username,password);


            String sql = """
                    DELETE from students WHERE id =?
                    """;
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1,id);
            int result = preparedStatement.executeUpdate();
            if(result ==1){
                System.out.println("delete operation sucessful");
            } else{
                System.out.println("delete operation failed");
            }

            connection.close();
        }
        catch (SQLException e){
            System.out.println("connection failed");
            e.getStackTrace();
        }
    }

    public void updateStudent(Student student, Long id){
        try {
            Connection connection = DriverManager.getConnection(url,username,password);


            String sql = "UPDATE students SET name =?, email=?,age =? WHERE id =?";
            PreparedStatement preparedStatement= connection.prepareStatement(sql);

            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setInt(3,student.getAge());
            preparedStatement.setLong(4,id);
            int rowAffected =preparedStatement.executeUpdate();


            if(rowAffected ==1){
                System.out.println("update operation sucessful");
            } else{
                System.out.println("update operation failed");
            }

            connection.close();
        }
        catch (SQLException e){
            System.out.println("connection failed");
            e.getStackTrace();
        }
    }

    public void getUserById(Long id){
        try{
            Connection connection = DriverManager.getConnection(url,username,password);


            String sql = """
                    SELECT id, name, email, age FROM students WHERE id=?
                    """;
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            Student student = mapRow(resultSet);
            System.out.println(student.toString());


            connection.close();

        } catch (SQLException e) {
            System.out.println("connection failed");
            e.printStackTrace();
        }
    }

    public void completeCrud(){

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement statement = connection.createStatement();
            String sql ="SELECT id, name, email, age FROM students WHERE id=2";
            boolean result = statement.execute(sql);

            if(result){
                ResultSet resultSet = statement.getResultSet();
            } else{
                int rowAffected = statement.getUpdateCount();
            }


            connection.close();

        } catch (SQLException e) {
            System.out.println("connection failed");
            e.printStackTrace();
        }

    }

    public void getStudent(){
        try{
            Connection connection = DriverManager.getConnection(url,username,password);


            String sql = """
                    SELECT id, name, email, age FROM students
                    """;
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Student> studentList = new ArrayList<>();
            while(resultSet.next()){
                Student student = mapRow(resultSet);
                studentList.add(student);
                System.out.println(student.toString());

            }

        }catch (SQLException e){
            System.out.println("connection failed");
            e.printStackTrace();
        }
    }

    private Student mapRow(ResultSet resultSet) throws SQLException{
        Student student = new Student();
        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return student;
    }

}

