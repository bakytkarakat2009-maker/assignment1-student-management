public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Student topStudent = null;
        for (Student student : arr) {
            if (student != null &&
                (topStudent == null || student.getGpa() > topStudent.getGpa())) {
                topStudent = student;
            }
        }
        return topStudent;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        if (arr == null) {
            return count;
        }

        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        if (arr == null) {
            return total;
        }

        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina", "S001", "Computer Science"),
            new Student("Madina", "S002", "Information Technology"),
            new Student("Alisher", "S003", "Software Engineering"),
            new Student("Dana", "S004", "Cybersecurity"),
            new Student("Dias", "S005", "Data Science")
        };

        students[0].updateGPA(3.95);
        students[0].addCredits(54);

        students[1].updateGPA(3.80);
        students[1].addCredits(66);

        students[2].updateGPA(3.40);
        students[2].addCredits(50);

        students[3].updateGPA(3.55);
        students[3].addCredits(48);

        students[4].updateGPA(3.35);
        students[4].addCredits(52);

        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");
        System.out.println("\n--- Student Details ---");
        for (Student student : students) {
            System.out.println(student);
        }

        Course course = new Course("Object-Oriented Programming", "Mr. Smith", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n--- Course Information ---");
        System.out.println(course);
        System.out.printf("Course Average GPA: %.2f%n", course.courseAverageGPA());

        Student highestCredits = course.highestCreditStudent();
        if (highestCredits != null) {
            System.out.println("Highest-Credit Student: " + highestCredits.getName()
                + " (" + highestCredits.getCredits() + " credits)");
        }

        Student topStudent = getTopStudent(students);
        if (topStudent != null) {
            System.out.println("\n--- Student Array Processing ---");
            System.out.println("Highest GPA Student: " + topStudent.getName()
                + " (" + String.format("%.2f", topStudent.getGpa()) + ")");
        }

        System.out.println("Number of Honors Students: " + countHonors(students));
        System.out.println("Total Credits Earned: " + totalCredits(students));
    }
}
