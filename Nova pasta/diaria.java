import java.util.Scanner;
public class diaria {
    public static void main(String[] args) {
        char diariaTipo;
        int diariaNro;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe o tipo da diária (S/D/T): ");
        diariaTipo = teclado.next().charAt(0);

        System.out.println("Informe o número de diárias: ");
        diariaNro = teclado.nextInt();

        double totalValor;

        if (diariaTipo == 's' || diariaTipo == 'S') {
                totalValor = diariaNro * 255.50;
                System.out.printf("O total será de R$2.f", totalValor);        }
        else if (diariaTipo == 'd' || diariaTipo == 'D') {
                totalValor = diariaNro * 305.50;
                System.out.printf("O total será de R$2.f", totalValor);
        }
        else if (diariaTipo == 't' || diariaTipo == 'T') {
                totalValor = diariaNro * 360.50;
                System.out.printf("O total será de R$2.f", totalValor);        }
        else{
            System.out.println("tipo de diária inválida!");
        }

    }
    
}