package grafos;

import estruturaDeDados.minhaTrie.MinhaTrie;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.connectivity.KosarajuStrongConnectivityInspector;
import org.jgrapht.alg.interfaces.ShortestPathAlgorithm;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultWeightedEdge;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Implementacao {

    Grafo grafo = new Grafo();
    private static final Path DATA_DIR = Paths.get("grafos");
    boolean arquivoCarregado;

    public Implementacao(){
        this.grafo = new Grafo();
        this.arquivoCarregado = false;
    }

    public void menuGrafos(Scanner sc, MinhaTrie trie){
        int opcao;

        while(true){
            System.out.print("\nMENU GRAFOS\n");
            System.out.print("\n1. Ler arquivo\n");
            System.out.print("2. Percurso minimo entre dois corpos celestes \n");
            System.out.print("3. Analise de grupos fortemente conectados(Kosajaru) \n");
            System.out.print("4. Voltar \n");

            System.out.print("Escolha sua opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    try {
                        lerArquivo(sc,trie);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                    break;
                case 2:
                    caminhoMinimo(sc);

                    break;
                case 3:
                    analiseGruposKosajaru();

                    break;
                case 4:
                    return;
            }
        }
    }

    private void lerArquivo(Scanner sc, MinhaTrie trie) throws IOException {

        if(arquivoCarregado){
            System.out.print("Ja existe um grafo carregado no sistema!\n");
            System.out.print("Se quiser usar outro grafo, volte ao menu e entre novamente no modulo!\n");

            return;
        }

        String arquivo;

        System.out.print("Digite nome do arquivo: ");
        arquivo = sc.nextLine();

        Path destino = DATA_DIR.resolve(arquivo);

        if(!Files.exists(destino)){
            System.out.print("\nArquivo nao encontrado!\n");

            return;
        }

        BufferedReader leitor = null;

        try{
            FileReader leitorArquivo = new FileReader(destino.toFile());
            leitor = new BufferedReader(leitorArquivo);

            String linha;

            while((linha = leitor.readLine()) != null){

                String vertice1 = linha;

                linha = leitor.readLine();
                String vertice2 = linha;

                linha = leitor.readLine();
                int peso = Integer.parseInt(linha);

                if(!trie.verificarCorpoCeleste(vertice1)){
                    System.out.print(vertice1 + " nao esta presente no sistema!\n");
                }else if(!trie.verificarCorpoCeleste(vertice2)){
                    System.out.print(vertice2 + " nao esta presente no sistema!\n");
                }else{

                    grafo.adicionarVertice(vertice1);
                    grafo.adicionarVertice(vertice2);

                    grafo.adicionarAresta(vertice1,vertice2,peso);
                }
            }
            arquivoCarregado = true;
        }catch(Exception erro) {
            System.out.println("Erro");
            System.out.println(erro.getMessage());
        }finally{
            if(leitor != null){
                try {
                    leitor.close();
                } catch (IOException e) {
                    System.out.println("Erro ao fechar o arquivo: " + e.getMessage());
                }
            }
        }
    }

    private void caminhoMinimo(Scanner sc){
        if(!this.arquivoCarregado){
            System.out.print("Carregue o arquivo primeiro!\n");

            return;
        }

        String partida, destino;

        System.out.print("Digite ponto de partida: ");
        partida = sc.nextLine();

        if(!grafo.getGrafo().containsVertex(partida)){
            System.out.print("\n" + partida + " nao esta presente no grafo!\n");

            return;
        }

        System.out.print("Digite ponto de destino: ");
        destino = sc.nextLine();

        if(!grafo.getGrafo().containsVertex(destino)){
            System.out.print("\n" + destino + " nao esta presente no grafo!\n");

            return;
        }

        DijkstraShortestPath<String,DefaultWeightedEdge> dijkstraAlg = new DijkstraShortestPath<>(grafo.getGrafo());
        ShortestPathAlgorithm.SingleSourcePaths<String,DefaultWeightedEdge> iPaths = dijkstraAlg.getPaths(partida);
        GraphPath<String,DefaultWeightedEdge> caminho = iPaths.getPath(destino);

        System.out.println("Caminho mais curto entre (" + partida + " - " + destino + "):");

        if(caminho == null){
            System.out.println("Nao existe um caminho existente entre (" + partida + " - " + destino + ")\n");
        }else{
            System.out.print(caminho.getVertexList() + "\n");
            System.out.println("Custo: " + caminho.getWeight());
        }
    }

    private void analiseGruposKosajaru(){
        KosarajuStrongConnectivityInspector<String, DefaultWeightedEdge> kosaraju =
                new KosarajuStrongConnectivityInspector<>(grafo.getGrafo());

        List<Set<String>> grupos = kosaraju.stronglyConnectedSets();

        int i = 1;

        for (Set<String> grupo : grupos) {
            System.out.println("Grupo " + i + ": " + grupo);
            i++;
        }
    }
}
