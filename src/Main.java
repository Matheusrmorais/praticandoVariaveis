public class Main {
    public static void main(String[] args) {
        int quantidadePassos = 500;
        double alturaEmMetros = 1.67;
        String nome = "Samuel";


        Paciente matheus = new Paciente();

        matheus.setNome("Matheus");
        matheus.setSexo('M');

        int alturaEmCentimetros = (int) (alturaEmMetros * 100);
        System.out.println(alturaEmCentimetros);

        alturaEmMetros = alturaEmCentimetros;
        System.out.println(alturaEmMetros / 100);

        if (quantidadePassos < 1000) {
            String sugestao = "Sugiro que você tenta aumentar a meta!";
            System.out.println(sugestao);
        }


    }
}
