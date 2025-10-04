import java.util.Scanner;
public class idade {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int idade;

        System.out.println("Infome sua idade: ");
        idade = teclado.nextInt();
        System.out.println("Sua idade é "+idade+" anos");

        if (idade >= 18){
            System.out.println("Você é maior de idade!");
        }
        else{
            System.out.println("Você é menor de idade!");
        }
    }
}
