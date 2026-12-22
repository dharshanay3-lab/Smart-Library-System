
public class Student {

    int studentId;
    String studentName;
    String department;
    String email;
    String password;

    Student(int id, String name, String department,
            String email, String password) {

        studentId = id;
        studentName = name;
        this.department = department;
        this.email = email;
        this.password = password;
    }

    void display() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("--------------------");
    }
}
