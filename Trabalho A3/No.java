public class No {

    String origem;
    String destino;
    double distancia;
    No prox;

    public No(String origem, String destino, double distancia) {
        this.origem = origem;
        this.destino = destino;
        this.distancia = distancia;
        this.prox = null;
    }
}