public class Variavel {
    static void main(String[] args) {
         String nome = "Matheus";
         int idade = 24;
         double altura = 1.67;
         boolean estudante = true;

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
        System.out.println("Estudante: " + estudante);

        // Conversão

        double valorDouble = 19.5;
        int valorInt = (int) valorDouble;
        System.out.println(valorInt);

        // Calcular média
        double nota1 = 7.5;
        double nota2 = 8.0;
        double nota3 = 9.0;
        double media = (nota1 + nota2 + nota3) / 3;
        System.out.println("Media: " + media);

        //Convertendo celsius para Fahrenheit

        int celsius = 20;
        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("A temperatura em graus Fahrenheit é: " + fahrenheit);



    }
}
