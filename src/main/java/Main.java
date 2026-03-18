
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //programas não são alterados, são refatorados

        Scanner sc = new Scanner(System.in);

        int A, B, C, D, DIFERENCA;

        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextInt();
        D = sc.nextInt();
        
        DIFERENCA = (A*B - C*D);
        System.out.printf("DIFERENCA = " + DIFERENCA);
    }
}
