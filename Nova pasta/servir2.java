import java.util.Scanner;

public class servir2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int idade;
        char sexo;

        System.out.println("Informe seu gênero (m/f): ");
        sexo = teclado.next().charAt(0);
        
        if (sexo == 'm' || sexo == 'M'){

            System.out.println("Informe sua idade: ");
            idade = teclado.nextInt();
            System.out.println(idade >= 18 ? "Alistamento obrigatório!" : "Dispensado!");
            
        }
        else if (sexo == 'f' || sexo == 'F'){
            System.out.println("Muie nao pode!");
        }
        else{
            System.out.println("Informe um sexo valido!");
        }
    }
}
