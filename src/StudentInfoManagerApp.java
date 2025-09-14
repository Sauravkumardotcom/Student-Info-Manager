import java.util.ArrayList;
import  java.util.Scanner;

//Student class (Encapsulation)
class Student{
    private String name;
    private String rollNumber;
    private String course;
    private String email;

    //Constructor
    Student(String name,String roll,String course, String email){
        this.name = name;
        this.rollNumber = roll;
        this.course = course;
        this.email = email;
    }

    //Getter (Encapsulation)
    public String getName(){ return name;}
    public String getRollNumber(){ return rollNumber;}
    public String getCourse(){ return course;}
    public String getEmail(){ return email;}

    //Method to display Details
    public void displayStudent(){
        System.out.printf("%-15s %-10s %-15s %-25s\n",name,rollNumber,course,email);
    }
}

//Student manager class (Handles logic)
class StudentManager{
    private ArrayList<Student> students = new ArrayList<>();

    //Add students
    public void addStudent(String name,String roll,String course,String email){
        students.add(new Student(name,roll,course,email));
        System.out.println("Student added successfully!\n");
    }

    //View students
    public void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found!\n");
            return;
        }
        System.out.printf("%-15s %-10s %-15s %-25s\n","Name","Roll","Course","Email");
        System.out.println("---------------------------------------------------------------------");
        for(Student s : students){
            s.displayStudent();
        }
        System.out.println();
    }
}
// Main class (CLI)
public class StudentInfoManagerApp {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while(true){
            System.out.println("==== Student Info Manager ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice){
                case "1":
                    System.out.println("\n--- Add Student ---");
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Roll Number: ");
                    String roll = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    manager.addStudent(name, roll, course, email);
                    break;
                case "2":
                    System.out.println("\n--- Student List ---");
                    manager.viewStudents();
                    break;
                case "3":
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice. Try again.\n");

            }
        }
    }
}