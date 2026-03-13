package cesde.domain;

import java.util.List;
import java.util.Scanner;

public class Student {

    Scanner sc = new Scanner(System.in);

    // POJO - Plain Old Java Object

    // Atributes

    private int id;
    private String name;
    private String lastName;
    private String email;
    private boolean status;
    Student student;

    //Constructores
    public Student(){

    }

    public Student(Student student){
        this.student = student;

    }

    public Student(String email){
        this.email = email;
    }

    public Student(int id, String name,String lastName, String email, boolean status) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.status = status;
    }

    // Getters And Setters

    public int getId(){
        return this.id;
    }


    public void setId(int id){
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }



    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
      @Override
public String toString() {
    return "Student{" +
            "id=" + student.getId() +
            ", name='" + student.getName() + '\'' +
            ", lastName='" + student.getLastName() + '\'' +
            ", email='" + student.getEmail() + '\'' +
            ", status=" + student.isStatus() +
            '}';
}

    //methods

    





}
