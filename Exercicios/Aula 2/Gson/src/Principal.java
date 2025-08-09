import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import models.Livro;
import models.Pessoa;


public class Principal {
    public static void main(String[] args) {
        //Ex 1, 2
        String jsonPessoa = "{\"nome\":\"Rodrigo\",\"cidade\":\"Brasília\"}";

        //deixa possível ter um campo vazio
        Gson gson = new GsonBuilder().setLenient().create();
        Pessoa pessoa = gson.fromJson(jsonPessoa, Pessoa.class);

        System.out.println("Pessoa:\n" + pessoa);

        //Ex 3
        String jsonLivro = "{\"titulo\":\"Aventuras do Java\",\"autor\":\"Akemi\",\"editora\":{\"nome\":\"TechBooks\",\"cidade\":\"São Paulo\"}}";

        Gson gson2 = new Gson();
        Livro livro = gson2.fromJson(jsonLivro, Livro.class);

        System.out.println("Livro:\n" + livro);
    }
}
