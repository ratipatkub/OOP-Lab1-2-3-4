public class studentAlice {

    public static void main(String[] args) {
        class Student {
        String name;
        double score;

        String calculateGrade() {
            if (score >= 80) return "A";
            else if (score >= 70) return "B";
            else if (score >= 60) return "C";
            else if (score >= 50) return "D";
            else return "F";
        }
    }

    Student student1 = new Student();
    student1.name = "Alice";
    student1.score = 85;

    System.out.println("ชื่อนักศึกษา = " + student1.name +  " ได้คะแนน = "+student1.score);
    System.out.println("ได้เกรด = "+student1.calculateGrade());

    Student student2 = new Student();
    student2.name = "Saber";
    student2.score = 90;

    System.out.println("ชื่อนักศึกษา = " + student2.name + " ได้คะแนน = " + student2.score);
    System.out.println("ได้เกรด = " + student2.calculateGrade());

    Student student3 = new Student();
    student3.name = "Lancer";
    student3.score = 20;

    System.out.println("ชื่อนักศึกษา = " + student3.name + " ได้คะแนน = " + student3.score);
    System.out.println("ได้เกรด = " + student3.calculateGrade());
}
}



