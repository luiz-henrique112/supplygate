# SupplyGate Now

## Proposta do projeto

O SupplyGate é uma plataforma web de gestão e intermediação de serviços corporativos entre empresas contratantes e fornecedores especializados.

A proposta do projeto é centralizar o processo de solicitação, organização, acompanhamento e execução de serviços que, normalmente, seriam tratados manualmente por contato direto com vários fornecedores diferentes.

Em vez de uma empresa precisar procurar prestadores separadamente para cada necessidade, o SupplyGate funciona como um hub: a empresa cadastra seus tipos de serviço, cria solicitações e o sistema direciona essas demandas para fornecedores compatíveis com a área de atuação necessária.

O projeto também tem um objetivo educacional importante: servir como um backend realista para estudo e prática de Java, Spring Boot, autenticação, segurança, persistência, arquitetura em camadas, DTOs, JPA, JDBC, validações reutilizáveis, AOP e organização de regras de negócio.

## Ideia central

A ideia principal é conectar duas pontas:

- empresas que precisam contratar serviços
- fornecedores que podem executar serviços específicos

Uma empresa pode precisar de transporte, limpeza, segurança, manutenção, jardinagem, construção, logística ou outros serviços recorrentes. Cada serviço pertence a um tipo de serviço, e cada tipo de serviço pode exigir determinados papéis ou especialidades profissionais.

Exemplo:

- uma empresa cria um tipo de serviço chamado `Transporte`
- esse tipo de serviço pode ser executado por fornecedores com papéis como `Motorista` ou `Caminhoneiro`
- quando uma solicitação de transporte for criada, o sistema deve mostrar apenas fornecedores compatíveis

Outro exemplo:

- uma empresa cria um tipo de serviço chamado `Limpeza`
- esse tipo de serviço pode exigir o papel `Faxineiro`
- fornecedores sem esse papel não deveriam receber essa solicitação

Com isso, o SupplyGate busca reduzir ruído operacional, evitar buscas manuais e manter o processo de contratação mais organizado.

## Problema que o sistema resolve

Empresas costumam lidar com diversas demandas de serviço ao longo do mês. Sem um sistema centralizado, cada demanda exige contato manual, comparação de fornecedores, controle separado do andamento e registro espalhado das informações.

O SupplyGate resolve esse problema concentrando o fluxo em uma única plataforma:

1. A empresa acessa o sistema.
2. A empresa cria ou gerencia tipos de serviço.
3. A empresa abre uma solicitação de serviço.
4. O sistema associa a solicitação ao tipo correto.
5. Fornecedores compatíveis são identificados.
6. O fornecedor aceita ou executa o serviço.
7. A empresa acompanha o status até a conclusão.

## Conceitos do domínio

### Company

Representa a empresa contratante.

É quem usa a plataforma para cadastrar tipos de serviço, criar solicitações e acompanhar indicadores no dashboard.

Exemplos:

- supermercado
- hospital
- indústria
- escritório
- faculdade
- shopping

Cada `Company` deve possuir seus próprios dados, seus próprios fornecedores, seus próprios tipos de serviço e suas próprias solicitações.

Um ponto central do projeto é o isolamento entre empresas: uma empresa não deve visualizar dados pertencentes a outra.

### Supplier

Representa o fornecedor ou prestador de serviço.

É quem executa os serviços solicitados pelas empresas.

Exemplos:

- transportadora
- empresa de limpeza
- empresa de segurança
- prestador autônomo
- oficina
- profissional especializado

O `Supplier` não deve executar qualquer tipo de serviço. Ele deve receber ou visualizar apenas solicitações compatíveis com seus papéis ou especialidades.

### Role

Representa uma profissão, papel ou especialidade associada a um fornecedor.

Exemplos:

- motorista
- caminhoneiro
- eletricista
- jardineiro
- pintor
- faxineiro
- vigia

A ideia do projeto é permitir que um fornecedor possua um ou mais papéis, e que esses papéis sejam usados para decidir quais serviços ele pode atender.

### ServiceType

Representa um tipo de serviço disponível para uma empresa.

Exemplos:

- transporte
- jardinagem
- segurança
- limpeza
- pintura
- manutenção

O `ServiceType` é um dos pontos mais desenvolvidos do backend até agora.

No estado atual, ele já possui entidade JPA, repository próprio, endpoints protegidos e operações de listagem, criação, atualização e exclusão.

Cada `ServiceType` pertence a uma `Company`. Essa relação é importante porque tipos de serviço devem ser isolados por empresa.

### ServiceRequest

Representa uma solicitação de serviço criada pela empresa.

Em uma versão mais completa, uma solicitação deve possuir informações como:

- título
- descrição
- tipo de serviço
- prioridade
- data
- status
- empresa responsável
- fornecedor responsável

Estados previstos:

- `Open`
- `Pending`
- `In Progress`
- `Completed`
- `Cancelled`

No estado atual, a classe `ServiceRequest` existe como modelo inicial, mas ainda não está plenamente implementada como entidade JPA nem possui CRUD completo.

### Application

Representa uma possível candidatura, associação ou vínculo entre fornecedor e serviço/empresa.

No estado atual, a classe ainda está em estágio inicial e deve ser melhor definida conforme o fluxo de fornecedores evoluir.

## Fluxo ideal do produto

O fluxo conceitual esperado para o SupplyGate é:

```text
Empresa entra no sistema
-> cria ou gerencia tipos de serviço
-> cria uma solicitação de serviço
-> seleciona um ServiceType
-> o sistema encontra fornecedores compatíveis
-> fornecedor aceita a solicitação
-> serviço fica em andamento
-> fornecedor conclui o serviço
-> empresa confirma a conclusão
-> solicitação fica como Completed
```

Esse fluxo ainda não está completamente implementado, mas guia a arquitetura e as próximas etapas do backend.

## Isolamento entre empresas

O isolamento entre empresas é uma regra central do sistema.

Uma `Company A` não deve visualizar, alterar ou excluir:

- service types da `Company B`
- suppliers da `Company B`
- service requests da `Company B`
- dados operacionais da `Company B`

No backend atual, esse isolamento começa a ser aplicado usando o `company_id` presente no token JWT. O `AuthFilter` valida o token, extrai o identificador da empresa e adiciona esse valor ao `HttpServletRequest`.

As operações de `ServiceType` usam esse `company_id` para listar e validar registros pertencentes à empresa autenticada.

## Stack técnica atual

Backend:

- Java 21
- Spring Boot 3.2.5
- Spring Web
- Spring Security
- Spring Data JPA
- Hibernate
- Spring AOP
- JDBC
- Maven
- Lombok
- Auth0 Java JWT
- java-dotenv

Banco de dados:

- MySQL

Frontend previsto/documentado:

- React
- React Router
- CSS Modules

## Organização do backend

A estrutura atual do backend segue a ideia de arquitetura em camadas:

```text
Controller -> Service -> Repository -> Banco de dados
```

Principais pacotes:

```text
src/main/java/supplygate_backend
+-- controller
+-- models
|   +-- dto
|   +-- entities
+-- repository
|   +-- service
|   +-- service_DB_manipulation
|   +-- user
|   +-- user_DB_manipulation
+-- rules
|   +-- annotations
|   +-- exceptions
|   +-- validators
+-- security
+-- service
    +-- application
    +-- company
    +-- supplier
    +-- user
```

Responsabilidades:

- `controller`: recebe requisições HTTP e chama os serviços adequados.
- `service`: concentra regras de negócio e orquestra operações.
- `repository`: acessa dados via Spring Data JPA ou JDBC manual.
- `models/entities`: define os objetos principais do domínio.
- `models/dto`: define objetos de entrada e saída da API.
- `security`: contém autenticação, filtros, JWT e configuração do Spring Security.
- `rules`: contém annotations, validators e exceptions customizadas.

## Estado atual da persistência

O projeto está em uma fase de transição entre JDBC manual e Spring Data JPA.

Já usam Spring Data JPA:

- `Company`
- `ServiceType`

Ainda aparecem com estrutura manual ou parcial:

- `Supplier`
- `Role`
- `ServiceRequest`
- `Application`
- classes dentro de `repository/*_DB_manipulation`

Isso mostra que o backend está evoluindo de uma implementação mais manual para um modelo mais alinhado ao ecossistema Spring, com repositories, entidades JPA e queries derivadas pelo nome dos métodos.

## Entidades e modelos no estado atual

### Company no código

`Company` já é uma entidade JPA.

Tabela:

```text
companies
```

Campos principais:

- `id`
- `name`
- `email`
- `password`

### ServiceType no código

`ServiceType` já é uma entidade JPA.

Tabela:

```text
servicetypes
```

Campos principais:

- `id`
- `company`
- `name`
- `description`

Relacionamento:

```java
@ManyToOne
@JoinColumn(name = "company_id")
private Company company;
```

Esse relacionamento permite vincular cada tipo de serviço a uma empresa.

### Supplier, Role, ServiceRequest e Application

Essas classes já existem, mas ainda estão em uma fase mais inicial.

No estado atual, elas não têm o mesmo nível de integração JPA que `Company` e `ServiceType`. A tendência natural do projeto é transformar esses modelos em entidades completas, criar repositories e implementar seus fluxos de CRUD.

## Autenticação e segurança

O backend utiliza autenticação baseada em JWT com Spring Security.

Configuração atual:

- CSRF desabilitado
- sessão stateless
- form login desabilitado
- HTTP Basic desabilitado
- CORS habilitado
- `/api/login` liberado
- demais rotas exigem autenticação
- `AuthFilter` executado antes de `UsernamePasswordAuthenticationFilter`

### Fluxo de login atual

```text
Cliente envia POST /api/login
-> Login_Controller recebe Login_DTO
-> AuthService valida o userType
-> para COMPANY, busca empresa por email
-> compara senha
-> JWT_security gera token
-> backend retorna cookie HTTP-only
-> frontend usa o cookie nas próximas requisições
```

O cookie usado atualmente se chama:

```text
accesstoken
```

O login retorna também o tipo de usuário no corpo da resposta.

### JWT

`JWT_security` gera tokens para:

- empresas
- fornecedores

O token possui expiração de 1 hora.

Para empresas, o token inclui dados como:

- `id`
- `name`
- `email`
- `password`

Para fornecedores, inclui:

- `id`
- `company_id`
- `role_id`
- `name`
- `email`
- `password`

Ponto técnico importante: atualmente a senha aparece como claim do token. Isso deve ser removido antes de qualquer uso real em produção.

### AuthFilter

O `AuthFilter` é responsável por validar o token antes das requisições chegarem aos controllers.

Ele:

- ignora `/api/login`
- ignora requisições `OPTIONS`
- lê o cookie da requisição
- decodifica o JWT
- identifica o tipo de usuário pelo `subject`
- para empresas, adiciona `company_id` no request
- popula o `SecurityContext`

Esse filtro é peça central para o isolamento por empresa.

## Endpoints implementados ou iniciados

### Login

```http
POST /api/login
```

Responsável por autenticar usuários.

Entrada esperada:

- `name`
- `email`
- `password`
- `userType`

Retorno atual:

- cookie HTTP-only `accesstoken`
- body com `userType`

### Dashboard da empresa

```http
GET /api/company/dashboard
```

Usa o `company_id` extraído do token.

Retorno atual:

- `opened_req`
- `cancelled_req`
- `reqs_in_progress`
- `completed_today`

No momento, o dashboard ainda funciona como estrutura inicial. Os dados reais ainda precisam ser implementados.

### Listar tipos de serviço

```http
GET /api/company/service-types/get-service-types
```

Lista os `ServiceType` associados à empresa autenticada.

### Criar tipo de serviço

```http
POST /api/company/service-types/create-service-type
```

Cria um novo `ServiceType` para a empresa autenticada.

O controller recebe um `ServiceTypeDTO`, força o `id` como `0`, converte o DTO para entidade e chama o service.

### Atualizar tipo de serviço

```http
PUT /api/company/service-types/update-service-type/{id}
```

Atualiza um `ServiceType` existente da empresa autenticada.

Antes da atualização, o método do service usa a annotation `@ExistsInDB` para validar se o registro existe para aquela empresa.

### Excluir tipo de serviço

```http
DELETE /api/company/service-types/delete-service-type/{id}
```

Exclui um `ServiceType` da empresa autenticada.

A exclusão também passa por validação com `@ExistsInDB` antes de executar `deleteById`.

O método de exclusão está anotado com `@Transactional`.

### Endpoints placeholders

Existem rotas declaradas, mas ainda sem implementação real:

```http
POST /api/company/settings
POST /api/company/suppliers
POST /api/company/roles
POST /api/company/service-requests
POST /api/company/new-supplier
POST /api/company/new-role
POST /api/company/new-service-type
POST /api/company/new-service-request
```

Essas rotas indicam funcionalidades planejadas, mas ainda não finalizadas.

## DTOs identificados

O projeto usa DTOs para evitar expor diretamente as entities e organizar a comunicação entre frontend e backend.

DTOs identificados:

- `Login_DTO`
- `Token_DTO`
- `Dashboard_DTO`
- `ServiceTypeDTO`
- `ServiceType_register_DTO`
- `UpdateServiceTypeDTO`
- `Supplier_register_DTO`
- `Suplier_response_DTO`
- `Role_register_DTO`
- `Role_response_DTO`
- `Service_register_DTO`
- `Service_response_DTO`

## Validações reutilizáveis com AOP

Uma parte importante do projeto é a tentativa de criar validações reutilizáveis usando Spring AOP.

Foi criada a annotation:

```java
@ExistsInDB(...)
```

Ela é usada para validar se um registro existe antes da execução de determinados métodos.

Fluxo conceitual:

```text
Controller
-> Service anotado
-> Proxy do Spring
-> @Before
-> Reflection
-> Repository
-> validação
-> método original
```

Uso atual:

```java
@ExistsInDB(repository = ServiceType_repository.class, method = "findByIdAndCompany_id")
public ServiceType updateServiceType(ServiceType updatedType) {
    return repo.save(updatedType);
}
```

Também é usada antes da exclusão de `ServiceType`.

No estado atual, a implementação ainda é mais direcionada ao caso de `ServiceType`, mas a intenção é torná-la mais genérica no futuro.

## Tratamento de erros

O projeto possui um `GlobalExceptionHandler`.

Tratamentos atuais:

- `InvalidCredentials` retorna HTTP 401
- `AuthenticationFailedException` retorna HTTP 401
- `ElementNotFound` retorna HTTP 404

As respostas retornam um JSON simples com a chave:

```json
{
  "error": "mensagem do erro"
}
```

## Testes

Os testes começaram a ser escritos.

O estado atual indica que já houve execução de testes, inclusive com relatórios do Surefire sendo gerados dentro de `target/surefire-reports`.

A cobertura ainda deve evoluir junto com as próximas funcionalidades, principalmente para:

- autenticação
- autorização
- isolamento por empresa
- fluxo de service types
- exceptions globais
- validações com `@ExistsInDB`

## Funcionalidades já implementadas

- aplicação Spring Boot inicializada
- login de empresa
- estrutura inicial de login de fornecedor
- geração de JWT
- validação de JWT
- envio de token via cookie HTTP-only
- filtro customizado de autenticação
- configuração stateless no Spring Security
- repository JPA para `Company`
- repository JPA para `ServiceType`
- entidade JPA para `Company`
- entidade JPA para `ServiceType`
- listagem de service types por empresa
- criação de service types
- atualização de service types
- exclusão de service types
- validação de existência com annotation customizada
- tratamento global de exceptions principais
- estrutura inicial de dashboard
- primeiros testes e relatórios de execução

## Funcionalidades parciais ou em andamento

- dashboard com dados reais
- CRUD completo de suppliers
- CRUD completo de roles
- CRUD completo de service requests
- associação entre supplier e roles
- associação entre service type e roles
- fluxo completo de candidatura/aceite de fornecedores
- migração completa de JDBC manual para Spring Data JPA
- transformação de todos os modelos principais em entidades JPA
- generalização da annotation `@ExistsInDB`
- tratamento mais preciso de erros de autenticação e token
- padronização final das rotas REST
- testes mais completos

## Funcionalidades futuras planejadas

- upload de documentos
- sistema de notificações
- auditoria
- RBAC
- cookies HttpOnly mais robustos para produção
- refresh token
- logs centralizados
- cache
- paginação
- pesquisa avançada
- histórico de alterações
- dashboard completo
- gerenciamento completo de fornecedores
- gerenciamento completo de solicitações
- isolamento multiempresa em todos os fluxos

## Pontos técnicos de atenção

- O `pom.xml` possui um valor suspeito em `<target>21oi </target>`, que provavelmente deve ser corrigido para `<target>21</target>`.
- O JWT atualmente inclui senha nos claims.
- As senhas parecem ser comparadas em texto puro.
- O ideal é usar `PasswordEncoder`.
- O `AuthFilter` assume a leitura de cookie de forma frágil; o ideal é buscar explicitamente pelo nome `accesstoken`.
- Algumas services ainda são instanciadas manualmente com `new`, como `Dashboard_service`.
- O projeto mistura Spring Data JPA com JDBC manual.
- Algumas rotas ainda retornam `null`.
- `Supplier`, `Role`, `ServiceRequest` e `Application` ainda precisam amadurecer como entidades e fluxos.
- Arquivos dentro de `target/` são artefatos gerados e não deveriam representar código-fonte do projeto.
- O arquivo `.env` deve permanecer fora do versionamento.

## Como rodar

Pré-requisitos:

- Java 21
- Maven
- MySQL
- variáveis de ambiente configuradas

Comando esperado:

```bash
mvn spring-boot:run
```

Variáveis usadas pelo projeto:

- `SECRET_KEY`
- `URL`
- `USER`
- `PASSWORD`

## Fase atual do desenvolvimento

O SupplyGate está em uma fase inicial/intermediária de desenvolvimento backend.

Do ponto de vista de produto, a proposta e o domínio principal já estão bem definidos: empresas, fornecedores, papéis, tipos de serviço e solicitações.

Do ponto de vista técnico, o backend já possui uma base funcional importante:

- autenticação com JWT
- proteção de rotas
- identificação da empresa autenticada
- CRUD inicial de tipos de serviço
- validação reutilizável com AOP
- estrutura em camadas
- início da migração para Spring Data JPA
- primeiros testes

Ao mesmo tempo, ainda existem partes em construção:

- o fluxo completo de fornecedores ainda não está pronto
- service requests ainda não possuem CRUD completo
- roles ainda não possuem CRUD completo
- o dashboard ainda não usa dados reais
- a segurança precisa ser fortalecida antes de produção
- a persistência ainda precisa ser padronizada

Em resumo, o projeto já saiu da etapa puramente conceitual e possui backend funcional em pontos centrais, principalmente autenticação e service types. A próxima grande etapa é consolidar o restante do domínio em JPA, finalizar os CRUDs principais e fortalecer segurança, testes e isolamento multiempresa.

## Filosofia do projeto

O SupplyGate não busca apenas resolver um problema de negócio. Ele também serve como projeto de estudo para aprofundamento em backend com Java e Spring.

Conceitos já aplicados ou em desenvolvimento:

- arquitetura em camadas
- DTO pattern
- repository pattern
- dependency injection
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- JDBC
- reflection
- Spring AOP
- annotations customizadas
- proxies
- bean lifecycle
- relacionamentos JPA
- tratamento global de exceptions
- isolamento multiempresa
- validações reutilizáveis
- testes automatizados
- separação de responsabilidades

O objetivo final é construir um sistema suficientemente completo para demonstrar domínio prático do ecossistema Spring e dos conceitos internos que sustentam frameworks modernos de backend.
