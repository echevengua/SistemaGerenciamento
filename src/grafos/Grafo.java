package grafos;

import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.SimpleDirectedWeightedGraph;

import java.net.URI;

public class Grafo {
    private Graph<String, DefaultWeightedEdge> grafo;

    public Grafo(){
        grafo = new SimpleDirectedWeightedGraph<>(DefaultWeightedEdge.class);
    }

    public Graph<String, DefaultWeightedEdge> getGrafo(){
        return this.grafo;
    }

    public void adicionarVertice(String vertice){

        if(!grafo.addVertex(vertice)){
            System.out.println(vertice + " ja é um vertice inserido no sistema");
        }
    }

    public void adicionarAresta(String origem, String destino, double peso){
        DefaultWeightedEdge aresta = grafo.addEdge(origem, destino);

        if(aresta != null){
            grafo.setEdgeWeight(aresta, peso);
        }
    }
}
