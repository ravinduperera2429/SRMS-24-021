import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

//----------------Student Class----------------
class Student {
    int id;
    String name;
    int age;
    String department;
    double gpa;

    Student(int id, String name, int age, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "\nID : " + id + " | Name : " + name + " | Age : " + age +
                " | Department : " + department + " | GPA : " + gpa + "\n";
    }
}

//-------Main Menu------
public class SRMS {

    static Student[] students = new Student[100];
    static int count = 0;

    static Stack<Object[]> actionHistory = new Stack<>();

    static Queue<Student> registrationQueue = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("\nEnter your choice : ");
            switch (choice) {
                case 1:
                    System.out.println("\n___Start New Student Register___");
                    registerNewStudent();
                    break;
                case 2:
                    System.out.println("\n___Start Registration___");
                    processNextRegistration();
                    break;
                case 3:
                    System.out.println("\n___Start Delete___");
                    deleteStudent();
                    break;
                case 4:
                    System.out.println("\n___Start Undo Last Action___");
                    undoLastAction();
                    break;
                case 5:
                    System.out.println("\n___Start Search Student___");
                    searchStudentById();
                    break;
                case 6:
                    System.out.println("\n___Display All Students___");
                    displayAllStudents(); 
                    break;
                case 7:
                    System.out.println("\n___View Pending Registrations___");
                    viewPendingRegistrations(); 
                    break;
                case 8:
                    System.out.println("\n|---Exiting---|\n");break;

                default:
                    System.out.println("\n--------------------\n| Invalid choice ? |\n--------------------\n\nTry again!.");
            }
        } while (choice != 8);
        sc.close();
    }

    static void printMenu() {
        System.out.println("\n-------------------------------------");
        System.out.println("Student Record Management System");
        System.out.println("-------------------------------------\n");
        System.out.println("1. Register New Student.");
        System.out.println("2. Process Registration.");
        System.out.println("3. Delete Student.");
        System.out.println("4. Undo Last Action.");
        System.out.println("5. Search Student by ID.");
        System.out.println("6. Display All Students.");
        System.out.println("7. View Pending Registrations.");
        System.out.println("8. Exit.");
    }

    // -------Queue Operations-------
    static void registerNewStudent() {
        int id = readInt("\nEnter Student ID   : ");
        if (findIndexById(id) != -1) {
            System.out.println("|---A student with this ID already exists in records!---|");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();
        int age = readInt("Enter Student Age  : ");
        sc.nextLine();
        System.out.print("Enter Department   : ");
        String department = sc.nextLine();
        double gpa = readDouble("Enter Student GPA  : ");

        Student s = new Student(id, name, age, department, gpa);
        registrationQueue.add(s);
        System.out.println("\n|---Student added to registration queue. Use option '2' to process it---|");
    }

    static void processNextRegistration() {
        if (registrationQueue.isEmpty()) {
            System.out.println("\n|---No pending registrations in the queue---|");
            return;
        }
        Student s = registrationQueue.poll();

        if (count >= students.length) {
            System.out.println("\n|---Storage full! Cannot add more students.---|");
            return;
        }

        students[count] = s;
        count++;

        actionHistory.push(new Object[]{"ADD", s, count - 1});
        System.out.println(s + "\n|---Processed and added to records---|\n");
    }

    static void viewPendingRegistrations() {
        if (registrationQueue.isEmpty()) {
            System.out.println("\n|---No pending registrations in the queue---|");
            return;
        }
        System.out.println("\n|---Pending Registrations---|");
        for (Student s : registrationQueue) {
            System.out.println(s);
        }
    }

    //-------Array and Stack Operations-------
    static void deleteStudent() {
        int id = readInt("\nEnter ID of student to delete : ");
        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("\n|---Student not found---|");
            return;
        }
        Student removed = students[index];

        for (int i = index; i < count - 1; i++) {
            students[i] = students[i + 1];
        }
        students[count - 1] = null;
        count--;

        actionHistory.push(new Object[]{"DELETE", removed, index});
        System.out.println("\n" + removed + "\n|---Deleted---|");
    }

    static void undoLastAction() {
        if (actionHistory.isEmpty()) {
            System.out.println("\n|---No Actions to undo---|");
            return;
        }
        Object[] lastAction = actionHistory.pop();
        String type = (String) lastAction[0];
        Student s = (Student) lastAction[1];
        int index = (int) lastAction[2];

        if (type.equals("ADD")) {
            int idx = findIndexById(s.id);
            if (idx != -1) {
                for (int i = idx; i < count - 1; i++) {
                    students[i] = students[i + 1];
                }
                students[count - 1] = null;
                count--;
                System.out.println("\n|---Undo successful -> removed " + s.name + " (ID -> " + s.id + ")---|");
            }
        } else if (type.equals("DELETE")) {
            if (count >= students.length) {
                System.out.println("\n|---Storage full! Cannot undo delete---|");
                return;
            }
            for (int i = count; i > index; i--) {
                students[i] = students[i - 1];
            }
            students[index] = s;
            count++;
            System.out.println("\n|---Undo successful: restored -> " + s.name + " (ID -> " + s.id + ")---|");
        }
    }

    static void searchStudentById() {
        int id = readInt("\nEnter ID to search : ");
        int index = findIndexById(id);
        if (index == -1) {
            System.out.println("\n|---Student not found---|");
        } else {
            System.out.println("\nFound !\n" + students[index]);
        }
    }

    static void displayAllStudents() {
        if (count == 0) {
            System.out.println("\n|---No student records found---|");
            return;
        }
        System.out.println("\n|---All Student Records---|");
        for (int i = 0; i < count; i++) {
            System.out.println(students[i]);
        }
    }

    // ------Help-------
    static int findIndexById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].id == id) return i;
        }
        return -1;
    }

    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number : ");
            sc.next();
        }
        return sc.nextInt();
    }

    static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid number : ");
            sc.next();
        }
        return sc.nextDouble();
    }
}