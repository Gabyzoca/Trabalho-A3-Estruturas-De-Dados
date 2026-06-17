public class Grafo {

    private int[][] matriz;
    private String[] creches;

    public Grafo(int quantidade) {

        matriz = new int[quantidade][quantidade];
        creches = new String[quantidade];
    }

    public void adicionarCreche(int pos, String nome) {
        creches[pos] = nome;
    }

    public int localizar(String nome) {

        for (int i = 0; i < creches.length; i++) {

            if (creches[i].equals(nome)) {
                return i;
            }
        }

        return -1;
    }

    public void conectar(String origem, String destino) {

        int i = localizar(origem);
        int j = localizar(destino);

        matriz[i][j] = 1;
        matriz[j][i] = 1;
    }

    public void numeroConexoes() {

        System.out.println("\nNúmero de conexões:");

        for (int i = 0; i < matriz.length; i++) {

            int total = 0;

            for (int j = 0; j < matriz.length; j++) {

                if (matriz[i][j] == 1) {
                    total++;
                }
            }

            System.out.println(creches[i] + " -> " + total);
        }
    }
}