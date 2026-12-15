package AcademyPeopleRoleManagement;

import java.util.Scanner;

public class Academy {
    static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try {
            student s1 = new student("Aarav Sharma", "aarav@example.com", "9876543210", 101, "Java Full Stack");
            student s2 = new student("Priya Patel", "priya@example.com", "9876543211", 102, "Data Science");

            s1.displayDetails();
            s2.displayDetails();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Creating and displaying two valid Trainers
        try {
            trainer t1 = new trainer("Vikram Singh", "vikram@academy.com", "9123456780", 501, "Core & Advanced Java");
            trainer t2 = new trainer("Neha Verma", "neha@academy.com", "9123456781", 502, "Machine Learning");

            t1.displayDetails();
            t2.displayDetails();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}

class person{
    private String name;
    private String email;
    private String phone;

    person(String name, String email, String phone){
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be blank");
        }
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    void displayDetails(){
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

}

class student extends person{
    int studentID;
    String enrolledCourse;

    student(String name, String email, String phone, int studentID, String enrolledCourse){
        super(name, email, phone);
        this.studentID = studentID;
        this.enrolledCourse = enrolledCourse;
    }

    // public int getStudentID() {
    //     return studentID;
    // }
    // public String getCourse() {
    //     return enrolledCourse;
    // }
    @Override
    void displayDetails(){
        System.out.println("Student Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("Student ID: " + studentID);
        System.out.println("Enrolled Course: " + enrolledCourse);
    }
}

class trainer extends person{
    int trainerID;
    String specialization;

    trainer(String name, String email, String phone, int trainerID, String specialization){
        super(name, email, phone);
        this.trainerID = trainerID;
        this.specialization = specialization;
    }

    // public int getTrainerID() {
    //     return trainerID;
    // }
    // public String getSpecialization() {
    //     return specialization;
    // }
    @Override
    void displayDetails(){
        System.out.println("Trainer Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Phone: " + getPhone());
        System.out.println("Trainer ID: " + trainerID);
        System.out.println("Specialization: " + specialization);
    }
}
