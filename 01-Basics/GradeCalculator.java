public class GradeCalculator {
    public static void main(String[] args) {

        int mark = 85;

        if (mark < 0 || mark > 100) {
            System.out.println("Invalid mark");
        } else if (mark >= 90) {
            System.out.println("Grade A+");
        } else if (mark >= 80) {
            System.out.println("Grade A");
        } else if (mark >= 70) {
            System.out.println("Grade B");
        } else if (mark >= 50) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }
    }
}