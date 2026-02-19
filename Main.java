public class Main {
    public static void main(String[] args) {
        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("=========================");
        
        // Creating courses
        Course calculus = new Course("Calculus 1", "MATH101");
        Course computerVision = new Course("Computer Visions", "CS401");
        Course dataStructures = new Course("Data Structures and Algorithm", "CS201");
        
        // Creating student objects with their StudentID ,names courses and marks
        Student student1 = new Student(101, "Lereiya Passerian", calculus, 85);
        Student student2 = new Student(102, "Gareth Okwami", computerVision, 62);
        Student student3 = new Student(103, "Cepha Inoti", dataStructures, 45);
        
        // Displaying all student details
        System.out.println("\n--- Student 1 ---");
        student1.displayDetails();
        
        System.out.println("\n--- Student 2 ---");
        student2.displayDetails();
        
        System.out.println("\n--- Student 3 ---");
        student3.displayDetails();
        
        // Demonstrating encapsulation by updating marks
        System.out.println("\n--- Updating Student 3's marks ---");
        student3.setMarks(55);
        System.out.println("Marks updated to: " + student3.getMarks());
        System.out.println("New grade: " + student3.calculateGrade());
    }
}
