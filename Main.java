public class Main
{
    public static void main(String[] args)
    {
        Calculator calculator = new Calculator();
        UserInput userInput = new UserInput();
        userInput.close();

        double num1 = 2;
        double num2 = 88;

        System.out.println("Addition: " + calculator.add(num1, num2));
    }
}