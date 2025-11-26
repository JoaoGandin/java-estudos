public class Main {
    public static void main(String[] args) {

//        int x, y;
//        x = 5;
//        y = 2 * x;
//        System.out.println(x);
//        System.out.println(y);

//         int x;
//         double y;
//
//         x = 5;
//         y = 2 * x;
//         System.out.println(x);
//         System.out.println(y);
//         System.out.println(String.format("%.1f", y));

//        double b1, b2, h, area;
//        b1 = 6.0;
//        b2 = 8.0;
//        h = 5.0;
//        area = (b1 + b2) / 2.0 * h;
//        System.out.println(area);
//        -> da para imprimir sem formartar, portanto ele vai colocaar o tanto de casa decimais que for necessário. Ai no caso é só 1.

//        int a, b, resultado;
//        a = 5;
//        b = 2;
//        resultado = a / b;
//        System.out.println(resultado);
        // o resultado deu 2, porque a váriavel resultado é inteiro e a expressão tambem é só de números inteiros.

//        int a, b;
//        double resultado;
//        a = 5;
//        b = 2;
//        resultado = a / b;
//        System.out.println(resultado);
        // mesmo o resultado sendo double o resultado final ainda continua sendo 2.
        // Isso ocorre porque o compilador entende que, como você está dividindo o número inteiro por outro número inteiro, na verdade você queria uma divisão inteira e não decimal.

        // Para resolver isso tem que converter uma das variáveis para double, por exemplo:
//        int a, b;
//        double resultado;
//        a = 5;
//        b = 2;
//        resultado = (double)a / b;
//        System.out.println(resultado);
        //Isso se chama casting.

        // outro exemplo de casting:
        double a;
        int b;
        a = 5.0;
//      b = a; -> errado
        b = (int) a; // certo
        System.out.println(b);

    }
}