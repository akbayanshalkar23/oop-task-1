
public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Student s1 = new Student("Anna", "S001", "IT");
        Student s2 = new Student("John", "S002", "Math");
        Student s3 = new Student("Maria", "S003", "Computer Science");
        Student s4 = new Student("David", "S004", "Business");
        Student s5 = new Student("Sofia", "S005", "Engineering");

        s1.updateGPA(3.8);
        s2.updateGPA(3.2);
        s3.updateGPA(3.9);
        s4.updateGPA(2.8);
        s5.updateGPA(3.6);

        s1.addCredits(45);
        s2.addCredits(30);
        s3.addCredits(60);
        s4.addCredits(25);
        s5.addCredits(50);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("=== STUDENT INFORMATION ===");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        Course course = new Course("Object-Oriented Programming",
                "Mr. Smith", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== COURSE INFORMATION ===");
        System.out.println(course);

        System.out.println("\nHighest credit student:");
        System.out.println(course.highestCreditStudent());

        System.out.println("\n=== STUDENT ARRAY PROCESSING ===");
        System.out.println("Top GPA student:");
        System.out.println(getTopStudent(students));

        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}
