import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
//        Sem quebra de linha:
//        System.out.print("Bom dia");
//        System.out.print("Boa noite");

//        Com quebra de linha:
//        System.out.println("Bom dia");
//        System.out.println("Boa noite");

//        Imprimindo variável:
//        int x, y;
//        x = 10;
//        y = 20;
//        System.out.println(x);
//        System.out.println(y);

//        double x;
//        x = 2.3456;
//        System.out.println(x);
//        -> Imprime o valor, se caso tivesse 0's após o 6 (2.3456000000) iria imprimir só até p 6 (2.3456).
//        Formatado:
//        System.out.println(String.format("%.2f", x));
//        -> imprimiu com vírgula, porque o meu computador é do português do Brasil.
//        a função format vai formartar conforme o seu computador, se quer que não seja um virgula e sim um ponto você tem que colocar o Locale.setDefault(Locale.US) e a biblioteca é java.util.Locale.

        int idade;
        double salario;
        String nome;
        char sexo;

        idade = 32;
        salario = 4560.9;
        nome = "Maria Silva";
        sexo = 'F';

        System.out.println("A funcionaria " + nome + ", sexo " + sexo + ", ganha R$" + String.format("%.2f", salario) + " e tem "  + idade + " anos.");
    }
}