import java.io.BufferedReader;
import java.io.FileReader;

public class LeitorArquivo {

    public static void carregar(Grafo grafo,
                                ListaLigacoes lista) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("grafo.txt"));

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                String origem = dados[0];
                String destino = dados[1];
                double distancia =
                        Double.parseDouble(dados[2]);

                lista.inserir(origem,
                        destino,
                        distancia);

                grafo.conectar(origem,
                        destino);
            }

            br.close();

        } catch (Exception e) {

            System.out.println("Erro: "
                    + e.getMessage());
        }
    }
}