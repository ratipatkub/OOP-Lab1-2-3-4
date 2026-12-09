package Lab4;

public class Student {
    String name;
    double score;

       // Method
    String calculateGrade() {
        if (score >= 80) {
            return "A";
        } else if (score >= 70) {
            return "B";
        } else if (score >= 60) {
            return "C";
        } else if (score >= 50) {
            return "D";
        } else {
            return "F";
        }

        }

        void DisplayInfo() {
            System.out.println("Name: " + name);
            System.out.println("Score: " + score);
            System.out.println("Grade: "+calculateGrade());
        }
    
}

