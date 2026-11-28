package code.narrative;
import java.util.Scanner;

public class Choice
{
    private Scanner scanner;

    public Choice()
    {
        this.scanner = new Scanner(System.in);
    }
    public static boolean Yes_or_No(String question)
    {
        while(true)
        {
            system.out.println(question +" [S/N]");
            String input = Scanner.nextLine().trim().toUpperCase();

            if(input.equals("S")|input.equals("SIM"))
            {
                return true;
            }
            else if(input.equals("N")|input.equals("NAO")|input.equals("NÃO"))
            {
                return false;
            }
            else
            {
                system.out.println("Opção invalida! Tente novamente!");
            }
        }
    }
}