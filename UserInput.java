import java.util.Scanner;

public class UserInput
{
    private Scanner scanner;

    public UserInput
    {
        scanner = new Scanner(System.in);
    }
    public double getNumber(String prompt)
    {
        System.out.print(prompt);
        return scanner.nextDouble();
    }
