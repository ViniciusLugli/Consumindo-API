import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import models.Titulo;

public class Ex2_3 {
    public static void main(String[] args) {
        Titulo titulo = new Titulo("lord of the rings", 178, 2002);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String json = gson.toJson(titulo);
        System.out.println(json);
    }
}
