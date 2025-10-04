import java.util.Scanner;
public class tabuada {
    public static void main(String[] args) {
        int n1, contador;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe um número: ");
        n1 = teclado.nextInt();

        System.out.println("TABUADA DO "+n1);
        while (contador <= 10) {
            contador ++;
            int total = n1 * contador;
            System.out.println(n1+" * "+contador+" = "+total);
        }
    }
}
