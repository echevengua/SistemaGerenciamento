# Arquitetura do Sistema

## API Escolhida

A API escolhida foi a "The Solar System OpenData", pois possui uma vasta quantidade de dados. Disponibiliza informacoes dos planetas, asteroides, luas e outros corpo celestes presentes em nosso sistema solar. Sendo útil para o desenvolvimento e funcionamento do sistema.

## Endpoint utilizado

O endpoint utilizado para a realizacao do trabalho foi o /bodies, onde foi usado junto com o método GET para fazer requisicoes, retornando os corpos celestes disponibilizados pela API. As requisicoes foram feitas com query especificas filtrando os dados, visando apenas os julgados mais importantes.

### Exemplo de requisicoes utilizadas

- https://api.le-systeme-solaire.net/rest/bodies?data=id%2Cname%2CisPlanet%2Cmass%2CmassValue%2CmassExponent%2Cvol%2CvolValue%2CvolExponent%2Cdensity%2Cgravity%2CsideralOrbit%2CsideralRotation%2CavgTemp%2CbodyType&filter%5B%5D=bodyType%2Ceq%2CPlanet

- https://api.le-systeme-solaire.net/rest/bodies?data=id%2Cname%2CisPlanet%2Cmass%2CmassValue%2CmassExponent%2Cvol%2CvolValue%2CvolExponent%2Cdensity%2Cgravity%2CsideralOrbit%2CsideralRotation%2CavgTemp%2CbodyType&filter%5B%5D=bodyType%2Ceq%2CStar

- https://api.le-systeme-solaire.net/rest/bodies?data=id%2Cname%2CisPlanet%2Cmass%2CmassValue"%2CmassExponent%2Cvol%2CvolValue%2CvolExponent%2Cdensity%2Cgravity%2CsideralOrbit%2Csidera"lRotation%2CavgTemp%2CbodyType&filter%5B%5D=bodyType%2Ceq%2CDwarf%20Planet

## Descricao dos modulos e suas responsabilidades

### Módulo Main

Onde ocorre a inicializacao das estruturas de dados e o sistema se mantem em funcionamento.

### Módulo de Obtencão dos Dados

Módulo onde é feita as requisicoes a API e armazenadas localmente na máquina.

### Módulo de Consulta de Dados

Onde o usuário pode consultar os dados presentes no sistema armazenados nas estruturas de dados.

### Módulo do Problema de Otimizacao Gulosa

Módulo onde ocorre a implementacão do algoritmo de otimizacao gulosa passado os parametros pelo usuario.


### Modulo do Problema de Programacão Dinamica

Módulo onde ocorre a implementacão do algoritmo programacão dinamica passado os parametros pelo usuario.

### Módulo de Planejamento de Deslocamentos

Módulo para fazer o carregamento de mapas e cálculo de viagens.

# Estruturas de Dados

## Tabela Hash

A tabela hash implementada armazena apenas corpos celestes. O tratamento de colisões é feito com o uso de encadeamento exterior e a chave é o id do corpo. Guarda informacões do número de elementos, colisões e fator de carga. Foi utilizada para consulta de dados e no módulo do problema de otimizacao gulosa.

- inserir O(1)
- remover O(1) - Em casos extremamentes raros pode ser O(n)
- retornarCorpoCeleste O(n)
- retornarTodosCorposCelestes O(n)

## ÁrvoreB

A árvoreB implementada armazena o objeto chave em suas páginas e a ordenacão é feita pelo atributo orbita sideral. A ordem utilizada foi 4, mas pode ser alterada. Para simplicidade do sistema, o objeto chave armazena o corpo celeste e a chave. Guarda informacões da altura e número total de splits realizados. Foi utilizada para consulta de dados e no módulo do problema de programacão dinamica.

- inserir O(log n)
- listarCorposCelestes O(n)

## Trie

Para cada corpo celeste presente no sistema, o atributo nome do mesmo é armazenada na trie. Para cada busca realizada, retorna o número de nós visitados. Foi utilizada para consulta de dados e no módulo de planejamento de deslocamentos.

- inserir O(n)
- buscarPrefixo O(n+m)
- verificarCorpoCeleste O(n)

# Problema de Programacao Dinamica

# Formulacão do Problema









