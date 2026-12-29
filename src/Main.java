import java.sql.SQLOutput;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" For Addition : 1");
        System.out.println(" For Substraction : 2");
        System.out.println(" For Multiplication : 3");
        System.out.println(" For Division : 4");
        System.out.println(" For Modulus : 5");

        System.out.print("Please Select The Option: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Your choice is Addition!!!");
                break;

            case 2:
                System.out.println("Your choice is Substraction!!!");
                break;

            case 3:
                System.out.println("Your choice is Multiplication!!!");
                break;

            case 4:
                System.out.println("Your choice is Division!!!");
                break;

            case 5:
                System.out.println("Your choice is Modulus!!!");
                break;

            default:
                System.out.println("Your choice is Incorrect...");
                System.out.println("Please choose correct choice between 1 - 5 ");
        }

        System.out.print("Please Enter First Number : ");
        int first = sc.nextInt();

        System.out.print("Please Enter Second Number : ");
        int second = sc.nextInt();


        int ans;

        switch (choice) {
            case 1:
                ans = Addition.addition(first, second);
                System.out.println("Your Answer is : " + ans);
                break;

            case 2:
                ans = Substraction.substraction(first, second);
                System.out.println("Your Answer is : " + ans);
                break;

            case 3:
                ans = Multiplication.multiplication(first, second);
                System.out.println("Your Answer is : " + ans);
                break;

            case 4:
                ans = Division.division(first, second);
                System.out.println("Your Answer is : " + ans);
                break;

            case 5:
                ans = Modulus.modulus(first, second);
                System.out.println("Your Answer is : " + ans);
                break;
        }
    }
}