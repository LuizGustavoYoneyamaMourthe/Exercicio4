import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class mtgRosto {

    public static void main(String[] args) {

        try {

            String endpoint =
                    "meu endpoint aqui";

            String key =
                    "minha key aqui";


            String imageUrl =
                    "https://cardkingdom.imgix.net/ice-age-20170?ixlib=php-3.3.1&auto=format&q=35&fit=clip&usm=15&sharp=30&usmrad=1&width=297&blend-w=297";


            String apiUrl =
                endpoint +
                "/face/v1.0/detect";

            URL url = new URL(apiUrl);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");

            // Headers
            conn.setRequestProperty(
                    "Content-Type",
                    "application/json");

            conn.setRequestProperty(
                    "Ocp-Apim-Subscription-Key",
                    key);

            conn.setDoOutput(true);

            // Corpo JSON
            String json =
                    "{ \"url\": \"" + imageUrl + "\" }";

            // Envia JSON
            OutputStream os = conn.getOutputStream();
            os.write(json.getBytes());
            os.flush();
            os.close();

            // Código HTTP
            int responseCode = conn.getResponseCode();

            System.out.println("HTTP Response Code: "
                    + responseCode);

            // Leitura da resposta
            BufferedReader br;

            if (responseCode >= 200 && responseCode < 300) {

                br = new BufferedReader(
                        new InputStreamReader(
                                conn.getInputStream()));

            } else {

                br = new BufferedReader(
                        new InputStreamReader(
                                conn.getErrorStream()));

            }

            String linha;

            System.out.println("\n=== RESULTADO ===\n");

            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }

            br.close();

            conn.disconnect();

        } catch (Exception e) {

            System.out.println("\nERRO:\n");

            e.printStackTrace();
        }
    }
}