import java.util.Scanner;
public class diaria2 {
    public static void main(String[] args) {
        char diariaTipo;
        int diariaNro;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o tipo da diária (S/D/T): ");
        diariaTipo = teclado.next().charAt(0);

        System.out.println("Informe o número de diárias: ");
        diariaNro = teclado.nextInt();
        
        double totalValor;
        
        switch (diariaTipo) {
            case 'S', 's':
                totalValor = diariaNro * 255.50;
                System.out.printf("O total será de R$%.2f",totalValor);
                break;
            case 'D', 'd':
                totalValor = diariaNro * 305.50;
                System.out.printf("O total será de R$%.2f",totalValor);
                break;
            case 'T', 't':
                totalValor = diariaNro * 260.50;
                System.out.printf("O total será de R$%.2f",totalValor);
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }
    }
}
