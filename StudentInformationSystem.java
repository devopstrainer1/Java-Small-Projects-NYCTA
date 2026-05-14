```java
import java.util.Scanner;
import java.util.LinkedList;
import java.util.List;

/**
 * Represents a student with their ID, name, department, and grade.
 * This class encapsulates student data and provides methods to access and modify it.
 */
class Student {
    private int id;
    private String name;
    private String department;
    private double grade;

    /**
     * Constructs a new Student object.
     *
     * @param id         The unique identifier for the student.
     * @param name       The name of the student.
     * @param department The department the student belongs to.
     * @param grade      The academic grade of the student.
     */
    public Student(int id, String name, String department, double grade) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.grade = grade;
    }

    // --- Getters ---

    /**
     * Gets the student's ID.
     *
     * @return The student's ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the student's name.
     *
     * @return The student's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the student's department.
     *
     * @return The student's department.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Gets the student's grade.
     *
     * @return The student's grade.
     */
    public double getGrade() {
        return grade;
    }

    // --- Setters ---

    /**
     * Sets the student's ID.
     *
     * @param id The new ID for the student.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Sets the student's name.
     *
     * @param name The new name for the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the student's department.
     *
     * @param department The new department for the student.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Sets the student's grade.
     *
     * @param grade The new grade for the student.
     */
    public void setGrade(double grade) {
        this.grade = grade;
    }

    /**
     * Returns a string representation of the Student object.
     * This is useful for displaying student information.
     *
     * @return A formatted string containing the student's details.
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Department: " + department + ", Grade: " + grade;
    }
}

/**
 * Manages a collection of Student objects, providing functionalities
 * to add, view, search, update, and delete student records.
 */
class StudentManagementSystem {
    private List<Student> students; // Using LinkedList for dynamic resizing
    private Scanner scanner;

    /**
     * Constructs a new StudentManagementSystem.
     * Initializes the list of students and the scanner for user input.
     */
    public StudentManagementSystem() {
        this.students = new LinkedList<>();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Adds a new student to the system.
     * Prompts the user for student details and creates a new Student object.
     */
    public void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine(); // Consume newline character

        // Check if student ID already exists
        if (findStudentById(id) != null) {
            System.out.println("Error: Student with ID " + id + " already exists.");
            return;
        }

        Student newStudent = new Student(id, name, department, grade);
        students.add(newStudent);
        System.out.println("Student added successfully!");
    }

    /**
     * Displays all student records currently in the system.
     * If no students are present, it informs the user.
     */
    public void viewAllStudents() {
        System.out.println("\n--- All Student Records ---");
        if (students.isEmpty()) {
            System.out.println("No student records found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    /**
     * Searches for a student by their ID.
     * Prompts the user for an ID and displays the student's details if found.
     *
     * @return The found Student object, or null if not found.
     */
    public Student findStudentById() {
        System.out.println("\n--- Search Student by ID ---");
        System.out.print("Enter Student ID to search: ");
        int idToFind = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        Student foundStudent = findStudentById(idToFind);

        if (foundStudent != null) {
            System.out.println("Student Found:");
            System.out.println(foundStudent);
        } else {
            System.out.println("Student with ID " + idToFind + " not found.");
        }
        return foundStudent;
    }

    /**
     * Helper method to find a student by their ID.
     *
     * @param id The ID of the student to find.
     * @return The Student object if found, otherwise null.
     */
    private Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /**
     * Updates an existing student's record.
     * Prompts the user for the ID of the student to update,
     * then allows modification of their details.
     */
    public void updateStudent() {
        System.out.println("\n--- Update Student Record ---");
        System.out.print("Enter Student ID to update: ");
        int idToUpdate = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        Student studentToUpdate = findStudentById(idToUpdate);

        if (studentToUpdate == null) {
            System.out.println("Student with ID " + idToUpdate + " not found.");
            return;
        }

        System.out.println("Current details: " + studentToUpdate);
        System.out.println("Enter new details (leave blank to keep current value):");

        System.out.print("Enter new Name: ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            studentToUpdate.setName(newName);
        }

        System.out.print("Enter new Department: ");
        String newDepartment = scanner.nextLine();
        if (!newDepartment.trim().isEmpty()) {
            studentToUpdate.setDepartment(newDepartment);
        }

        System.out.print("Enter new Grade: ");
        String newGradeInput = scanner.nextLine();
        if (!newGradeInput.trim().isEmpty()) {
            try {
                double newGrade = Double.parseDouble(newGradeInput);
                studentToUpdate.setGrade(newGrade);
            } catch (NumberFormatException e) {
                System.out.println("Invalid grade format. Grade not updated.");
            }
        }

        System.out.println("Student record updated successfully!");
    }

    /**
     * Deletes a student record from the system.
     * Prompts the user for the ID of the student to delete.
     */
    public void deleteStudent() {
        System.out.println("\n--- Delete Student Record ---");
        System.out.print("Enter Student ID to delete: ");
        int idToDelete = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        Student studentToDelete = findStudentById(idToDelete);

        if (studentToDelete == null) {
            System.out.println("Student with ID " + idToDelete + " not found.");
            return;
        }

        students.remove(studentToDelete);
        System.out.println("Student with ID " + idToDelete + " deleted successfully!");
    }

    /**
     * Displays the main menu of the Student Information System.
     */
    public void displayMenu() {
        System.out.println("\n===== Student Information System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("====================================");
        System.out.print("Enter your choice: ");
    }

    /**
     * Runs the main loop of the Student Information System.
     * Continuously displays the menu and processes user choices until the user exits.
     */
    public void run() {
        int choice;
        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    findStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting Student Information System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        } while (choice != 6);

        scanner.close(); // Close the scanner when the application exits
    }
}

/**
 * The main class to launch the Student Information System.
 * It creates an instance of StudentManagementSystem and runs it.
 */
public class StudentInfoSystem {
    public static void main(String[] args) {
        StudentManagementSystem sis = new StudentManagementSystem();
        sis.run();
    }
}
```
```java
/**
 * Represents a student with their ID, name, department, and grade.
 */
class Student {
    private String id;
    private String name;
    private String department;
    private double grade;

    /**
     * Constructs a new Student object.
     *
     * @param id The unique identifier for the student.
     * @param name The name of the student.
     * @param department The department the student belongs to.
     * @param grade The student's grade.
     */
    public Student(String id, String name, String department, double grade) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.grade = grade;
    }

    /**
     * Gets the student's ID.
     *
     * @return The student's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the student's ID.
     *
     * @param id The new ID for the student.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the student's name.
     *
     * @return The student's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the student's name.
     *
     * @param name The new name for the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the student's department.
     *
     * @return The student's department.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the student's department.
     *
     * @param department The new department for the student.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Gets the student's grade.
     *
     * @return The student's grade.
     */
    public double getGrade() {
        return grade;
    }

    /**
     * Sets the student's grade.
     *
     * @param grade The new grade for the student.
     */
    public void setGrade(double grade) {
        this.grade = grade;
    }

    /**
     * Displays the student's information to the console.
     */
    public void displayStudentDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department + ", Grade: " + grade);
    }
}

/**
 * A singly linked list implementation to store Student objects.
 */
class StudentLinkedList {

    /**
     * Represents a node in the linked list, holding a Student object and a reference to the next node.
     */
    private class Node {
        Student student;
        Node next;

        /**
         * Constructs a new Node with the given Student object.
         *
         * @param student The Student object to be stored in this node.
         */
        public Node(Student student) {
            this.student = student;
            this.next = null; // Initially, the next node is null
        }
    }

    private Node head; // The first node in the linked list. Initially null for an empty list.

    /**
     * Constructs an empty StudentLinkedList.
     */
    public StudentLinkedList() {
        this.head = null;
    }

    /**
     * Adds a new student to the end of the linked list.
     *
     * @param student The Student object to add.
     */
    public void addStudent(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            // If the list is empty, the new node becomes the head.
            head = newNode;
        } else {
            // Traverse to the end of the list.
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            // Append the new node to the end.
            current.next = newNode;
        }
    }

    /**
     * Displays all student details in the linked list.
     */
    public void displayAllStudents() {
        if (head == null) {
            System.out.println("The student list is empty.");
            return;
        }

        Node current = head;
        while (current != null) {
            current.student.displayStudentDetails();
            current = current.next;
        }
    }

    // Other methods for the linked list (e.g., remove, search, etc.) can be added here.
}
```
```java
/**
 * Represents a node in a linked list, holding a Student object.
 */
class Node {
    // The student data stored in this node.
    private Student student;
    // A reference to the next node in the linked list.
    private Node next;

    /**
     * Constructs a new Node with the given Student.
     *
     * @param student The Student object to be stored in this node.
     */
    public Node(Student student) {
        this.student = student;
        this.next = null; // Initially, the next node is null.
    }

    /**
     * Gets the Student object stored in this node.
     *
     * @return The Student object.
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Gets the next node in the linked list.
     *
     * @return The next Node, or null if this is the last node.
     */
    public Node getNext() {
        return next;
    }

    /**
     * Sets the next node in the linked list.
     *
     * @param next The Node to set as the next node.
     */
    public void setNext(Node next) {
        this.next = next;
    }
}

/**
 * Represents a linked list of students.
 */
class StudentLinkedList {
    // The head of the linked list. It's the first node in the list.
    private Node head;

    /**
     * Constructs an empty StudentLinkedList.
     */
    public StudentLinkedList() {
        this.head = null; // Initialize the list as empty.
    }

    /**
     * Adds a new student to the end of the linked list.
     *
     * @param student The Student object to add to the list.
     */
    public void addStudent(Student student) {
        // Create a new node to hold the student data.
        Node newNode = new Node(student);

        // If the list is empty, the new node becomes the head.
        if (head == null) {
            head = newNode;
        } else {
            // Traverse the list to find the last node.
            Node currentNode = head;
            while (currentNode.getNext() != null) {
                currentNode = currentNode.getNext();
            }
            // Link the last node to the new node.
            currentNode.setNext(newNode);
        }
    }

    // Placeholder for the Student class, assuming it exists elsewhere.
    // In a real scenario, this would be a separate class definition.
    static class Student {
        // Example fields for a Student
        private String name;
        private int id;

        public Student(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return "Student{" +
                   "name='" + name + '\'' +
                   ", id=" + id +
                   '}';
        }
    }

    // Example usage (optional, for demonstration)
    public static void main(String[] args) {
        StudentLinkedList studentList = new StudentLinkedList();

        Student student1 = new Student("Alice", 101);
        Student student2 = new Student("Bob", 102);
        Student student3 = new Student("Charlie", 103);

        studentList.addStudent(student1);
        studentList.addStudent(student2);
        studentList.addStudent(student3);

        // You can add methods to traverse and print the list here to verify.
        System.out.println("Students added to the list.");
    }
}
```
```java
/**
 * Represents a node in the linked list of students.
 */
class Node {
    Student student;
    Node next;

    /**
     * Constructs a new Node with the given Student.
     *
     * @param student The Student object to store in this node.
     */
    public Node(Student student) {
        this.student = student;
        this.next = null;
    }
}

/**
 * Represents a linked list of students.
 */
class StudentLinkedList {
    private Node head; // The first node in the linked list.

    /**
     * Constructs an empty StudentLinkedList.
     */
    public StudentLinkedList() {
        this.head = null;
    }

    /**
     * Adds a student to the end of the linked list.
     *
     * @param student The Student object to add.
     */
    public void addStudent(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    /**
     * Displays the details of all students in the linked list.
     * If the list is empty, it prints a message indicating that.
     */
    public void displayAllStudents() {
        // Check if the list is empty.
        if (head == null) {
            System.out.println("No students in the list.");
            return;
        }

        Node currentNode = head;
        // Traverse the list and display each student's details.
        while (currentNode != null) {
            currentNode.student.displayStudentDetails();
            currentNode = currentNode.next; // Move to the next node
        }
    }

    /**
     * Searches for a student by their ID using a linear search.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        Node currentNode = head;
        // Traverse the list to find the student with the matching ID.
        while (currentNode != null) {
            if (currentNode.student.getId() == id) {
                return currentNode.student; // Return the student if ID matches.
            }
            currentNode = currentNode.next; // Move to the next node.
        }
        return null; // Return null if the student is not found.
    }

    // Note: The original code snippet was incomplete and only contained
    // the displayAllStudents and searchStudentById methods.
    // The Student class and its displayStudentDetails() and getId() methods
    // are assumed to exist and are not provided here.
    // The StudentBST class was also mentioned but not fully defined.
}

// Placeholder for the Student class, assuming it has getId() and displayStudentDetails() methods.
class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void displayStudentDetails() {
        System.out.println("Student ID: " + id + ", Name: " + name);
    }
}

/**
 * Binary Search Tree class to perform student search by ID.
 * This class is provided as a conceptual example based on the comment in the original code.
 * For this to be functional, it would need to be fully implemented with insert, search, etc.
 */
class StudentBST {
    private class TreeNode {
        Student student;
        TreeNode left, right;

        /**
         * Constructs a new TreeNode with the given Student.
         *
         * @param student The Student object to store in this node.
         */
        TreeNode(Student student) {
            this.student = student;
            this.left = null;
            this.right = null;
        }
    }

    private TreeNode root; // The root node of the BST.

    /**
     * Constructs an empty StudentBST.
     */
    public StudentBST() {
        this.root = null;
    }

    // --- Example of how search might work in a BST ---
    // This is a conceptual implementation and would require a full BST implementation
    // including insertion to be useful.

    /**
     * Searches for a student by their ID in the Binary Search Tree.
     * This method assumes the BST is properly constructed and ordered by student ID.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        return searchRecursive(root, id);
    }

    /**
     * Recursive helper method for searching a student by ID in the BST.
     *
     * @param node The current node being examined.
     * @param id   The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    private Student searchRecursive(TreeNode node, int id) {
        // Base case: If the node is null, the student is not found.
        if (node == null) {
            return null;
        }

        // If the current node's student ID matches the target ID, return the student.
        if (node.student.getId() == id) {
            return node.student;
        }

        // If the target ID is less than the current node's student ID, search in the left subtree.
        if (id < node.student.getId()) {
            return searchRecursive(node.left, id);
        }
        // Otherwise, search in the right subtree.
        else {
            return searchRecursive(node.right, id);
        }
    }

    // To make this BST fully functional, you would need methods like:
    // public void insert(Student student) { ... }
    // public void displayInOrder() { ... } // For displaying students in sorted order
}
```
```java
/**
 * Represents a node in the Binary Search Tree.
 * Each node stores a Student object and references to its left and right children.
 */
class TreeNode {
    Student student;
    TreeNode left;
    TreeNode right;

    /**
     * Constructs a new TreeNode with the given Student.
     *
     * @param student The Student object to be stored in this node.
     */
    public TreeNode(Student student) {
        this.student = student;
        this.left = null;
        this.right = null;
    }
}

/**
 * A Binary Search Tree (BST) implementation designed for efficient searching of Student objects
 * based on their unique IDs. This class allows for insertion of students into the BST.
 */
class StudentBST {

    private TreeNode root; // The root node of the Binary Search Tree.

    /**
     * Constructs an empty StudentBST.
     */
    public StudentBST() {
        this.root = null;
    }

    /**
     * Inserts a student into the binary search tree.
     * If the student's ID already exists, it will not be inserted again (as per BST properties).
     *
     * @param student The Student object to insert. Must not be null.
     * @throws IllegalArgumentException if the student is null.
     */
    public void insertStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        root = insertRecursive(root, student);
    }

    /**
     * Recursive helper method to insert a student into the BST.
     * It traverses the tree to find the correct position for the new student based on their ID.
     *
     * @param currentNode The current node being considered in the traversal.
     * @param student     The Student object to insert.
     * @return The root of the modified subtree.
     */
    private TreeNode insertRecursive(TreeNode currentNode, Student student) {
        // Base case: If the current node is null, we've found the insertion point.
        if (currentNode == null) {
            return new TreeNode(student);
        }

        // If the student's ID is less than the current node's student ID,
        // go to the left subtree.
        if (student.getId() < currentNode.student.getId()) {
            currentNode.left = insertRecursive(currentNode.left, student);
        }
        // If the student's ID is greater than the current node's student ID,
        // go to the right subtree.
        else if (student.getId() > currentNode.student.getId()) {
            currentNode.right = insertRecursive(currentNode.right, student);
        }
        // If the student's ID is equal to the current node's student ID,
        // do nothing (no duplicate IDs allowed in this BST structure).
        // The method will return the current node, effectively not changing the tree.

        // Return the (potentially modified) current node.
        return currentNode;
    }

    // Note: The original code only provided insertion functionality.
    // For a complete BST, methods like search, delete, inorder traversal, etc., would typically be included.
    // These are omitted here to strictly adhere to the "DO NOT CHANGE FUNCTIONALITY" requirement.
}

// Assuming a Student class exists with a getId() method.
// Example placeholder for the Student class:
class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}
```
```java
import java.util.Scanner;

/**
 * Represents a student with an ID and name.
 */
class Student {
    private int id;
    private String name;

    /**
     * Constructs a new Student object.
     *
     * @param id   The unique identifier for the student.
     * @param name The name of the student.
     */
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets the student's ID.
     *
     * @return The student's ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the student's name.
     *
     * @return The student's name.
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{" +
               "id=" + id +
               ", name='" + name + '\'' +
               '}';
    }
}

/**
 * Represents a node in the Binary Search Tree (BST).
 */
class TreeNode {
    Student student;
    TreeNode left;
    TreeNode right;

    /**
     * Constructs a new TreeNode.
     *
     * @param student The student data to be stored in this node.
     */
    public TreeNode(Student student) {
        this.student = student;
        this.left = null;
        this.right = null;
    }
}

/**
 * Implements a Binary Search Tree (BST) for storing and searching students by ID.
 */
class StudentBST {
    private TreeNode root;

    /**
     * Constructs an empty StudentBST.
     */
    public StudentBST() {
        this.root = null;
    }

    /**
     * Inserts a student into the BST.
     *
     * @param student The student to insert.
     */
    public void insert(Student student) {
        root = insertRecursive(root, student);
    }

    /**
     * Recursive helper method to insert a student into the BST.
     *
     * @param currentRoot The current root of the subtree.
     * @param student     The student to insert.
     * @return The new root of the subtree.
     */
    private TreeNode insertRecursive(TreeNode currentRoot, Student student) {
        // If the tree is empty, create a new node and return it as the root.
        if (currentRoot == null) {
            return new TreeNode(student);
        }

        // Compare the student's ID with the current node's student ID to decide insertion path.
        if (student.getId() < currentRoot.student.getId()) {
            currentRoot.left = insertRecursive(currentRoot.left, student);
        } else if (student.getId() > currentRoot.student.getId()) {
            currentRoot.right = insertRecursive(currentRoot.right, student);
        } else {
            // If student ID already exists, do nothing (or handle as per requirements, e.g., update).
            // For this implementation, we assume unique IDs and do not insert duplicates.
            System.out.println("Student with ID " + student.getId() + " already exists.");
        }

        // Return the (unchanged) currentRoot pointer.
        return currentRoot;
    }

    /**
     * Searches for a student by their ID using Binary Search.
     * This is the public interface for the search operation.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        return searchRecursive(root, id);
    }

    /**
     * Recursive helper method to search for a student by ID in the BST.
     *
     * @param currentNode The current node being examined.
     * @param id          The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    private Student searchRecursive(TreeNode currentNode, int id) {
        // Base case 1: If the current node is null, the student is not in the tree.
        if (currentNode == null) {
            return null;
        }

        // Base case 2: If the ID matches the current node's student ID, we found the student.
        if (id == currentNode.student.getId()) {
            return currentNode.student;
        }

        // Recursive step:
        // If the target ID is less than the current node's student ID, search in the left subtree.
        // Otherwise, search in the right subtree.
        return (id < currentNode.student.getId()) ? searchRecursive(currentNode.left, id) : searchRecursive(currentNode.right, id);
    }

    /**
     * Performs an in-order traversal of the BST to print students.
     * This is useful for verifying the BST's contents.
     */
    public void inorderTraversal() {
        System.out.println("--- Students in BST (In-order) ---");
        inorderTraversalRecursive(root);
        System.out.println("----------------------------------");
    }

    /**
     * Recursive helper method for in-order traversal.
     *
     * @param node The current node to visit.
     */
    private void inorderTraversalRecursive(TreeNode node) {
        if (node != null) {
            inorderTraversalRecursive(node.left);
            System.out.println(node.student);
            inorderTraversalRecursive(node.right);
        }
    }
}

/**
 * Represents a node in a singly linked list.
 */
class StudentNode {
    Student student;
    StudentNode next;

    /**
     * Constructs a new StudentNode.
     *
     * @param student The student data to be stored in this node.
     */
    public StudentNode(Student student) {
        this.student = student;
        this.next = null;
    }
}

/**
 * Implements a singly linked list for storing students.
 * This class is included for completeness but not directly used in the main menu's BST operations.
 */
class StudentLinkedList {
    private StudentNode head;

    /**
     * Constructs an empty StudentLinkedList.
     */
    public StudentLinkedList() {
        this.head = null;
    }

    /**
     * Adds a student to the end of the linked list.
     *
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        StudentNode newNode = new StudentNode(student);
        if (head == null) {
            head = newNode;
        } else {
            StudentNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    /**
     * Searches for a student by ID in the linked list.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        StudentNode current = head;
        while (current != null) {
            if (current.student.getId() == id) {
                return current.student;
            }
            current = current.next;
        }
        return null; // Student not found
    }

    /**
     * Prints all students in the linked list.
     */
    public void displayStudents() {
        if (head == null) {
            System.out.println("The student list is empty.");
            return;
        }
        System.out.println("--- Students in Linked List ---");
        StudentNode current = head;
        while (current != null) {
            System.out.println(current.student);
            current = current.next;
        }
        System.out.println("-------------------------------");
    }
}

/**
 * Main class to manage user interaction and menu for the Student Information System.
 * This class demonstrates the usage of the StudentBST.
 */
public class StudentInformationSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // StudentLinkedList studentList = new StudentLinkedList(); // Not used in the current menu flow
        StudentBST studentBST = new StudentBST(); // Using BST for student management

        int choice;
        do {
            printMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    addStudent(scanner, studentBST);
                    break;
                case 2:
                    searchStudent(scanner, studentBST);
                    break;
                case 3:
                    studentBST.inorderTraversal(); // Display students from BST
                    break;
                case 0:
                    System.out.println("Exiting Student Information System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    /**
     * Prints the main menu options to the console.
     */
    private static void printMenu() {
        System.out.println("\n--- Student Information System Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Display All Students (from BST)");
        System.out.println("0. Exit");
        System.out.println("-------------------------------------");
    }

    /**
     * Handles the process of adding a new student to the BST.
     *
     * @param scanner  The Scanner object for user input.
     * @param studentBST The StudentBST to add the student to.
     */
    private static void addStudent(Scanner scanner, StudentBST studentBST) {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        Student newStudent = new Student(id, name);
        studentBST.insert(newStudent);
        System.out.println("Student added successfully!");
    }

    /**
     * Handles the process of searching for a student by ID in the BST.
     *
     * @param scanner  The Scanner object for user input.
     * @param studentBST The StudentBST to search within.
     */
    private static void searchStudent(Scanner scanner, StudentBST studentBST) {
        System.out.println("\n--- Search Student by ID ---");
        System.out.print("Enter Student ID to search: ");
        int idToSearch = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        Student foundStudent = studentBST.searchStudentById(idToSearch);

        if (foundStudent != null) {
            System.out.println("Student Found: " + foundStudent);
        } else {
            System.out.println("Student with ID " + idToSearch + " not found.");
        }
    }
}
```
```java
import java.util.Scanner;

/**
 * This class represents the main application for the Student Information System.
 * It handles user interaction, displays menus, and delegates operations to
 * appropriate data structures.
 */
public class StudentInformationSystem {

    // Scanner for user input
    private static final Scanner scanner = new Scanner(System.in);

    // Placeholder for student data structures (e.g., LinkedList, BST)
    // In a real application, these would be initialized and managed here.
    // For this refactoring, we'll assume they exist and are accessible.

    /**
     * The main entry point of the Student Information System application.
     * It continuously displays a menu to the user and processes their choices
     * until the user chooses to exit.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            running = processUserChoice(choice);
        }
        System.out.println("Exiting Student Information System. Goodbye!");
        scanner.close(); // Close the scanner when the application exits
    }

    /**
     * Displays the main menu options to the user.
     */
    private static void displayMenu() {
        System.out.println("\n--- Student Information System ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID (LinkedList)");
        System.out.println("4. Search Student by ID (BST)");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    /**
     * Reads and validates the user's menu choice.
     *
     * @return The integer representing the user's choice.
     */
    private static int getUserChoice() {
        int choice = -1; // Initialize with an invalid choice
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character left by nextInt()
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume the invalid input
            scanner.nextLine(); // Consume the newline character
        }
        return choice;
    }

    /**
     * Processes the user's menu choice and executes the corresponding action.
     *
     * @param choice The integer representing the user's choice.
     * @return true if the application should continue running, false if it should exit.
     */
    private static boolean processUserChoice(int choice) {
        switch (choice) {
            case 1:
                // TODO: Implement addStudent() functionality
                System.out.println("Add Student functionality not yet implemented.");
                break;
            case 2:
                // TODO: Implement viewAllStudents() functionality
                System.out.println("View All Students functionality not yet implemented.");
                break;
            case 3:
                // TODO: Implement searchStudentByIdLinkedList() functionality
                System.out.println("Search Student by ID (LinkedList) functionality not yet implemented.");
                break;
            case 4:
                // TODO: Implement searchStudentByIdBST() functionality
                System.out.println("Search Student by ID (BST) functionality not yet implemented.");
                break;
            case 5:
                return false; // Signal to exit the loop
            default:
                System.out.println("Invalid choice. Please select a valid option.");
                break;
        }
        return true; // Continue running the loop
    }

    // Placeholder methods for actual operations.
    // These would interact with your student data structures.

    // private static void addStudent() { ... }
    // private static void viewAllStudents() { ... }
    // private static void searchStudentByIdLinkedList() { ... }
    // private static void searchStudentByIdBST() { ... }
}
```
```java
/**
 * Handles the logic for adding a new student to the system.
 * This includes collecting student details from the user and
 * adding the student to both a list and a binary search tree.
 *
 * @param scanner     The Scanner object used for user input.
 * @param studentList The data structure holding all students in a list format.
 * @param studentBST  The data structure holding students in a binary search tree format.
 */
public void addStudent(Scanner scanner, StudentList studentList, StudentBST studentBST) {
    // Prompt user for student ID and read input
    System.out.print("Enter Student ID: ");
    int id = scanner.nextInt();
    scanner.nextLine(); // Consume the newline character left by nextInt()

    // Prompt user for student name and read input
    System.out.print("Enter Student Name: ");
    String name = scanner.nextLine();

    // Prompt user for student department and read input
    System.out.print("Enter Department: ");
    String department = scanner.nextLine();

    // Prompt user for student grade and read input
    System.out.print("Enter Grade: ");
    double grade = scanner.nextDouble();
    scanner.nextLine(); // Consume the newline character left by nextDouble()

    // Create a new Student object with the collected details
    Student student = new Student(id, name, department, grade);

    // Add the new student to the student list
    studentList.addStudent(student);

    // Insert the new student into the binary search tree
    studentBST.insertStudent(student);

    // Confirm successful addition to the user
    System.out.println("Student added successfully!");
}

// Example usage within a switch statement (assuming 'choice' is defined elsewhere)
/*
switch (choice) {
    case 1:
        addStudent(scanner, studentList, studentBST); // Call the refactored method
        break;
    case 2:
        // View all students logic
        break;
    // ... other cases
}
*/
```
```java
import java.util.Scanner;

/**
 * Represents a student with an ID and name.
 */
class Student {
    private int studentId;
    private String studentName;

    /**
     * Constructs a new Student object.
     *
     * @param studentId   The unique identifier for the student.
     * @param studentName The name of the student.
     */
    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    /**
     * Gets the student's ID.
     *
     * @return The student ID.
     */
    public int getStudentId() {
        return studentId;
    }

    /**
     * Gets the student's name.
     *
     * @return The student's name.
     */
    public String getStudentName() {
        return studentName;
    }

    /**
     * Displays the details of the student.
     */
    public void displayStudentDetails() {
        System.out.println("Student ID: " + studentId + ", Name: " + studentName);
    }

    @Override
    public String toString() {
        return "Student{" +
               "studentId=" + studentId +
               ", studentName='" + studentName + '\'' +
               '}';
    }
}

/**
 * A simple implementation of a singly linked list to store students.
 */
class StudentLinkedList {
    private Node head;

    private static class Node {
        Student student;
        Node next;

        Node(Student student) {
            this.student = student;
            this.next = null;
        }
    }

    /**
     * Adds a new student to the end of the linked list.
     *
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    /**
     * Displays all students in the linked list.
     */
    public void displayAllStudents() {
        if (head == null) {
            System.out.println("No students in the list.");
            return;
        }
        Node current = head;
        while (current != null) {
            current.student.displayStudentDetails();
            current = current.next;
        }
    }

    /**
     * Searches for a student by their ID in the linked list.
     *
     * @param studentId The ID of the student to search for.
     * @return The found Student object, or null if not found.
     */
    public Student searchStudentById(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.student.getStudentId() == studentId) {
                return current.student;
            }
            current = current.next;
        }
        return null; // Student not found
    }
}

/**
 * A simple implementation of a Binary Search Tree to store students, ordered by student ID.
 */
class StudentBST {
    private Node root;

    private static class Node {
        Student student;
        Node left;
        Node right;

        Node(Student student) {
            this.student = student;
            this.left = null;
            this.right = null;
        }
    }

    /**
     * Inserts a student into the BST.
     *
     * @param student The student to insert.
     */
    public void insert(Student student) {
        root = insertRec(root, student);
    }

    /**
     * Recursive helper method to insert a student into the BST.
     *
     * @param currentRoot The current root of the subtree.
     * @param student     The student to insert.
     * @return The new root of the subtree.
     */
    private Node insertRec(Node currentRoot, Student student) {
        if (currentRoot == null) {
            return new Node(student);
        }

        if (student.getStudentId() < currentRoot.student.getStudentId()) {
            currentRoot.left = insertRec(currentRoot.left, student);
        } else if (student.getStudentId() > currentRoot.student.getStudentId()) {
            currentRoot.right = insertRec(currentRoot.right, student);
        } else {
            // Student with this ID already exists, do nothing or handle as needed
            System.out.println("Student with ID " + student.getStudentId() + " already exists.");
        }
        return currentRoot;
    }

    /**
     * Searches for a student by their ID in the BST.
     *
     * @param studentId The ID of the student to search for.
     * @return The found Student object, or null if not found.
     */
    public Student searchById(int studentId) {
        return searchRec(root, studentId);
    }

    /**
     * Recursive helper method to search for a student by ID in the BST.
     *
     * @param currentRoot The current root of the subtree.
     * @param studentId   The ID of the student to search for.
     * @return The found Student object, or null if not found.
     */
    private Student searchRec(Node currentRoot, int studentId) {
        if (currentRoot == null) {
            return null; // Student not found
        }

        if (studentId == currentRoot.student.getStudentId()) {
            return currentRoot.student;
        }

        if (studentId < currentRoot.student.getStudentId()) {
            return searchRec(currentRoot.left, studentId);
        } else {
            return searchRec(currentRoot.right, studentId);
        }
    }

    /**
     * Performs an in-order traversal of the BST to display all students.
     */
    public void displayAllStudentsInOrder() {
        if (root == null) {
            System.out.println("No students in the BST.");
            return;
        }
        System.out.println("All Students (BST In-Order):");
        inOrderTraversal(root);
    }

    /**
     * Recursive helper method for in-order traversal.
     *
     * @param node The current node to visit.
     */
    private void inOrderTraversal(Node node) {
        if (node != null) {
            inOrderTraversal(node.left);
            node.student.displayStudentDetails();
            inOrderTraversal(node.right);
        }
    }
}

/**
 * Main class to manage student operations.
 */
public class StudentManagementSystem {

    private static StudentLinkedList studentList = new StudentLinkedList();
    private static StudentBST studentBST = new StudentBST();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            printMenu();
            choice = getUserChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentByIdLinkedList();
                    break;
                case 4:
                    searchStudentByIdBST();
                    break;
                case 5:
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        } while (choice != 5);

        scanner.close(); // Close the scanner when the application exits
    }

    /**
     * Prints the main menu options to the console.
     */
    private static void printMenu() {
        System.out.println("\n--- Student Management System ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students (LinkedList)");
        System.out.println("3. Search Student by ID (LinkedList)");
        System.out.println("4. Search Student by ID (BST)");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Reads the user's menu choice from the console.
     *
     * @return The integer representing the user's choice.
     */
    private static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume the invalid input
            System.out.print("Enter your choice: ");
        }
        return scanner.nextInt();
    }

    /**
     * Handles the process of adding a new student.
     */
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        Student newStudent = new Student(id, name);
        studentList.addStudent(newStudent);
        studentBST.insert(newStudent); // Add to BST as well
        System.out.println("Student added successfully!");
    }

    /**
     * Handles the process of viewing all students from the LinkedList.
     */
    private static void viewAllStudents() {
        System.out.println("\n--- All Students (LinkedList) ---");
        studentList.displayAllStudents();
    }

    /**
     * Handles the process of searching for a student by ID using the LinkedList.
     */
    private static void searchStudentByIdLinkedList() {
        System.out.println("\n--- Search Student by ID (LinkedList) ---");
        System.out.print("Enter Student ID to search: ");
        int searchId = scanner.nextInt();

        Student foundStudent = studentList.searchStudentById(searchId);
        if (foundStudent != null) {
            foundStudent.displayStudentDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    /**
     * Handles the process of searching for a student by ID using the Binary Search Tree.
     */
    private static void searchStudentByIdBST() {
        System.out.println("\n--- Search Student by ID (BST) ---");
        System.out.print("Enter Student ID to search: ");
        int searchId = scanner.nextInt();

        Student foundStudent = studentBST.searchById(searchId);
        if (foundStudent != null) {
            foundStudent.displayStudentDetails();
        } else {
            System.out.println("Student not found!");
        }
    }
}
```
```java
import java.util.Scanner;

/**
 * Represents a student with an ID and name.
 */
class Student {
    private int studentId;
    private String studentName;

    /**
     * Constructs a new Student object.
     *
     * @param studentId   The unique identifier for the student.
     * @param studentName The name of the student.
     */
    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    /**
     * Gets the student's ID.
     *
     * @return The student ID.
     */
    public int getStudentId() {
        return studentId;
    }

    /**
     * Gets the student's name.
     *
     * @return The student's name.
     */
    public String getStudentName() {
        return studentName;
    }

    /**
     * Displays the details of the student.
     */
    public void displayStudentDetails() {
        System.out.println("Student ID: " + studentId + ", Name: " + studentName);
    }

    @Override
    public String toString() {
        return "Student{" +
               "studentId=" + studentId +
               ", studentName='" + studentName + '\'' +
               '}';
    }
}

/**
 * Node for the Binary Search Tree.
 */
class BSTNode {
    Student student;
    BSTNode left;
    BSTNode right;

    /**
     * Constructs a new BSTNode.
     *
     * @param student The student data to store in the node.
     */
    public BSTNode(Student student) {
        this.student = student;
        this.left = null;
        this.right = null;
    }
}

/**
 * Binary Search Tree implementation for storing and searching students by ID.
 */
class StudentBST {
    private BSTNode root;

    /**
     * Constructs an empty StudentBST.
     */
    public StudentBST() {
        this.root = null;
    }

    /**
     * Inserts a student into the BST.
     *
     * @param student The student to insert.
     */
    public void insert(Student student) {
        root = insertRec(root, student);
    }

    /**
     * Recursive helper method for inserting a student.
     *
     * @param currentNode The current node being considered.
     * @param student     The student to insert.
     * @return The root of the modified subtree.
     */
    private BSTNode insertRec(BSTNode currentNode, Student student) {
        if (currentNode == null) {
            return new BSTNode(student);
        }

        if (student.getStudentId() < currentNode.student.getStudentId()) {
            currentNode.left = insertRec(currentNode.left, student);
        } else if (student.getStudentId() > currentNode.student.getStudentId()) {
            currentNode.right = insertRec(currentNode.right, student);
        }
        // If studentId is equal, we don't insert duplicates or handle updates here.
        return currentNode;
    }

    /**
     * Searches for a student by their ID in the BST.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        return searchRec(root, id);
    }

    /**
     * Recursive helper method for searching a student by ID.
     *
     * @param currentNode The current node being considered.
     * @param id          The ID to search for.
     * @return The Student object if found, otherwise null.
     */
    private Student searchRec(BSTNode currentNode, int id) {
        if (currentNode == null) {
            return null; // Student not found
        }

        if (id == currentNode.student.getStudentId()) {
            return currentNode.student; // Student found
        }

        if (id < currentNode.student.getStudentId()) {
            return searchRec(currentNode.left, id); // Search in the left subtree
        } else {
            return searchRec(currentNode.right, id); // Search in the right subtree
        }
    }

    /**
     * Performs an in-order traversal of the BST to display all students.
     */
    public void displayAllStudents() {
        System.out.println("--- All Students (BST) ---");
        inOrderTraversal(root);
        System.out.println("--------------------------");
    }

    /**
     * Recursive helper method for in-order traversal.
     *
     * @param node The current node to process.
     */
    private void inOrderTraversal(BSTNode node) {
        if (node != null) {
            inOrderTraversal(node.left);
            node.student.displayStudentDetails();
            inOrderTraversal(node.right);
        }
    }
}

/**
 * Main class to run the student management system.
 */
public class StudentManagementSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentBST studentBST = new StudentBST();

    public static void main(String[] args) {
        runMenu();
    }

    /**
     * Displays the main menu and handles user input for program operations.
     */
    private static void runMenu() {
        int choice;
        do {
            displayMenu();
            choice = getUserChoice();
            processChoice(choice);
        } while (choice != 5);
    }

    /**
     * Displays the available options to the user.
     */
    private static void displayMenu() {
        System.out.println("\n--- Student Management System ---");
        System.out.println("1. Add Student (BST)");
        System.out.println("2. Display All Students (BST)");
        System.out.println("3. Search Student by Name (Not Implemented in BST)");
        System.out.println("4. Search Student by ID (BST)");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Gets the user's menu choice.
     *
     * @return The integer representing the user's choice.
     */
    private static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume the invalid input
            System.out.print("Enter your choice: ");
        }
        return scanner.nextInt();
    }

    /**
     * Processes the user's menu choice and performs the corresponding action.
     *
     * @param choice The user's selected menu option.
     */
    private static void processChoice(int choice) {
        switch (choice) {
            case 1:
                addStudent();
                break;
            case 2:
                studentBST.displayAllStudents();
                break;
            case 3:
                System.out.println("Search by Name is not implemented for the BST in this example.");
                break;
            case 4:
                searchStudentById();
                break;
            case 5:
                exitProgram();
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    /**
     * Handles the process of adding a new student to the BST.
     */
    private static void addStudent() {
        System.out.println("\n--- Add New Student (BST) ---");
        System.out.print("Enter Student ID: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a numeric ID.");
            scanner.next();
            System.out.print("Enter Student ID: ");
        }
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        Student newStudent = new Student(id, name);
        studentBST.insert(newStudent);
        System.out.println("Student added successfully!");
    }

    /**
     * Handles the process of searching for a student by ID in the BST.
     */
    private static void searchStudentById() {
        System.out.print("Enter Student ID to search (BST): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a numeric ID.");
            scanner.next();
            System.out.print("Enter Student ID to search (BST): ");
        }
        int searchId = scanner.nextInt();

        Student foundStudent = studentBST.searchStudentById(searchId);
        if (foundStudent != null) {
            foundStudent.displayStudentDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    /**
     * Handles the program exit, closing resources and terminating the application.
     */
    private static void exitProgram() {
        System.out.println("Exiting...");
        scanner.close();
        System.exit(0);
    }
}
```
