# Sistema de Gerenciamento e Planejamento de Missões Espaciais

A humanidade avança em busca de novos horizontes em nosso sistema solar. Mecanismos são necessários para a exploração, viagens e gestão de recursos. O sistema fictício proposto busca contribuir para esta causa, com planejamento de missões, coleta de dados e planejamento de deslocamentos.

# Requisitos para Compilação e Execução (Ubuntu Linux)

## Instalar Java 21 ou Superior

No site oficial da Oracle (https://www.oracle.com/br/java/technologies/downloads/#java25) selecione x64 Debian Package.


Para instalar, digite no terminal:
```
sudo dpkg -i <nome_arquivo_jdk.deb>
```

Para verificar instalação:
```
java --version
```
Deve retornar algo como:
```
java 21.0.12.1 2026-08-18 LTS
Java(TM) SE Runtime Environment (build 21.0.12.1+1-LTS-4)
Java HotSpot(TM) 64-Bit Server VM (build 21.0.12.1+1-LTS-4, mixed mode, sharing)
```

## Rodar no VsCode

- Instalar a extensão "Extension Pack for Java"
- Fazer o link das bibliotecas se necessário
- Rodar o código

# Arquitetura do Sistema

## API Escolhida

A API escolhida foi a "The Solar System OpenData", possui uma vasta quantidade de dados, disponibilizando informações dos planetas, asteroides, luas e outros corpos celestes presentes em nosso sistema solar. Sendo útil para o desenvolvimento e funcionamento do sistema.

## Endpoint Utilizado

O endpoint utilizado para a realização do trabalho foi o /bodies, onde foi usado métodos GET para fazer as requisições, retornando os corpos celestes disponibilizados pela API. As requisições foram feitas com query específicas filtrando os dados, visando apenas os julgados mais importantes.

### Exemplo de Requisições Utilizadas

- https://api.le-systeme-solaire.net/rest/bodies?data=id%2Cname%2CisPlanet%2Cmass%2CmassValue%2CmassExponent%2Cvol%2CvolValue%2CvolExponent%2Cdensity%2Cgravity%2CsideralOrbit%2CsideralRotation%2CavgTemp%2CbodyType&filter%5B%5D=bodyType%2Ceq%2CPlanet

- https://api.le-systeme-solaire.net/rest/bodies?data=id%2Cname%2CisPlanet%2Cmass%2CmassValue%2CmassExponent%2Cvol%2CvolValue%2CvolExponent%2Cdensity%2Cgravity%2CsideralOrbit%2CsideralRotation%2CavgTemp%2CbodyType&filter%5B%5D=bodyType%2Ceq%2CStar

- https://api.le-systeme-solaire.net/rest/bodies?data=id%2Cname%2CisPlanet%2Cmass%2CmassValue"%2CmassExponent%2Cvol%2CvolValue%2CvolExponent%2Cdensity%2Cgravity%2CsideralOrbit%2Csidera"lRotation%2CavgTemp%2CbodyType&filter%5B%5D=bodyType%2Ceq%2CDwarf%20Planet

## Descrição dos Módulos e Suas Responsabilidades

 **Módulo Main** - Onde ocorre a inicialização das estruturas de dados e do sistema.

**Módulo de Obtenção dos Dados** - Módulo onde é feita as requisições à API e armazenadas localmente na máquina.

**Módulo de Consulta de Dados** - Onde o usuário pode consultar os dados presentes no sistema armazenados nas estruturas de dados.

**Módulo do Problema de Otimização Gulosa** - Módulo onde ocorre a implementacão do algoritmo de otimização gulosa dado os parâmetros passados pelo usuário.

**Modulo do Problema de Programação Dinâmica** - Módulo onde ocorre a implementação do algoritmo programação dinâmica dado os parâmetros passados pelo usuario.

**Módulo de Planejamento de Deslocamentos** - Módulo do carregamento de mapas e cálculo de viagens.

# Estruturas de Dados

## Tabela Hash

A tabela hash implementada armazena apenas corpos celestes. O tratamento de colisões é feito com o uso de encadeamento exterior e a chave é o id do corpo. Guarda informações do número de elementos, colisões e fator de carga. Foi utilizada para consulta de dados e no módulo do problema de otimizacao gulosa.

- inserir O(1) - Em casos extremamentes raros pode ser O(n)
- remover O(1) - Em casos extremamentes raros pode ser O(n)
- retonar corpo celeste O(1) - Em casos extremamentes raros pode ser O(n)
- retornar todos corpos celestes O(n)

## Árvore B

A árvore B implementada armazena o objeto chave em suas páginas e a ordenação é feita pelo atributo órbita sideral. A ordem utilizada foi 4, mas pode ser alterada. Para simplicidade do sistema, o objeto chave armazena o corpo celeste e a chave. Guarda informações da altura e número total de splits realizados. Foi utilizada para consulta de dados e no módulo do problema de programação dinâmica.

- inserir O(log n)
- listar corpos celestes O(n)

## Trie

Para cada corpo celeste presente no sistema, o atributo nome do mesmo é armazenado na trie. Para cada busca realizada, retorna o número de nós visitados. Foi utilizada para consulta de dados e no módulo de planejamento de deslocamentos.

- inserir O(n)
- buscar prefixo O(n+m)
- verificar presença de corpo celeste O(n)

# Problema de Programação Dinâmica

## Formulação do Problema

As agências de exploração buscam visitar corpos celestes em que
seja viável efetuar a viagem. Cada corpo celeste possui um minério, seu peso é determinado pela órbita sideral, maiores valores de órbita sideral contribuem para um peso maior. A recompensa de cada minério é determinada pela densisade de cada corpo celeste. Cada missão é envidada uma nave com uma determinada capacidade máxima, seu objetivo é encontrar qual a melhor combinação de minérios que retone a maior recompensa.

## Restrições

As agências não conseguem visitar corpos celestes com valores de órbita sideral elevados devido as suas limitações. Visitar corpos celestes com valores baixos de órbita sideral também não faz sentido, visto que seus minérios são poucos valiosos. Então antes de efetuar o problema é necessário passar os valores mínimos e máximos de órbita sideral.

## Descrição da Solução

Foi utilizada programação dinamica com a abordagem Bottom-Up/Tabulação. O primeiro passo é filtrar os corpos celestes que irão ser utilizados durante a solução do problema. Após criar a matriz e a preencher com zeros. Percorrer a matriz da esquerda para a direita, de cima para baixo, se o peso do artifício for maior do que a capacidade atual, então o valor acima é selecionado, dp[i-1][j]. Caso contrário, é escolhido o valor máximo entre o peso do minério atual + valor do peso da mochila acima de capacidade atual - peso minério atual, dp[i-1][j-peso], e o valor da mochila diretamente acima, dp[i-1][j].

## Análise de Complexidade

- Complexidade temporal: O(n*m)
- Complexidade espacial: O(n*m)

Onde n representa o numero de corpos celestes e m representa a capacidade máxima.

## Resultado e Limitações

O módulo apenas retorna o valor máximo da recompensa possível considerando os corpos celestes disponíveis, não conseguindo dizer quais corpos celestes foram selecionados.

# Planejamento de Deslocamentos

## Modelagem dos Elementos e das Relações

No sistema os grafos representam mapas que conectam corpos celestes, com a distância entre eles. Os grafos são carregados para o sistema a partir de arquivos de texto formatados da seguinte forma:

```
Vértice a
Vértice b
Peso aresta
    .
    .
    .
Vértice y
Vértice z
Peso aresta
```

Onde cada vértice representa um corpo celeste presente no sistema e cada aresta a distância entre eles

## Descrição das Funcionalidades

### Carregar grafo 
A partir de um arquivo de texto formatado da forma citada acima, é possível carregar um grafo para o sistema. Somente será permitida a passagem de corpos celestes presentes nas estruturas de dados.

### Caminho mínimo entre dois corpos celestes

Definido dois corpos celestes pelo usuário, o sistema usa o algoritmo de Dijkstra para encontrar o caminho de menor distância entre eles. É retornado os corpos celestes escolhidos para o caminho e a distância total da viagem.

### Análise de Grupos Fortemente Conectados (Kosaraju)

De acordo com o grafo lido, o sistema pode executar o algoritmo de Kosaraju, retornando todos os grupos fortemente conectados. Grupos onde a partir de um vértice é possível alcançar qualquer outro vértice do mesmo grupo.

## Análise da Complexidade 

- Carregar grafo - O(n)
- Caminho mínimo entre dois corpos celestes - O(E + VlogV)
- Algoritmo de Kosaraju - O(V+E)