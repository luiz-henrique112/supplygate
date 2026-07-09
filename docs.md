# SupplyGate Backend

## Visão geral

O SupplyGate é um sistema web para gestão e intermediação de serviços entre empresas contratantes e fornecedores.

O backend deste repositório é responsável por autenticar usuários, proteger rotas, organizar dados por empresa e expor endpoints para funcionalidades como dashboard e tipos de serviço.

A ideia central do projeto é permitir que uma `Company` crie solicitações de serviço e que fornecedores compatíveis possam atendê-las conforme seus papéis/especialidades.

## Problema resolvido

Empresas normalmente precisam contratar diferentes serviços ao longo do mês, como transporte, limpeza, segurança, manutenção, jardinagem, construção e logística.

Sem uma plataforma centralizada, esse processo costuma exigir contato manual com vários fornecedores.

O SupplyGate centraliza esse fluxo:

1. A empresa acessa a plataforma.
2. A empresa cria uma solicitação de serviço.
3. A solicitação é associada a um tipo de serviço.
4. O sistema identifica fornecedores compatíveis.
5. O fornecedor aceita ou executa o serviço.
6. A empresa acompanha o andamento até a conclusão.

## Stack técnica

- Java 21
- Spring Boot 3.2.5
- Spring Web
- Spring Security
- Spring Data JPA
- Hibernate
- JDBC
- Maven
- MySQL
- Auth0 Java JWT
- java-dotenv
- Lombok
- Spring AOP

## Estrutura do projeto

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

## Arquitetura

O projeto segue uma arquitetura em camadas:

```text
Controller -> Service -> Repository -> Banco de dados
```

- `controller`: recebe requisições HTTP e retorna respostas para o cliente.
- `service`: concentra regras de negócio.
- `repository`: acessa dados via Spring Data JPA ou JDBC manual.
- `models/entities`: representa entidades do domínio.
- `models/dto`: define objetos de entrada e saída da API.
- `security`: concentra autenticação, JWT, filtros e configurações do Spring Security.
- `rules`: contém exceptions, annotations e validadores reutilizáveis.

## Estado atual da persistência

O backend está em uma fase de transição entre duas abordagens de acesso a dados:

- Spring Data JPA já é usado para `Company` e `ServiceType`.
- JDBC manual ainda aparece em classes como `CompanyOPS_data_manipulation`, `Supplier_data_manipulation` e outras classes dentro de `repository/*_DB_manipulation`.

Essa transição indica que o projeto está migrando gradualmente para repositories do Spring Data JPA.

## Modelo de domínio

### Company

Representa a empresa contratante.

No código atual, `Company` já é uma entidade JPA mapeada para a tabela `companies`.

Campos principais:

- `id`
- `name`
- `email`
- `password`

### Supplier

Representa o fornecedor que presta serviços.

No estado atual, `Supplier` ainda é um POJO simples, sem anotações JPA.

Campos principais:

- `id`
- `company_id`
- `role_id`
- `name`
- `email`
- `password`

### Role

Representa uma especialidade ou papel profissional de um fornecedor.

Exemplos:

- motorista
- eletricista
- jardineiro
- faxineiro
- vigia

No estado atual, `Role` ainda é um POJO simples.

### ServiceType

Representa um tipo de serviço disponível para uma empresa.

No código atual, `ServiceType` já é uma entidade JPA mapeada para a tabela `servicetypes`.

Campos principais:

- `id`
- `company`
- `name`
- `description`

Relacionamento atual:

- muitos `ServiceType` pertencem a uma `Company`
- o relacionamento é feito com `@ManyToOne` e `@JoinColumn(name = "company_id")`

### ServiceRequest

Representa uma solicitação de serviço criada por uma empresa.

No estado atual, `ServiceRequest` ainda é um POJO simples.

Campos principais:

- `id`
- `company_id`
- `serviceType_id`
- `name`
- `description`

### Application

Representa uma possível candidatura, associação ou aplicação de fornecedor a uma empresa/serviço.

No estado atual, a classe ainda está inicial.

## Autenticação e segurança

O backend usa Spring Security com JWT.

Configuração principal:

- CSRF desabilitado.
- Sessão stateless.
- Form login desabilitado.
- HTTP Basic desabilitado.
- CORS habilitado.
- `/api/login` liberado.
- Demais rotas exigem autenticação.
- `AuthFilter` roda antes de `UsernamePasswordAuthenticationFilter`.

### Fluxo de login

1. Cliente envia `POST /api/login`.
2. `Login_Controller` recebe um `Login_DTO`.
3. `AuthService` valida o tipo de usuário.
4. Para `COMPANY`, busca a empresa por email via `Company_repository`.
5. Se a senha confere, `JWT_security` gera o token.
6. O token é enviado em cookie HTTP-only chamado `accesstoken`.
7. A resposta também retorna o `userType`.

### Token JWT

`JWT_security` gera tokens para:

- company
- supplier

O token possui expiração de 1 hora.

Para empresas, o token inclui claims como:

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

Observação técnica: atualmente dados sensíveis como senha são incluídos no token. Esse ponto deve ser revisto antes de um ambiente de produção.

### AuthFilter

O `AuthFilter`:

- ignora `/api/login`
- ignora requisições `OPTIONS`
- lê o primeiro cookie da requisição
- decodifica o JWT
- identifica o `subject`
- para `company`, adiciona `company_id` no request
- popula o `SecurityContext`

O isolamento por empresa depende do `company_id` obtido a partir do token.

## Endpoints atuais

### Login

```http
POST /api/login
```

Responsável por autenticar o usuário.

Entrada esperada:

- `name`
- `email`
- `password`
- `userType`

Retorno atual:

- cookie `accesstoken`
- body com `userType`

### Dashboard da empresa

```http
GET /api/company/dashboard
```

Requer autenticação.

Usa o `company_id` extraído do token.

Retorno atual:

- `opened_req`
- `cancelled_req`
- `reqs_in_progress`
- `completed_today`

Observação: no estado atual, o service retorna valores baseados no próprio `company_id`, funcionando como estrutura inicial para o dashboard.

### Listar tipos de serviço

```http
GET /api/company/service-types/get-service-types
```

Requer autenticação.

Busca todos os `ServiceType` associados à empresa autenticada.

O filtro é feito pelo `company_id` presente no request.

### Atualizar tipo de serviço

```http
PATCH /api/company/service-types/update-service-type/{id}
```

Requer autenticação.

Recebe um `UpdateServiceTypeDTO` com:

- `name`
- `description`

Antes de atualizar, usa a annotation `@ExistsInDB` para verificar se o registro existe para a empresa autenticada.

### Endpoints reservados ou ainda não implementados

Os seguintes endpoints existem no controller, mas ainda retornam `null` ou estão como placeholders:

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

## DTOs

O projeto usa DTOs para comunicação entre frontend e backend.

DTOs identificados:

- `Login_DTO`
- `Token_DTO`
- `Dashboard_DTO`
- `ServiceType_register_DTO`
- `UpdateServiceTypeDTO`
- `Supplier_register_DTO`
- `Suplier_response_DTO`
- `Role_register_DTO`
- `Role_response_DTO`
- `Service_register_DTO`
- `Service_response_DTO`

## Tratamento de erros

O projeto possui um `GlobalExceptionHandler` com tratamento para:

- `InvalidCredentials` -> HTTP 401
- `AuthenticationFailedException` -> HTTP 401
- `ElementNotFound` -> HTTP 404

As respostas usam um body simples com a chave `error`.

## Validação reutilizável com AOP

O projeto iniciou uma estrutura de validação automática usando:

- annotation customizada `@ExistsInDB`
- aspect `ExistsInDB_validator`
- reflection
- repositories do Spring

Exemplo de uso atual:

```java
@ExistsInDB(repository = ServiceType_repository.class, method = "findByIdAndCompany_id")
public ServiceType updateServiceType(ServiceType newType) {
    return repo.save(newType);
}
```

Objetivo:

Antes de executar um método anotado, verificar se o recurso existe no banco para aquela empresa.

No estado atual, a implementação está direcionada para `ServiceType` e ainda possui comentários indicando a intenção de torná-la universal para outras entidades.

## Funcionalidades já implementadas

- Aplicação Spring Boot inicializada.
- Login de empresa.
- Estrutura de login de fornecedor.
- Geração e validação de JWT.
- Cookie HTTP-only para armazenar token.
- Filtro de autenticação customizado.
- Configuração de segurança stateless.
- Repositories JPA para `Company` e `ServiceType`.
- Entidades JPA para `Company` e `ServiceType`.
- Listagem de tipos de serviço por empresa.
- Atualização de tipo de serviço.
- Tratamento global de algumas exceptions.
- Estrutura inicial de dashboard.
- Annotation customizada de validação com AOP.

## Funcionalidades em andamento ou parciais

- CRUD completo de fornecedores.
- CRUD completo de roles.
- CRUD completo de service requests.
- Dashboard com dados reais.
- Migração completa de JDBC manual para Spring Data JPA.
- Universalização da annotation `@ExistsInDB`.
- Implementação completa do fluxo de fornecedores.
- Melhor tratamento de erros de token.
- Organização final dos endpoints da área da empresa.

## Pontos técnicos de atenção

- O `pom.xml` possui `<target>21oi </target>`, que provavelmente deve ser corrigido para `<target>21</target>`.
- O token JWT atualmente inclui senha como claim, o que deve ser removido por segurança.
- O `AuthFilter` assume que o primeiro cookie da requisição é o token; o ideal é buscar pelo nome `accesstoken`.
- Algumas services são instanciadas manualmente com `new`, como `Dashboard_service`, em vez de serem injetadas pelo Spring.
- Há mistura entre JPA e JDBC manual.
- Algumas classes ainda não são entidades JPA, apesar de representarem dados de domínio.
- Alguns endpoints retornam `null` e precisam de implementação.
- Senhas parecem ser comparadas em texto puro; o ideal é usar hash com `PasswordEncoder`.
- O cookie está com `secure(false)` e `domain("localhost")`, adequado apenas para desenvolvimento local.

## Como rodar

Pré-requisitos:

- Java 21
- Maven
- MySQL
- Variáveis de ambiente configuradas para banco e JWT

Comando esperado:

```bash
mvn spring-boot:run
```

O projeto usa `java-dotenv` para carregar variáveis como:

- `SECRET_KEY`
- `URL`
- `USER`
- `PASSWORD`

## Próximos passos sugeridos

1. Corrigir o `pom.xml` para garantir compilação com Java 21.
2. Remover senha dos claims do JWT.
3. Criar `PasswordEncoder` para armazenar e validar senhas com hash.
4. Padronizar persistência com Spring Data JPA.
5. Transformar `Supplier`, `Role`, `ServiceRequest` e `Application` em entidades JPA.
6. Implementar repositories para as entidades restantes.
7. Finalizar CRUD de `ServiceType`.
8. Implementar CRUD de `Supplier`, `Role` e `ServiceRequest`.
9. Injetar services pelo Spring em vez de instanciar manualmente.
10. Melhorar o `AuthFilter` para buscar cookie por nome.
11. Criar testes para autenticação, autorização e isolamento por empresa.
12. Revisar nomes de rotas para manter padronização REST.

## Filosofia do projeto

O SupplyGate também funciona como projeto de estudo de backend com Java e Spring.

Conceitos já aplicados ou em estudo:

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
- exceptions globais
- isolamento multiempresa por token
- separação de responsabilidades


Testes também começaram a ser escritos, ainda virão mais.