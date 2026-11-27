package madelo_methodactivity;

public class Madelo_MethodActivity {
    static  int calculator (int num1, int num2) {
        return num1 + num2;
    }
    static double Calculator (double num1, double num2, char operator) {
        switch (operator) {
            case '+':
                return num1 + num2;
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                return num1 / num2;
            default:
                System.out.println("invalid operator");
                return 0.0;
        }
    }
    public static void main(String[] args) {  
        
         System.out.println("The sum is: " + calculator(6,6));
         System.out.println("The sum is: " + calculator(7,6));                
        }           
    }
  