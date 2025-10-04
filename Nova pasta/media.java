import java.util.Scanner;
public class media {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double n1, n2, n3, n4, media;

        System.out.println("Informe a 1ª nota:");
        n1 =  teclado.nextDouble();
        System.out.println("Informe a 2ª nota:");
        n2 =  teclado.nextDouble();
        System.out.println("Informe a 3ª nota:");
        n3 =  teclado.nextDouble();
        System.out.println("Informe a 4ª nota:");
        n4 =  teclado.nextDouble();

        media = (n1+n2+n3+n4)/4;

        if(media >= 6){
            System.out.println("Aluno aprovado!");
        }
        else{
            System.out.println("Aluno reprovado!");
        }

        //Operador Ternario
        System.out.println(media >= 6 ? "Aprovado!" : "Reprovado!");
    }
}
