import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome da moeda: ");
        String pesquisa = sc.nextLine();
        String nome = pesquisa.substring(0, 1).toUpperCase() + pesquisa.substring(1);

        String uri = "https://api.coingecko.com/api/v3/simple/price?" +
                "x_cg_demo_api_key=CG-43ASFDLhpfR4o6tGsJXWFL84" +
                "&vs_currencies=brl" +
                "&names=" + nome;


        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(uri)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());
    }
}
