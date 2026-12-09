public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Alice";
        student.score = 85;

        String grade = student.calculateGrade();
        System.out.println(student.name + ": " + grade);
    }
}