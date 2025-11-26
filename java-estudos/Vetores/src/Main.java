import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números você vai digitar? ");
        int N = sc.nextInt(); // Aqui já declara a variável e atribui o valor que foi lido também da para declarar a variável normal, int N. Mas optei em fazer assim.

        double[] vet = new double[N]; // o vetor ai vai receber as "caixinhas" de acordo com o valor de N.

        for (int i =0; i < N; i++) {
            System.out.print("Digite um número: ");
            vet[i] = sc.nextDouble(); // vai ler o vetor e colocar na onde o índice está.
        }

        System.out.println();// so para quebrar linha
        System.out.println("NÚMEROS DIGITADOS:");
        for (int i = 0; i < N; i++){
            System.out.println(String.format("%.1f", vet[i])); // printa o vetor na posição i.
        }

        sc.close();
    }
}