import java.util.Scanner;
public class IT26102578Lab10Q1A{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("Exam Mark : ");
        double examMark = input.nextDouble();
        assert (examMark >= 0 && examMark <= 100):"Exam Mark should be in range from 0 to 100";
        System.out.println("Mark is validated")

        char grade;
        if (mark >= 75){
            grade = 'A';
        }
        if (mark >= 65){
            grade = 'B';
        }
        if (mark >= 55){
            grade = 'C';
        }
        if (mark >= 45){
            grade = 'D';
        }
        else{
            grade = 'F';
        }

        assert (examMark >= 75 && grade = 'A')||
                (examMark >= 65 && grade == 'B')||
                (examMark >= 55 && grade == 'C')||
                (examMark >= 45 && grade == 'D')||
                (examMark < 45 && grade == 'F'):"Grade is not correct";

                System.out.println("Grade is : " + grade);


    }
}

