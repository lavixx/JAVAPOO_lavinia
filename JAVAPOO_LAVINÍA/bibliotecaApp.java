public class BibliotecaApp {
    public static void main(String[] args) {
        // Criando objetos Livro
        Livro livro1 = new Livro("Saboroso Cadáver", " Agustina Bazterrica", 2017);
        Livro livro2 = new Livro("Lady Killers: Assassinas em série", "Tori Telfer", 2019);

        // Criando objeto Usuario
        Usuario usuario1 = new Usuario("Maria", 20);

        // Exibindo informações
        System.out.println("Livro: " + livro1.getTitulo() + " - Autor: " + livro1.getAutor());
        System.out.println("Livro: " + livro2.getTitulo() + " - Autor: " + livro2.getAutor());
        System.out.println("Usuário: " + usuario1.getNome() + " - Idade: " + usuario1.getIdade());

        // Alterando dadoss
        usuario1.setNome("Maria Clara");
        livro1.setAnoPublicacao(2021);

        System.out.println("Usuário atualizado: " + usuario1.getNome());
        System.out.println("Ano atualizado do livro: " + livro1.getAnoPublicacao());
    }
}
