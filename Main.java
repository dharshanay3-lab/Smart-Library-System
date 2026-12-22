
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static void saveBooks(ArrayList<Book> books) {
        try {
            FileWriter w = new FileWriter("books.txt");

            for (Book b : books) {
                w.write(b.bookId + "|" + b.bookName + "|" +
                        b.author + "|" + b.price + "\n");
            }

            w.close();
        }
        catch (Exception e) {
            System.out.println("Book saving error!");
        }
    }

    static void loadBooks(ArrayList<Book> books) {
        try {
            BufferedReader r = new BufferedReader(
                new FileReader("books.txt"));

            String line;

            while ((line = r.readLine()) != null) {
                String[] d = line.split("\\|", -1);

                if (d.length == 4) {
                    books.add(new Book(
                        Integer.parseInt(d[0]),
                        d[1], d[2], Double.parseDouble(d[3])
                    ));
                }
            }

            r.close();
        }
        catch (FileNotFoundException e) {
            // First run
        }
        catch (Exception e) {
            System.out.println("Book loading error!");
        }
    }

    static void saveStudents(ArrayList<Student> students) {
        try {
            FileWriter w = new FileWriter("students.txt");

            for (Student s : students) {
                w.write(s.studentId + "|" + s.studentName + "|" +
                        s.department + "|" + s.email + "|" +
                        s.password + "\n");
            }

            w.close();
        }
        catch (Exception e) {
            System.out.println("Student saving error!");
        }
    }

    static void loadStudents(ArrayList<Student> students) {
        try {
            BufferedReader r = new BufferedReader(
                new FileReader("students.txt"));

            String line;

            while ((line = r.readLine()) != null) {
                String[] d = line.split("\\|", -1);

                if (d.length == 5) {
                    students.add(new Student(
                        Integer.parseInt(d[0]),
                        d[1], d[2], d[3], d[4]
                    ));
                }
            }

            r.close();
        }
        catch (FileNotFoundException e) {
            // First run
        }
        catch (Exception e) {
            System.out.println("Student loading error!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Author> authors = new ArrayList<>();
        ArrayList<Student> students = new ArrayList<>();

        loadBooks(books);
        loadStudents(students);

        int choice = 0;

        while (choice != 3) {

            System.out.println("\n===== SREC SMART LIBRARY =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter username: ");
                String username = sc.nextLine();

                System.out.print("Enter password: ");
                String password = sc.nextLine();

                if (username.equals("admin") &&
                    password.equals("1234")) {

                    System.out.println("\nWelcome Admin!");

                    int option = 0;

                    while (option != 10) {

                        System.out.println("\n===== ADMIN DASHBOARD =====");
                        System.out.println("1. Add Book");
                        System.out.println("2. View Books");
                        System.out.println("3. Search Book");
                        System.out.println("4. Add Author");
                        System.out.println("5. View Authors");
                        System.out.println("6. Search Author");
                        System.out.println("7. Add Student");
                        System.out.println("8. View Students");
                        System.out.println("9. Search Student");
                        System.out.println("10. Logout");

                        System.out.print("Enter option: ");
                        option = sc.nextInt();
                        sc.nextLine();

                        if (option == 1) {

                            System.out.print("Enter Book ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Book Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Author Name: ");
                            String author = sc.nextLine();

                            System.out.print("Enter Price: ");
                            double price = sc.nextDouble();
                            sc.nextLine();

                            books.add(new Book(id, name, author, price));
                            saveBooks(books);

                            System.out.println("Book Added Successfully!");
                        }

                        else if (option == 2) {

                            if (books.isEmpty()) {
                                System.out.println("No Books Available!");
                            }
                            else {
                                for (Book b : books) {
                                    b.display();
                                }
                            }
                        }

                        else if (option == 3) {

                            System.out.print("Enter Book ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            boolean found = false;

                            for (Book b : books) {
                                if (b.bookId == id) {
                                    b.display();
                                    found = true;
                                    break;
                                }
                            }

                            if (!found) {
                                System.out.println("Book Not Found!");
                            }
                        }

                        else if (option == 4) {

                            System.out.print("Enter Author ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Author Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Country: ");
                            String country = sc.nextLine();

                            authors.add(new Author(id, name, country));

                            System.out.println("Author Added Successfully!");
                        }

                        else if (option == 5) {

                            if (authors.isEmpty()) {
                                System.out.println("No Authors Available!");
                            }
                            else {
                                for (Author a : authors) {
                                    a.display();
                                }
                            }
                        }

                        else if (option == 6) {

                            System.out.print("Enter Author ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            boolean found = false;

                            for (Author a : authors) {
                                if (a.authorId == id) {
                                    a.display();
                                    found = true;
                                    break;
                                }
                            }

                            if (!found) {
                                System.out.println("Author Not Found!");
                            }
                        }

                        else if (option == 7) {

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Student Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Department: ");
                            String department = sc.nextLine();

                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();

                            System.out.print("Create Password: ");
                            String studentPassword = sc.nextLine();

                            students.add(new Student(
                                id, name, department, email, studentPassword
                            ));

                            saveStudents(students);

                            System.out.println("Student Registered Successfully!");
                        }

                        else if (option == 8) {

                            if (students.isEmpty()) {
                                System.out.println("No Students Available!");
                            }
                            else {
                                for (Student s : students) {
                                    s.display();
                                }
                            }
                        }

                        else if (option == 9) {

                            System.out.print("Enter Student ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            boolean found = false;

                            for (Student s : students) {
                                if (s.studentId == id) {
                                    s.display();
                                    found = true;
                                    break;
                                }
                            }

                            if (!found) {
                                System.out.println("Student Not Found!");
                            }
                        }

                        else if (option == 10) {
                            System.out.println("Admin Logged Out!");
                        }

                        else {
                            System.out.println("Invalid Option!");
                        }
                    }
                }
                else {
                    System.out.println("Invalid Admin Login!");
                }
            }

            else if (choice == 2) {

                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                boolean found = false;

                for (Student s : students) {
                    if (s.studentId == id &&
                        s.password.equals(password)) {
                        found = true;
                        break;
                    }
                }

                if (found) {

                    System.out.println("\nWelcome Student!");

                    int studentOption = 0;

                    while (studentOption != 3) {

                        System.out.println("\n===== STUDENT DASHBOARD =====");
                        System.out.println("1. View Books");
                        System.out.println("2. Search Book");
                        System.out.println("3. Logout");

                        System.out.print("Enter option: ");
                        studentOption = sc.nextInt();
                        sc.nextLine();

                        if (studentOption == 1) {

                            if (books.isEmpty()) {
                                System.out.println("No Books Available!");
                            }
                            else {
                                for (Book b : books) {
                                    b.display();
                                }
                            }
                        }

                        else if (studentOption == 2) {

                            System.out.print("Enter Book ID: ");
                            int bookId = sc.nextInt();
                            sc.nextLine();

                            boolean bookFound = false;

                            for (Book b : books) {
                                if (b.bookId == bookId) {
                                    b.display();
                                    bookFound = true;
                                    break;
                                }
                            }

                            if (!bookFound) {
                                System.out.println("Book Not Found!");
                            }
                        }

                        else if (studentOption == 3) {
                            System.out.println("Student Logged Out!");
                        }

                        else {
                            System.out.println("Invalid Option!");
                        }
                    }
                }
                else {
                    System.out.println("Invalid Student Login!");
                }
            }

            else if (choice == 3) {
                System.out.println("Thank You for Using SREC Smart Library!");
            }

            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
