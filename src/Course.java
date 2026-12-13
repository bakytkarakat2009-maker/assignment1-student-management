public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int capacity) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name cannot be empty.");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Course capacity must be positive.");
        }

        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[capacity];
    }

    public void addStudent(Student student, int index) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Student index is outside the course capacity.");
        }
        students[index] = student;
    }

    public double courseAverageGPA() {
        double total = 0.0;
        int count = 0;

        for (Student student : students) {
            if (student != null) {
                total += student.getGpa();
                count++;
            }
        }

        return count == 0 ? 0.0 : total / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;

        for (Student student : students) {
            if (student != null &&
                (highest == null || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }

        return highest;
    }

    @Override
    public String toString() {
        int enrolled = 0;
        for (Student student : students) {
            if (student != null) {
                enrolled++;
            }
        }

        return String.format(
            "Course: %s | Instructor: %s | Enrolled: %d/%d",
            courseName, instructor, enrolled, students.length
        );
    }
}
