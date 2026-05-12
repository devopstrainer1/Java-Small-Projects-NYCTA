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

    // --- Getter Methods ---

    /**
     * Gets the ID of the student.
     *
     * @return The student's ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the name of the student.
     *
     * @return The student's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the department of the student.
     *
     * @return The student's department.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Gets the grade of the student.
     *
     * @return The student's grade.
     */
    public double getGrade() {
        return grade;
    }

    // --- Setter Methods ---

    /**
     * Sets the ID of the student.
     *
     * @param id The new ID for the student.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Sets the name of the student.
     *
     * @param name The new name for the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the department of the student.
     *
     * @param department The new department for the student.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Sets the grade of the student.
     *
     * @param grade The new grade for the student.
     */
    public void setGrade(double grade) {
        this.grade = grade;
    }

    /**
     * Returns a string representation of the Student object.
     * This method is useful for displaying student information.
     *
     * @return A formatted string containing the student's details.
     */
    @Override
    public String toString() {
        return "Student{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", department='" + department + '\'' +
               ", grade=" + grade +
               '}';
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
     * Initializes the student list and the scanner for user input.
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
     */
    public void searchStudentById() {
        System.out.println("\n--- Search Student by ID ---");
        System.out.print("Enter Student ID to search: ");
        int searchId = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        Student foundStudent = null;
        for (Student student : students) {
            if (student.getId() == searchId) {
                foundStudent = student;
                break;
            }
        }

        if (foundStudent != null) {
            System.out.println("Student found: " + foundStudent);
        } else {
            System.out.println("Student with ID " + searchId + " not found.");
        }
    }

    /**
     * Updates an existing student's record by their ID.
     * Prompts the user for an ID, then for new details to update.
     */
    public void updateStudent() {
        System.out.println("\n--- Update Student Record ---");
        System.out.print("Enter Student ID to update: ");
        int updateId = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        Student studentToUpdate = null;
        for (Student student : students) {
            if (student.getId() == updateId) {
                studentToUpdate = student;
                break;
            }
        }

        if (studentToUpdate != null) {
            System.out.println("Enter new details for Student ID " + updateId + ":");

            System.out.print("Enter new Name: ");
            studentToUpdate.setName(scanner.nextLine());

            System.out.print("Enter new Department: ");
            studentToUpdate.setDepartment(scanner.nextLine());

            System.out.print("Enter new Grade: ");
            studentToUpdate.setGrade(scanner.nextDouble());
            scanner.nextLine(); // Consume newline character

            System.out.println("Student record updated successfully!");
        } else {
            System.out.println("Student with ID " + updateId + " not found.");
        }
    }

    /**
     * Deletes a student record by their ID.
     * Prompts the user for an ID and removes the student if found.
     */
    public void deleteStudent() {
        System.out.println("\n--- Delete Student Record ---");
        System.out.print("Enter Student ID to delete: ");
        int deleteId = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        Student studentToDelete = null;
        for (Student student : students) {
            if (student.getId() == deleteId) {
                studentToDelete = student;
                break;
            }
        }

        if (studentToDelete != null) {
            students.remove(studentToDelete);
            System.out.println("Student with ID " + deleteId + " deleted successfully!");
        } else {
            System.out.println("Student with ID " + deleteId + " not found.");
        }
    }

    /**
     * Closes the scanner to release system resources.
     * This should be called when the application is exiting.
     */
    public void closeScanner() {
        scanner.close();
    }
}

/**
 * The main class that runs the Student Information System.
 * It provides a menu-driven interface for user interaction.
 */
public class StudentInformationSystem {

    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();
        Scanner mainScanner = new Scanner(System.in); // Scanner for the main menu

        int choice;
        do {
            // Display menu options
            System.out.println("\n===== Student Information System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            // Input validation for choice
            while (!mainScanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                System.out.print("Enter your choice: ");
                mainScanner.next(); // Consume the invalid input
            }
            choice = mainScanner.nextInt();
            mainScanner.nextLine(); // Consume the newline character

            // Process user's choice
            switch (choice) {
                case 1:
                    system.addStudent();
                    break;
                case 2:
                    system.viewAllStudents();
                    break;
                case 3:
                    system.searchStudentById();
                    break;
                case 4:
                    system.updateStudent();
                    break;
                case 5:
                    system.deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting Student Information System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }
        } while (choice != 6);

        // Close the scanner when the program exits
        system.closeScanner();
        mainScanner.close();
    }
}
```
```java
/**
 * Represents a student with their personal and academic information.
 */
class Student {
    private String name;
    private String department;
    private double grade;
    // Assuming 'id' is a field that exists in the original context but is not shown.
    // If 'id' is not a field, it should be removed or handled appropriately.
    private String id; // Placeholder for the ID field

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
     * Gets the name of the student.
     *
     * @return The student's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the student.
     *
     * @param name The new name for the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the department of the student.
     *
     * @return The student's department.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department of the student.
     *
     * @param department The new department for the student.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Gets the grade of the student.
     *
     * @return The student's grade.
     */
    public double getGrade() {
        return grade;
    }

    /**
     * Sets the grade of the student.
     *
     * @param grade The new grade for the student.
     */
    public void setGrade(double grade) {
        this.grade = grade;
    }

    /**
     * Gets the ID of the student.
     *
     * @return The student's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the student.
     *
     * @param id The new ID for the student.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Displays the student's information to the console.
     */
    public void displayStudentDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department + ", Grade: " + grade);
    }
}

/**
 * A singly linked list implementation to store and manage Student objects.
 */
class StudentLinkedList {

    /**
     * Represents a node in the linked list, holding a Student object and a reference to the next node.
     */
    private class Node {
        Student student; // The student data stored in this node
        Node next;       // Reference to the next node in the list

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

    private Node head; // The first node in the linked list. If null, the list is empty.

    /**
     * Constructs an empty StudentLinkedList.
     */
    public StudentLinkedList() {
        this.head = null; // Initialize the list as empty
    }

    // --- Methods for managing the linked list would go here ---
    // For example:
    // public void addStudent(Student student) { ... }
    // public Student findStudentById(String id) { ... }
    // public boolean removeStudentById(String id) { ... }
    // public void displayAllStudents() { ... }
}
```
```java
/**
 * Represents a node in a singly linked list, storing a Student object.
 */
class Node {
    // The student data stored in this node.
    private Student student;
    // A reference to the next node in the list, or null if this is the last node.
    private Node next;

    /**
     * Constructs a new Node with the given Student.
     *
     * @param student The Student object to be stored in this node.
     */
    public Node(Student student) {
        this.student = student;
        this.next = null; // Initially, the new node does not point to any other node.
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
 * Represents a singly linked list of Student objects.
 */
class StudentLinkedList {
    // The first node in the linked list. If the list is empty, head is null.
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

    // --- Other methods for the linked list would go here ---
    // For example:
    // public Student getStudent(int index) { ... }
    // public boolean removeStudent(Student student) { ... }
    // public int size() { ... }
    // public void displayList() { ... }
}

// Assuming a Student class exists, for example:
class Student {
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
     * This method iterates through the linked list, comparing each student's ID
     * with the target ID.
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
}

/**
 * Represents a student with an ID and name.
 * This is a placeholder class, assuming it has at least getId() and displayStudentDetails() methods.
 */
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

    public void displayStudentDetails() {
        System.out.println("Student ID: " + id + ", Name: " + name);
    }
}

/**
 * Represents a node in a Binary Search Tree for students.
 */
class TreeNode {
    Student student;
    TreeNode left;
    TreeNode right;

    /**
     * Constructs a new TreeNode with the given Student.
     *
     * @param student The Student object to store in this node.
     */
    public TreeNode(Student student) {
        this.student = student;
        this.left = null;
        this.right = null;
    }
}

/**
 * Binary Search Tree class to perform efficient student search by ID.
 * Assumes students are inserted into the BST in a way that maintains the BST property
 * (e.g., by ID).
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
     * Inserts a student into the Binary Search Tree.
     * The BST property is maintained based on the student's ID.
     *
     * @param student The Student object to insert.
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
    private TreeNode insertRec(TreeNode currentRoot, Student student) {
        // If the tree/subtree is empty, create a new node and return it.
        if (currentRoot == null) {
            return new TreeNode(student);
        }

        // Compare the student's ID with the current node's student ID.
        if (student.getId() < currentRoot.student.getId()) {
            // If the new student's ID is smaller, go to the left subtree.
            currentRoot.left = insertRec(currentRoot.left, student);
        } else if (student.getId() > currentRoot.student.getId()) {
            // If the new student's ID is larger, go to the right subtree.
            currentRoot.right = insertRec(currentRoot.right, student);
        } else {
            // If the ID is the same, we can choose to update or ignore.
            // For this example, we'll assume no duplicates or handle them as needed.
            // Here, we'll just return the current node without inserting.
            return currentRoot;
        }

        // Return the (unchanged) node pointer.
        return currentRoot;
    }

    /**
     * Searches for a student by their ID in the Binary Search Tree.
     * This method leverages the BST's ordered structure for efficient searching.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        return searchRec(root, id);
    }

    /**
     * Recursive helper method to search for a student by ID in the BST.
     *
     * @param currentNode The current node being examined.
     * @param id          The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    private Student searchRec(TreeNode currentNode, int id) {
        // Base case: If the current node is null, the student is not in the tree.
        if (currentNode == null) {
            return null;
        }

        // Compare the target ID with the current node's student ID.
        if (id == currentNode.student.getId()) {
            // If the IDs match, we found the student.
            return currentNode.student;
        } else if (id < currentNode.student.getId()) {
            // If the target ID is smaller, search in the left subtree.
            return searchRec(currentNode.left, id);
        } else {
            // If the target ID is larger, search in the right subtree.
            return searchRec(currentNode.right, id);
        }
    }

    /**
     * Displays all students in the BST in an in-order traversal.
     * This will print students in ascending order of their IDs.
     */
    public void displayAllStudents() {
        if (root == null) {
            System.out.println("No students in the BST.");
            return;
        }
        System.out.println("Students in BST (in-order):");
        inOrderTraversal(root);
    }

    /**
     * Performs an in-order traversal of the BST to display student details.
     *
     * @param node The current node in the traversal.
     */
    private void inOrderTraversal(TreeNode node) {
        if (node != null) {
            inOrderTraversal(node.left); // Traverse left subtree
            node.student.displayStudentDetails(); // Visit current node
            inOrderTraversal(node.right); // Traverse right subtree
        }
    }
}
```
```java
/**
 * Represents a student with an ID and name.
 * This class is assumed to be defined elsewhere and is used by StudentBST.
 */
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

/**
 * A Binary Search Tree (BST) implementation for efficiently searching students by their ID.
 * Each node in the tree stores a Student object. The BST is ordered based on the student's ID.
 */
public class StudentBST {

    /**
     * Represents a node within the Binary Search Tree.
     * Each node holds a Student object and references to its left and right children.
     */
    private class TreeNode {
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

    // The root node of the Binary Search Tree.
    private TreeNode root;

    /**
     * Constructs an empty StudentBST.
     */
    public StudentBST() {
        this.root = null;
    }

    /**
     * Inserts a student into the binary search tree.
     * The insertion is performed recursively, maintaining the BST property
     * where all student IDs in the left subtree are less than the current node's ID,
     * and all student IDs in the right subtree are greater.
     *
     * @param student The Student object to insert.
     */
    public void insertStudent(Student student) {
        if (student == null) {
            // Optionally, throw an exception or log a warning for null student insertion.
            System.err.println("Attempted to insert a null student. Operation ignored.");
            return;
        }
        root = insertRecursive(root, student);
    }

    /**
     * Recursive helper method to insert a student into the BST.
     *
     * @param currentNode The current node being considered for insertion.
     * @param student     The student to insert.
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
        // we typically do not insert duplicates in a standard BST.
        // This implementation implicitly handles duplicates by not inserting them.
        // If duplicate handling is required (e.g., updating existing student or allowing duplicates),
        // this logic would need to be adjusted.

        // Return the (potentially updated) current node.
        return currentNode;
    }

    // --- Additional methods for BST functionality (e.g., search, delete, traversal) can be added here ---

    /**
     * Searches for a student by their ID in the binary search tree.
     *
     * @param studentId The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudent(int studentId) {
        return searchRecursive(root, studentId);
    }

    /**
     * Recursive helper method to search for a student by ID.
     *
     * @param currentNode The current node being examined.
     * @param studentId   The ID of the student to find.
     * @return The Student object if found, otherwise null.
     */
    private Student searchRecursive(TreeNode currentNode, int studentId) {
        // Base case 1: If the current node is null, the student is not in the tree.
        if (currentNode == null) {
            return null;
        }

        // Base case 2: If the current node's student ID matches the target ID, we found it.
        if (studentId == currentNode.student.getId()) {
            return currentNode.student;
        }

        // If the target ID is less than the current node's ID, search in the left subtree.
        if (studentId < currentNode.student.getId()) {
            return searchRecursive(currentNode.left, studentId);
        }
        // If the target ID is greater than the current node's ID, search in the right subtree.
        else {
            return searchRecursive(currentNode.right, studentId);
        }
    }

    /**
     * Performs an in-order traversal of the BST and prints the students.
     * This is useful for verifying the BST's structure and content.
     */
    public void inorderTraversal() {
        System.out.println("In-order Traversal:");
        inorderRecursive(root);
        System.out.println();
    }

    /**
     * Recursive helper method for in-order traversal.
     *
     * @param currentNode The current node to visit.
     */
    private void inorderRecursive(TreeNode currentNode) {
        if (currentNode != null) {
            inorderRecursive(currentNode.left);
            System.out.print(currentNode.student + " ");
            inorderRecursive(currentNode.right);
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
        return "Student{id=" + id + ", name='" + name + "'}";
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
     * @param currentNode The current node being considered.
     * @param student     The student to insert.
     * @return The root of the modified subtree.
     */
    private TreeNode insertRecursive(TreeNode currentNode, Student student) {
        // If the tree is empty or we've reached a leaf node, create a new node
        if (currentNode == null) {
            return new TreeNode(student);
        }

        // Compare student IDs to decide whether to go left or right
        if (student.getId() < currentNode.student.getId()) {
            currentNode.left = insertRecursive(currentNode.left, student);
        } else if (student.getId() > currentNode.student.getId()) {
            currentNode.right = insertRecursive(currentNode.right, student);
        }
        // If student ID is the same, we can choose to ignore or update (here, we ignore duplicates)

        return currentNode; // Return the unchanged node pointer
    }

    /**
     * Searches for a student by their ID using Binary Search.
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
     * @param id          The ID of the student to find.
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
        if (id < currentNode.student.getId()) {
            return searchRecursive(currentNode.left, id);
        } else {
            return searchRecursive(currentNode.right, id);
        }
    }

    /**
     * Performs an in-order traversal of the BST to retrieve all students.
     * This is useful for displaying all students in sorted order.
     *
     * @return A list of all students in the BST.
     */
    public java.util.List<Student> getAllStudents() {
        java.util.List<Student> studentList = new java.util.ArrayList<>();
        inOrderTraversal(root, studentList);
        return studentList;
    }

    /**
     * Recursive helper method for in-order traversal.
     *
     * @param currentNode The current node being visited.
     * @param studentList The list to add students to.
     */
    private void inOrderTraversal(TreeNode currentNode, java.util.List<Student> studentList) {
        if (currentNode != null) {
            inOrderTraversal(currentNode.left, studentList);
            studentList.add(currentNode.student);
            inOrderTraversal(currentNode.right, studentList);
        }
    }
}

/**
 * Represents a node in a singly linked list.
 */
class Node {
    Student student;
    Node next;

    /**
     * Constructs a new Node.
     *
     * @param student The student data to be stored in this node.
     */
    public Node(Student student) {
        this.student = student;
        this.next = null;
    }
}

/**
 * Implements a singly linked list for storing students.
 * This class is provided for context but might not be directly used in the main logic
 * if the BST is the primary data structure.
 */
class StudentLinkedList {
    private Node head;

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
     * Searches for a student by ID in the linked list.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        Node current = head;
        while (current != null) {
            if (current.student.getId() == id) {
                return current.student;
            }
            current = current.next;
        }
        return null; // Student not found
    }

    /**
     * Displays all students in the linked list.
     */
    public void displayAllStudents() {
        if (head == null) {
            System.out.println("The student list is empty.");
            return;
        }
        Node current = head;
        System.out.println("--- All Students (Linked List) ---");
        while (current != null) {
            System.out.println(current.student);
            current = current.next;
        }
        System.out.println("----------------------------------");
    }
}

/**
 * Main class to manage user interaction and the student information system.
 */
public class StudentInformationSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Using StudentBST as the primary data structure for student management
        StudentBST studentBST = new StudentBST();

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
                    displayAllStudents(studentBST);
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
        System.out.println("3. Display All Students");
        System.out.println("0. Exit");
        System.out.println("-------------------------------------");
    }

    /**
     * Handles the process of adding a new student to the system.
     *
     * @param scanner    The Scanner object for user input.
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
     * Handles the process of searching for a student by ID.
     *
     * @param scanner    The Scanner object for user input.
     * @param studentBST The StudentBST to search within.
     */
    private static void searchStudent(Scanner scanner, StudentBST studentBST) {
        System.out.println("\n--- Search Student by ID ---");
        System.out.print("Enter Student ID to search: ");
        int idToSearch = scanner.nextInt();

        Student foundStudent = studentBST.searchStudentById(idToSearch);

        if (foundStudent != null) {
            System.out.println("Student Found: " + foundStudent);
        } else {
            System.out.println("Student with ID " + idToSearch + " not found.");
        }
    }

    /**
     * Displays all students currently in the system.
     *
     * @param studentBST The StudentBST containing the students.
     */
    private static void displayAllStudents(StudentBST studentBST) {
        System.out.println("\n--- All Students in BST ---");
        java.util.List<Student> allStudents = studentBST.getAllStudents();

        if (allStudents.isEmpty()) {
            System.out.println("The student database is empty.");
        } else {
            for (Student student : allStudents) {
                System.out.println(student);
            }
        }
        System.out.println("---------------------------");
    }
}
```
```java
import java.util.Scanner;

/**
 * This class represents the main entry point for the Student Information System.
 * It handles user interaction, displays the menu, and delegates operations
 * to appropriate data structures and methods.
 */
public class StudentInformationSystem {

    // Scanner for reading user input
    private static Scanner scanner = new Scanner(System.in);

    // Placeholder for student data structures (e.g., LinkedList, BST)
    // In a real application, these would be initialized and managed here.
    // For this refactoring, we'll assume they exist and are accessible.

    /**
     * The main method that starts the Student Information System.
     * It continuously displays the menu and processes user choices until the user exits.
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
        scanner.close(); // Close the scanner when the application exits
        System.out.println("Exiting Student Information System. Goodbye!");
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
     * Reads and returns the user's menu choice.
     * Handles potential input errors by prompting again if necessary.
     *
     * @return The integer representing the user's choice.
     */
    private static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume the invalid input
            System.out.print("Choose an option: ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character left by nextInt()
        return choice;
    }

    /**
     * Processes the user's chosen option and performs the corresponding action.
     *
     * @param choice The integer representing the user's choice.
     * @return true if the system should continue running, false if the user chose to exit.
     */
    private static boolean processUserChoice(int choice) {
        switch (choice) {
            case 1:
                // Call method to add student
                System.out.println("Add Student functionality not implemented in this refactoring.");
                break;
            case 2:
                // Call method to view all students
                System.out.println("View All Students functionality not implemented in this refactoring.");
                break;
            case 3:
                // Call method to search student by ID using LinkedList
                System.out.println("Search Student by ID (LinkedList) functionality not implemented in this refactoring.");
                break;
            case 4:
                // Call method to search student by ID using BST
                System.out.println("Search Student by ID (BST) functionality not implemented in this refactoring.");
                break;
            case 5:
                // Exit the system
                return false; // Signal to stop the loop
            default:
                System.out.println("Invalid choice. Please select a valid option.");
                break;
        }
        return true; // Continue running the loop
    }

    // Placeholder methods for student operations.
    // These would contain the actual logic for managing student data.

    // private static void addStudent() { ... }
    // private static void viewAllStudents() { ... }
    // private static void searchStudentByIdLinkedList() { ... }
    // private static void searchStudentByIdBST() { ... }
}
```
```java
/**
 * Handles the logic for adding a new student to the system.
 * This includes collecting student details from the user, creating a Student object,
 * and adding it to both the student list and the student BST.
 *
 * @param scanner     The Scanner object used for user input.
 * @param studentList The list of students.
 * @param studentBST  The Binary Search Tree of students.
 */
private void addStudent(Scanner scanner, StudentList studentList, StudentBST studentBST) {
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

    // Insert the new student into the student BST
    studentBST.insertStudent(student);

    // Confirm successful addition to the user
    System.out.println("Student added successfully!");
}

// ... (rest of your code, assuming this method is part of a larger class)

// Example usage within a switch statement:
/*
switch (choice) {
    case 1:
        addStudent(scanner, studentList, studentBST);
        break;
    case 2:
        // View all students logic
        break;
    // ... other cases
}
*/
```
```java
/**
 * This class represents a student with basic information.
 */
class Student {
    private int id;
    private String name;
    private int age;

    /**
     * Constructs a new Student object.
     *
     * @param id The unique identifier for the student.
     * @param name The name of the student.
     * @param age The age of the student.
     */
    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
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

    /**
     * Gets the student's age.
     *
     * @return The student's age.
     */
    public int getAge() {
        return age;
    }

    /**
     * Displays the details of the student.
     */
    public void displayStudentDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
    }

    @Override
    public String toString() {
        return "Student{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", age=" + age +
               '}';
    }
}

/**
 * Represents a node in a Binary Search Tree.
 */
class TreeNode {
    Student student;
    TreeNode left;
    TreeNode right;

    /**
     * Constructs a new TreeNode.
     *
     * @param student The student data for this node.
     */
    public TreeNode(Student student) {
        this.student = student;
        this.left = null;
        this.right = null;
    }
}

/**
 * Implements a Binary Search Tree for storing and searching students by ID.
 */
class StudentBST {
    private TreeNode root;

    /**
     * Inserts a student into the BST.
     *
     * @param student The student to insert.
     */
    public void insert(Student student) {
        root = insertRec(root, student);
    }

    /**
     * Recursive helper method for insertion.
     *
     * @param currentRoot The current root of the subtree.
     * @param student The student to insert.
     * @return The new root of the subtree.
     */
    private TreeNode insertRec(TreeNode currentRoot, Student student) {
        if (currentRoot == null) {
            return new TreeNode(student);
        }

        if (student.getId() < currentRoot.student.getId()) {
            currentRoot.left = insertRec(currentRoot.left, student);
        } else if (student.getId() > currentRoot.student.getId()) {
            currentRoot.right = insertRec(currentRoot.right, student);
        } else {
            // Student with this ID already exists, handle as needed (e.g., ignore or update)
            System.out.println("Student with ID " + student.getId() + " already exists.");
        }
        return currentRoot;
    }

    /**
     * Searches for a student by ID in the BST.
     *
     * @param id The ID of the student to search for.
     * @return The found Student object, or null if not found.
     */
    public Student searchById(int id) {
        return searchRec(root, id);
    }

    /**
     * Recursive helper method for searching.
     *
     * @param currentRoot The current root of the subtree.
     * @param id The ID to search for.
     * @return The found Student object, or null if not found.
     */
    private Student searchRec(TreeNode currentRoot, int id) {
        if (currentRoot == null) {
            return null;
        }

        if (id == currentRoot.student.getId()) {
            return currentRoot.student;
        }

        if (id < currentRoot.student.getId()) {
            return searchRec(currentRoot.left, id);
        } else {
            return searchRec(currentRoot.right, id);
        }
    }

    /**
     * Performs an in-order traversal of the BST to display students.
     */
    public void inorderTraversal() {
        inorderRec(root);
    }

    /**
     * Recursive helper method for in-order traversal.
     *
     * @param node The current node.
     */
    private void inorderRec(TreeNode node) {
        if (node != null) {
            inorderRec(node.left);
            node.student.displayStudentDetails();
            inorderRec(node.right);
        }
    }
}

/**
 * Represents a node in a singly linked list.
 */
class Node {
    Student student;
    Node next;

    /**
     * Constructs a new Node.
     *
     * @param student The student data for this node.
     */
    public Node(Student student) {
        this.student = student;
        this.next = null;
    }
}

/**
 * Implements a singly linked list for storing and managing students.
 */
class StudentLinkedList {
    private Node head;

    /**
     * Constructs an empty StudentLinkedList.
     */
    public StudentLinkedList() {
        this.head = null;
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
     * Searches for a student by ID in the linked list.
     *
     * @param id The ID of the student to search for.
     * @return The found Student object, or null if not found.
     */
    public Student searchStudentById(int id) {
        Node current = head;
        while (current != null) {
            if (current.student.getId() == id) {
                return current.student;
            }
            current = current.next;
        }
        return null; // Student not found
    }
}

/**
 * Main class to manage student operations.
 */
public class StudentManagementSystem {

    private StudentLinkedList studentList;
    private StudentBST studentBST; // Assuming you want to use a BST as well

    /**
     * Constructs a new StudentManagementSystem.
     */
    public StudentManagementSystem() {
        this.studentList = new StudentLinkedList();
        this.studentBST = new StudentBST(); // Initialize the BST
    }

    /**
     * Displays the main menu of the system.
     */
    private void displayMenu() {
        System.out.println("\n--- Student Management System ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students (LinkedList)");
        System.out.println("3. Search Student by ID (LinkedList)");
        System.out.println("4. Search Student by ID (BST)");
        System.out.println("5. View All Students (BST - In-order)");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Handles the addition of a new student.
     *
     * @param scanner The Scanner object for user input.
     */
    private void addStudent(Scanner scanner) {
        System.out.println("Enter Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.println("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.println("Enter Student Age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student newStudent = new Student(id, name, age);
        studentList.addStudent(newStudent);
        studentBST.insert(newStudent); // Add to BST as well
        System.out.println("Student added successfully!");
    }

    /**
     * Handles searching for a student by ID using the LinkedList.
     *
     * @param scanner The Scanner object for user input.
     */
    private void searchStudentByIdLinkedList(Scanner scanner) {
        System.out.print("Enter Student ID to search (LinkedList): ");
        int searchId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student foundStudent = studentList.searchStudentById(searchId);
        if (foundStudent != null) {
            foundStudent.displayStudentDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    /**
     * Handles searching for a student by ID using the Binary Search Tree.
     *
     * @param scanner The Scanner object for user input.
     */
    private void searchStudentByIdBST(Scanner scanner) {
        System.out.print("Enter Student ID to search (BST): ");
        int searchId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student foundStudent = studentBST.searchById(searchId);
        if (foundStudent != null) {
            foundStudent.displayStudentDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    /**
     * Displays all students using the BST's in-order traversal.
     */
    private void viewAllStudentsBST() {
        System.out.println("All Students (BST - In-order):");
        studentBST.inorderTraversal();
    }

    /**
     * Starts the student management system.
     */
    public void run() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            displayMenu();
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    // View all students from LinkedList
                    System.out.println("All Students (LinkedList):");
                    studentList.displayAllStudents();
                    break;
                case 3:
                    searchStudentByIdLinkedList(scanner);
                    break;
                case 4:
                    searchStudentByIdBST(scanner);
                    break;
                case 5:
                    viewAllStudentsBST();
                    break;
                case 6:
                    System.out.println("Exiting System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);

        scanner.close();
    }

    /**
     * Main method to start the application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();
        system.run();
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
        root = insertRecursive(root, student);
    }

    /**
     * Recursive helper method for inserting a student.
     *
     * @param currentNode The current node being considered.
     * @param student     The student to insert.
     * @return The root of the modified subtree.
     */
    private BSTNode insertRecursive(BSTNode currentNode, Student student) {
        // If the tree is empty, create a new node and return it
        if (currentNode == null) {
            return new BSTNode(student);
        }

        // Compare student IDs to decide whether to go left or right
        if (student.getStudentId() < currentNode.student.getStudentId()) {
            currentNode.left = insertRecursive(currentNode.left, student);
        } else if (student.getStudentId() > currentNode.student.getStudentId()) {
            currentNode.right = insertRecursive(currentNode.right, student);
        } else {
            // Student with the same ID already exists, do nothing or handle as needed
            System.out.println("Student with ID " + student.getStudentId() + " already exists.");
        }

        // Return the (unchanged) node pointer
        return currentNode;
    }

    /**
     * Searches for a student by their ID in the BST.
     *
     * @param id The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    public Student searchStudentById(int id) {
        return searchRecursive(root, id);
    }

    /**
     * Recursive helper method for searching a student by ID.
     *
     * @param currentNode The current node being considered.
     * @param id          The ID of the student to search for.
     * @return The Student object if found, otherwise null.
     */
    private Student searchRecursive(BSTNode currentNode, int id) {
        // Base case: If the node is null or the ID matches the current node's student ID
        if (currentNode == null || currentNode.student.getStudentId() == id) {
            return currentNode != null ? currentNode.student : null;
        }

        // If the ID is smaller than the current node's student ID, search in the left subtree
        if (id < currentNode.student.getStudentId()) {
            return searchRecursive(currentNode.left, id);
        }
        // Otherwise, search in the right subtree
        else {
            return searchRecursive(currentNode.right, id);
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
     * Displays the main menu and handles user input.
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
        System.out.println("3. Search Student by ID (BST)");
        System.out.println("4. Exit");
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
     * Processes the user's menu choice.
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
                searchStudentById();
                break;
            case 4:
                exitProgram();
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    /**
     * Handles the logic for adding a new student to the BST.
     */
    private static void addStudent() {
        System.out.println("\n--- Add New Student (BST) ---");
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
     * Handles the logic for searching a student by ID in the BST.
     */
    private static void searchStudentById() {
        System.out.print("Enter Student ID to search (BST): ");
        int searchId = scanner.nextInt();
        Student foundStudent = studentBST.searchStudentById(searchId);
        if (foundStudent != null) {
            foundStudent.displayStudentDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    /**
     * Handles the program exit.
     */
    private static void exitProgram() {
        System.out.println("Exiting...");
        scanner.close();
        System.exit(0);
    }
}
```
