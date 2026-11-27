public class ClassificacaoPorCategoria {
    static void main(String[] args) {

        double preco = 150;

        if (preco <= 50) {
            System.out.println("Categoria do produto: Econômico");
        }  else if (preco <= 200) {
            System.out.println("Categoria do produto: Intermediário");
        }   else if (preco > 200) {
            System.out.println("Categoria do produto: Premium");
        }


    }
}
