import estruturaDeDados.MeuHashMap.MeuHashMap;
import estruturaDeDados.minhaArvoreB.MinhaArvoreB;
import estruturaDeDados.minhaTrie.MinhaTrie;
import grafos.Implementacao;
import menu.Menu;
import obtencaoDados.HttpBodiesService;
import obtencaoDados.ParsingJson;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        MeuHashMap hashMap = new MeuHashMap();
        MinhaTrie trie = new MinhaTrie();
        MinhaArvoreB arvoreB = new MinhaArvoreB(4);
        ParsingJson parsingJson = new ParsingJson();

        HttpBodiesService.inicializar();

        int opcao;

        System.out.print("BEM VINDO AO SISTEMA DE GERENCIAMENTO E PLANEJAMENTO DE MISSOES ESPACIAIS\n");

        while(true){
            System.out.print("\n1. Obter Dados da API\n");
            System.out.print("2. Carregar Dados Para As Estruturas\n");
            System.out.print("3. Consulta dos Dados\n");
            System.out.print("4. Imprimir informacoes tabela hash\n");
            System.out.print("5. Imprimir inforfacoes arvoreB\n");
            System.out.print("6. Planejamento Missao(Algoritmo Guloso)\n");
            System.out.print("7. Planejamento Missao(Programacao Dinamica)\n");
            System.out.print("8. Menu Grafos\n");
            System.out.print("9. Sair\n");

            System.out.print("Escolha sua opcao: ");
            opcao = sc.nextInt();

            switch(opcao){
                case 1:
                    Menu.carregaJson(sc);

                    break;
                case 2:
                    Menu.carregaDadosEstruturas(sc,hashMap,trie,arvoreB);

                    break;
                case 3:
                    Menu.consultaDados(sc,hashMap,trie,arvoreB);

                    break;
                case 4:
                    hashMap.imprimirInformacoes();

                    break;
                case 5:
                    arvoreB.imprimirInformacoes();

                    break;
                case 6:
                    Menu.planejamentoMissao(sc,hashMap);

                    break;
                case 7:
                    Menu.planejamentoMissaoDp(sc,arvoreB);

                    break;
                case 8:
                    Implementacao implementacao = new Implementacao();
                    implementacao.menuGrafos(sc,trie);

                    break;
                case 9:
                    sc.close();
                    System.out.print("SAINDO DO SISTEMA...\n");
                    System.exit(0);
            }
        }
    }
}
