import java.util.Scanner;

public class Ex2 {
     // fields  
    class Calculate {
        double number1;
        double number2;
        String oparetor;
     // methods 
        Calculate(double number1, double number2, String oparetor) {
            this.number1 = number1;
            this.number2 = number2;
            this.oparetor = oparetor;
        }
        // getting from the calculate of num
        double add() {
            return number1 + number2;
        }

        double substract() {
            return number1 - number2;
        }

        double multiply() {
            return number1 * number2;
        }

        double divide() {
            if (number2 == 0) {
                System.out.println("Error: Cannot divide by zero bro.");
                return 0; // or -1, or any number you decide means "error"
            } else {
                return number1 / number2;
            }
        }

        double power() {
            return Math.pow(number1, number2);
        }

        double modolo() {
            if (number2 == 0) {
                System.out.println("Error: Cannot modolo by zero bro.");
                return 0;
            } else {
                return number1 % number2;
            }
        }
       // add the number to calculter
        public String calculater() {
            switch (oparetor) {
                case "+":
                    return number1 + " + " + number2 + " = " + add();
                case "-":
                    return number1 + " - " + number2 + " = " + substract();
                case "*":
                    return number1 + " * " + number2 + " = " + multiply();
                case "/":
                    return number1 + " / " + number2 + " = " + divide();
                case "^":
                    return number1 + " ^ " + number2 + " = " + power();
                case "%":
                    return number1 + " % " + number2 + " = " + modolo();
                default:
                    return "Error: Unknown oparetor '" + oparetor + "'";
            }
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number1, operator and number2 separated by spaces: ");
        String input = scanner.nextLine();

        String[] parts = input.split(" ");
        if(parts.length != 3){
            System.out.println("Invalid input.Ex 0 + 0 this bro is valid");
        }

        double num1 = Double.parseDouble(parts[0]);
        String oper = parts[1];
        double num2 = Double.parseDouble(parts[2]);

        Ex2 outer = new Ex2();
        Calculate calc = outer.new Calculate(num1, num2, oper);
        System.out.println(calc.calculater());





   
   }
}
