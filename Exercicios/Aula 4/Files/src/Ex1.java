import java.io.FileWriter;
import java.io.IOException;

public class Ex1 {
    public static void main(String[] args) {
        String data = "Conteúdo a ser gravado no arquivo.";

        try {
            FileWriter writer = new FileWriter("arquivo.txt");
            writer.write(data);
            writer.close();
        } catch (IOException e) {
            e.getStackTrace();
        }
    }
}
