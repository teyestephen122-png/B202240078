import java.util.Scanner;

public class StudentInfo {
    public static void main(String[]arg){
        Scanner input = new Scanner(System.in);

        //Input
        System.out.print("Enter Full Name: ");
        String fullName =input.nextLine();

        System.out.print("Enter Index Number: ");
        String indexNumber = input.nextLine();

        System.out.print("Enter age: ");
        int age= input.nextInt();
        input.nextLine(); //clear buffer

        System.out.print("Enter Gender: ");
        String gender= input.nextLine();

        System.out.print("Enter Department: ");
        String department= input.nextLine();

        System.out.print("Enter Level: ");
        int level = input.nextInt();

        System.out.print("Enter GPA: ");
        double gpa= input.nextDouble();

        //Adult Status
        String adultStatus= (age >= 18)?"YES":"NO";

        //GPA Classification
        String academicClass;

        if (gpa>= 3.5 && gpa <= 4.0){
            academicClass = "First Class";
        }else if (gpa>=3.0) {
            academicClass= "Second Class Upper";
        } else if (gpa>=2.5) {
            academicClass="Second Class Lower";
        } else  {
            academicClass= "Pass";
        }
        //Output
        System.out.println("\n=====STUDENT PROFILE=====");
        System.out.println("Name:" + fullName);
        System.out.println("Index:" + indexNumber);
        System.out.println("Age:" +age);
        System.out.println("Gender:"+ gender);
        System.out.println("Department:" + department);
        System.out.println("Leve:" + level);
        System.out.println("GPA:" + gpa);
        System.out.println("Adult Status:" +adultStatus);
        System.out.println("Academic Class:" + academicClass);

        System.out.println("===========================");


        input.close();

    }
}

