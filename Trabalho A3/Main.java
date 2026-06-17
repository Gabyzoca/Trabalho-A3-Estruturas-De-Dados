import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Grafo grafo = new Grafo(11);

        grafo.adicionarCreche(0, "JoanaTimoteo");
        grafo.adicionarCreche(1, "AmaroCavalcante");
        grafo.adicionarCreche(2, "AnaReinaldo");
        grafo.adicionarCreche(3, "FranciscoPauloDeOliveira");
        grafo.adicionarCreche(4, "JoaoGama");
        grafo.adicionarCreche(5, "PorfirioGabrielDosAnjos");
        grafo.adicionarCreche(6, "HiginoRoberto");
        grafo.adicionarCreche(7, "AntonioMartins");
        grafo.adicionarCreche(8, "JoseVicente");
        grafo.adicionarCreche(9, "PedroFernandes");
        grafo.adicionarCreche(10, "HerculanoDeMelo");

        ListaLigacoes lista =
                new ListaLigacoes();

        LeitorArquivo.carregar(
                grafo,
                lista);

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Número de conexões");
            System.out.println("2 - Listar conexões");
            System.out.println("3 - Buscar distância");
            System.out.println("4 - Adicionar conexão");
            System.out.println("5 - Mostrar ligações do arquivo");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    grafo.numeroConexoes();
                    break;

                case 2:

                    System.out.print("Creche: ");
                    String creche = sc.nextLine();

                    lista.listarConexoesOrdenadas(creche);
                    break;

                case 3:

                    System.out.print("Origem: ");
                    String origem = sc.nextLine();

                    System.out.print("Destino: ");
                    String destino = sc.nextLine();

                    double d =
                            lista.buscarDistancia(
                                    origem,
                                    destino);

                    if (d == -1) {

                        System.out.println(
                                "Conexão inexistente");
                    } else {

                        System.out.println(
                                "Distância: "
                                        + d
                                        + " km");
                    }

                    break;

                case 4:

                    System.out.print("Origem: ");
                    origem = sc.nextLine();

                    System.out.print("Destino: ");
                    destino = sc.nextLine();

                    System.out.print("Distância: ");
                    double dist =
                            sc.nextDouble();

                    lista.inserir(
                            origem,
                            destino,
                            dist);

                    grafo.conectar(
                            origem,
                            destino);

                    System.out.println(
                            "Conexão adicionada.");

                    break;

                case 5:

                    lista.mostrarTodasLigacoes();
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}