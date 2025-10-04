import java.util.Scanner;
public class tabuada {
    public static void main(String[] args) {
        int n1;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe um número: ");
        n1 = teclado.nextInt();

        System.out.println("TABUADA DO "+n1);
        for(int i = 1; i <= 10; i++ ){
            int total = n1 * i;
            System.out.println(n1+" * "+i+" = "+total);
        }
    }
}
