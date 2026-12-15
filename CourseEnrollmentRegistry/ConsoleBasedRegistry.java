package CourseEnrollmentRegistry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Scanner;

public class ConsoleBasedRegistry {
    static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        ArrayList<student> StudentList = new ArrayList<>();
        HashSet<String> StudentEmail = new HashSet<>();
        HashMap<String, student> StudentMap = new HashMap<>();


        boolean running = true;

        while(running){
        System.out.println("Course Enrollment Registry System");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Search by ID");
        System.out.println("4. Total Count");
        System.out.println("5. Exit");

        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline

        switch(choice){
            case 1:
                System.out.println("Enter Student ID:");
                String id = sc.nextLine().trim();
                if(StudentMap.containsKey(id)){
                    System.out.println("Enter Unique ID > " + id + " Already Exists");
                    break;
                }
                System.out.println("Enter Student Name:");
                String name = sc.nextLine().trim();
                System.out.println("Enter Student Email:");
                String email = sc.nextLine().trim();
                if(StudentEmail.contains(email.toLowerCase())){
                    System.out.println("Enter Unique Mail > " + email + " Already Exists");
                    break;
                }
                System.out.println("Enter Course Name:");
                String course = sc.nextLine().trim();

                student newStudent = new student(id, name, email, course);
                StudentList.add(newStudent);
                StudentEmail.add(email.toLowerCase());
                StudentMap.put(id, newStudent);
                System.out.println("Student added successfully!");
                break;
            case 2:
                if (StudentList.isEmpty()) {
                    System.out.println("No students enrolled yet.");
                } else {
                    System.out.println("Listing all Students: ");
                    for(student s : StudentList){
                        System.out.println(s);
                    }
                }   
                break;
            case 3:
                System.out.println("Enter student id to search: ");
                String SearchID = sc.nextLine();
                student found = StudentMap.get(SearchID);
                if(found != null){
                    System.out.println("Found: " + found);
                }
                else{
                    System.out.println("Not Found");
                }
                break;
            case 4:
                System.out.println("Total enrolled Student: " + StudentList.size());
                break;
            case 5:
                running = false;
                System.out.println("Exit...");
                break;

            default:
                System.out.println("Invalid Choice");
                break;
        }
    }
        sc.close();
    }
}
class student{
    String ID;
    String name;
    String email;
    String course;

    public student(String ID, String name, String email, String course){
        this.ID = ID;
        this.name = name;
        this.email = email;
        this.course = course;
    }
    
    public String toString(){
        return "ID" + ID + "name" + name + "email" + email + "course" + course;
    }
}