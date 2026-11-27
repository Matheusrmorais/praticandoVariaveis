public class Livro {
    public static void main(String[] args) {
        String titulo = "O pequeno principe";
        String autor = "Antoine de Saint-Exupéry";
        int numeroDePaginas = 96;
        double preco = 39.9;
        char categoria = 'F';
        String categoriaDescricao = "";

        if(categoria == 'F'){
            categoriaDescricao = "Ficção";
        } else if(categoria == 'N'){
            categoriaDescricao = "Não-ficção";
        } else if(categoria == 'T'){
            categoriaDescricao = "Tecnologia";
        } else if(categoria == 'H'){
            categoriaDescricao = "Historia";
        } else {
            System.out.println("Erro no categoria");
        }


        System.out.println("Livro: " + titulo + " autor: " + autor + " Numero de paginas: " + numeroDePaginas + " Preço: R$ " + preco + " Categoria: " + categoriaDescricao);
    }
}
