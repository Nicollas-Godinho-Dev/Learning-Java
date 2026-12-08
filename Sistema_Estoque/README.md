📦 Sistema de Controle de Estoque (Java CLI)Aplicação console desenvolvida em Java puro para gerenciamento completo de inventário, focada em boas práticas de Programação Orientada a Objetos (POO), separação de responsabilidades em camadas, persistência local e tratamento robusto de exceções.

🏗️ Arquitetura e Organização do ProjetoO sistema foi refatorado do modelo procedural para uma arquitetura em camadas (Model-DAO-Service), isolando a interface de linha de comando das regras de negócio e da persistência de dados:

Sistema_Estoque/
├── src/
│   ├── model/
│   │   └── Produto.java               # Entidade de domínio e comportamento de saldo
│   ├── dao/
│   │   └── ProdutoDAO.java            # Persistência e leitura em arquivo CSV
│   ├── service/
│   │   └── EstoqueService.java        # Regras de negócio e validações (Guard Clauses)
│   ├── exception/
│   │   └── RegraNegocioException.java # Exceção customizada para violações de domínio
│   └── SistemaEstoque.java            # Interface CLI (Menu, Scanner e captura de erros)
└── estoque.csv                        # Base de dados persistida localmente

Principais Decisões TécnicasSeparação de Responsabilidades: A classe principal (SistemaEstoque) atua apenas na entrada/saída de dados, delegando todas as validações para EstoqueService.

Tratamento de Exceções Customizadas: Substituição de retornos booleanos genéricos pela exceção RegraNegocioException combinada com Guard Clauses, garantindo feedback preciso ao usuário sem interromper o fluxo da aplicação.Persistência Desacoplada: O acesso ao arquivo .csv fica encapsulado na camada DAO, preparando o terreno para a futura migração para banco de dados relacional sem impacto nas regras de negócio.

⚙️ Funcionalidades
CRUD Completo de Produtos: Cadastro, listagem geral, busca por nome (case-insensitive), edição de dados e remoção.

Movimentação de Estoque: Registro de entradas e saídas com bloqueio automático para saldos insuficientes ou quantidades inválidas.Validações de Integridade: Impedimento de nomes duplicados, campos vazios, preços zerados/negativos e entradas inválidas de teclado (InputMismatchException).

Relatório Gerencial: Exibição do total de itens cadastrados, soma geral de unidades e alerta automático de produtos com estoque baixo ($\le 5$ unidades).

🚀 Como Executar o Projeto

Pré-requisitosJDK 17 ou superior instalado e configurado no PATH.

Terminal (PowerShell, CMD, Bash ou terminal integrado do VS Code).

Passo a Passo
Clone o repositório:
git clone https://github.com/Nicollas-Godinho-Dev/Sistema_Estoque.git
cd Sistema_Estoque

Compile os arquivos fonte:
javac -d bin src\exception\*.java src\model\*.java src\dao\*.java src\service\*.java src\*.java

Execute a aplicação:
java -cp bin SistemaEstoque

🗺️ Roadmap de Evolução
[x] Estruturação orientada a objetos (Produto)
[x] Persistência de dados em arquivo .csv (ProdutoDAO)
[x] Refatoração para arquitetura em camadas (Model-DAO-Service)
[x] Validações de negócio com exceções customizadas (RegraNegocioException)
[ ] Migração da camada DAO para PostgreSQL + JDBC
[ ] Evolução para API REST com Spring Boot

👨‍💻Autor
Desenvolvido por Nicollas Godinho