public class Fibonacci {

    public static void main(String[] args) {
        printFibonacci1();
        System.out.println();
        printFibonacci2(0, 1, 2);
        System.out.println();
        System.out.println(printFibonacci3(12));
    }

    public static void printFibonacci1() {
        int firstNumber = 0;
        int secondNumber = 1;
        System.out.print(firstNumber + " ");
        System.out.print(secondNumber + " ");
        for (int i = 0; i < 18; i++) {
            int nextNumber = firstNumber + secondNumber;
            System.out.print(nextNumber + " ");
            firstNumber = secondNumber;
            secondNumber = nextNumber;
        }
    }

    public static void printFibonacci2(int firstNumber, int secondNumber, int count) {
        if (count == 2) {
            System.out.print(firstNumber + " " + secondNumber + " ");
        }

        if (count < 18) {
            int nextFibonacciNumber = firstNumber + secondNumber;
            System.out.print(nextFibonacciNumber +  " ");
            firstNumber = secondNumber;
            secondNumber = nextFibonacciNumber;
            count++;
            printFibonacci2(firstNumber, secondNumber, count);
        }
    }

    public static int printFibonacci3(int number) {
       if (number < 0) {
           throw new RuntimeException("number must be greater >= 0");
       } else if (number <= 1) {
           return number;
       } else if (number == 2) {
           return 1;
       } else {
           return printFibonacci3(number - 1) + printFibonacci3(number - 2);
       }
    }
}
