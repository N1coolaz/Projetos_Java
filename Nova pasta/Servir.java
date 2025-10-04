import java.util.Scanner;
public class Servir {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int idade;
        String sexo;

        System.out.println("Informe seu gênero (m/f): ");
        sexo = teclado.nextLine();
        
        if (sexo.equals("m") || sexo.equals("M")){

            System.out.println("Informe sua idade: ");
            idade = teclado.nextInt();
            System.out.println(idade >= 18 ? "Alistamento obrigatório!" : "Dispensado!");
            
        }
        else if (sexo.equals("f") || sexo.equals("F")){
            System.out.println("Muie nao pode!");
        }
        else{
            System.out.println("Informe um sexo valido!");
        }
    }
}
