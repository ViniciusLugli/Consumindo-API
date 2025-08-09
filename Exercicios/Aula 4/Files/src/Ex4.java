import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import models.Veiculo;

public class Ex4 {
    public static void main(String[] args) {
        Veiculo veiculo = new Veiculo("Toyota", "Corolla", 2023, 4);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String json = gson.toJson(veiculo);
        System.out.println(json);
    }
}
