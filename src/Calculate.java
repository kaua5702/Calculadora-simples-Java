import java.util.Scanner;

public class Calculate {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("[1] addition");
        System.out.println("[2] subtraction");
        System.out.println("[3] multiplication");
        System.out.println("[4] division");
        System.out.print("Which operation would you like to perform? ");
        int option = sc.nextInt();

        if (option == 1) {
            System.out.print("Enter the first number: ");
            float x = sc.nextFloat();
            System.out.print("Enter the second number: ");
            float y = sc.nextFloat();

            sum(x, y);

        }

        else if (option == 2) {
            System.out.print("Enter the first number: ");
            float x = sc.nextFloat();
            System.out.print("Enter the second number: ");
            float y = sc.nextFloat();

            sub(x, y);

        }


        else if (option == 3) {
            System.out.print("Enter the first number: ");
            float x = sc.nextFloat();
            System.out.print("Enter the second number: ");
            float y = sc.nextFloat();

            mut(x, y);

        }

        else if (option == 4) {
            System.out.print("Enter the first number: ");
            float x = sc.nextFloat();
            System.out.print("Enter the second number: ");
            float y = sc.nextFloat();

            div(x, y);

        }

    }

    static void sum(float x, float y) {
        System.out.println(x + y);
    }


    static void sub(float x, float y) {
        System.out.println(x - y);
    }


    static void mut(float x, float y) {
        System.out.println(x * y);
    }


    static void div(float x, float y) {
        System.out.println(x / y);
    }

}

