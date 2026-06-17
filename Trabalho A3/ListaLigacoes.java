public class ListaLigacoes {

    private No inicio;

    public void inserir(String origem, String destino, double distancia) {

        No novo = new No(origem, destino, distancia);

        if (inicio == null) {
            inicio = novo;
            return;
        }

        No aux = inicio;

        while (aux.prox != null) {
            aux = aux.prox;
        }

        aux.prox = novo;
    }

    public No getInicio() {
        return inicio;
    }

    public double buscarDistancia(String origem, String destino) {

        No aux = inicio;

        while (aux != null) {

            if ((aux.origem.equals(origem) && aux.destino.equals(destino))
                    || (aux.origem.equals(destino) && aux.destino.equals(origem))) {

                return aux.distancia;
            }

            aux = aux.prox;
        }

        return -1;
    }

    public void listarConexoesOrdenadas(String creche) {

        No aux = inicio;

        String[] nomes = new String[20];
        double[] distancias = new double[20];

        int qtd = 0;

        while (aux != null) {

            if (aux.origem.equals(creche)) {
                nomes[qtd] = aux.destino;
                distancias[qtd] = aux.distancia;
                qtd++;
            }

            else if (aux.destino.equals(creche)) {
                nomes[qtd] = aux.origem;
                distancias[qtd] = aux.distancia;
                qtd++;
            }

            aux = aux.prox;
        }

        for (int i = 0; i < qtd - 1; i++) {

            for (int j = 0; j < qtd - i - 1; j++) {

                if (distancias[j] > distancias[j + 1]) {

                    double tempDist = distancias[j];
                    distancias[j] = distancias[j + 1];
                    distancias[j + 1] = tempDist;

                    String tempNome = nomes[j];
                    nomes[j] = nomes[j + 1];
                    nomes[j + 1] = tempNome;
                }
            }
        }

        System.out.println("\nConexões de " + creche + ":");

        for (int i = 0; i < qtd; i++) {
            System.out.println(nomes[i] + " - " + distancias[i] + " km");
        }
    }
    public void mostrarTodasLigacoes() {

        No aux = inicio;

        System.out.println("\nConexões carregadas do arquivo:");

        while (aux != null) {

            System.out.println(
                    aux.origem +
                            " <-> " +
                            aux.destino +
                            " (" +
                            aux.distancia +
                            " km)");

            aux = aux.prox;
        }
    }
}