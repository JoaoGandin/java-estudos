import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Primeiro temos que importar a classe Scanner (import java.util.Scanner;)

        // Segundo vamos declarar uma variável do tipo Scanner:
//        Scanner sc = new Scanner(System.in);
        // Aqui a nossa variável é o "sc" (abreviação de Scanner), estamos criando na verdade um objeto

        // Referências para você ler cada tipo:
//        int x = sc.nextInt();

//        double y = sc.nextDouble();

//        char z = sc.next().charAt(0);
        // Por que é next().charAt(0)? É porque o sc ele vai ler por meio do next como uma String.

        // Uma String é uma cadeia de caracteres e você quer o primeiro caracter porque é um caracter, porque é só um caracter que você está lendo quando você lê o char e para você pegar o primeiro caracter você usa essa função charAt(0);

        // charAt(0) = char: caracter, At(0): posição 0.

//        String s = sc.nextLine();
        //Aqui ele lê um texto até a quebra de linha.

//        sc.close();
        // serve para liberar o recurso que você alocou quando você criou o Scanner.
    }
}