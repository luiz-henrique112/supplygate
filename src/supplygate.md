# SupplyGate

## Visão Geral

O SupplyGate é um sistema web de gestão e intermediação de serviços entre empresas contratantes e fornecedores especializados.

Seu objetivo é permitir que empresas encontrem, organizem e acompanhem solicitações de serviços (Service Requests) de maneira centralizada, enquanto fornecedores recebem apenas as solicitações compatíveis com sua área de atuação.

A ideia é funcionar como um "hub" de prestação de serviços corporativos, onde diferentes empresas podem contratar diversos tipos de serviços através de uma única plataforma.

---

# Problema que o sistema resolve

Imagine uma empresa que precise contratar diversos serviços durante o mês.

Exemplo:

- Transporte
- Limpeza
- Segurança
- Manutenção
- Jardinagem
- Construção
- Logística

Hoje normalmente isso exige contato manual com vários fornecedores diferentes.

O SupplyGate centraliza esse processo.

A empresa apenas abre uma solicitação de serviço e o sistema identifica quais fornecedores podem executá-la.

---

# Conceito principal

O SupplyGate gira em torno de alguns conceitos fundamentais.

## Company

Representa a empresa contratante.

É quem utiliza a plataforma para solicitar serviços.

Exemplos:

- Supermercado
- Hospital
- Indústria
- Escritório
- Faculdade

Cada Company possui seus próprios dados, seus próprios fornecedores e seus próprios tipos de serviço.

---

## Supplier

Representa o fornecedor.

É quem executa os serviços.

Exemplos:

- Transportadora
- Empresa de limpeza
- Empresa de segurança
- Prestador autônomo
- Oficina

O Supplier não executa qualquer serviço.

Ele executa apenas serviços compatíveis com seus papéis (Roles).

---

## Role

Role representa uma profissão ou especialidade.

Exemplos:

- Caminhoneiro
- Eletricista
- Jardineiro
- Pintor
- Faxineiro
- Vigia

Um Supplier pode possuir vários Roles.

---

## ServiceType

Representa um tipo de serviço disponível para uma Company.

Exemplos:

- Transporte
- Jardinagem
- Segurança
- Limpeza
- Pintura

Cada ServiceType define quais Roles podem executá-lo.

Exemplo:

ServiceType:

Transporte

Roles permitidos:

- Caminhoneiro
- Motorista

Outro exemplo:

ServiceType:

Jardinagem

Roles permitidos:

- Jardineiro

---

## Service Request

É uma solicitação de serviço criada pela Company.

Ela possui informações como:

- título
- descrição
- tipo de serviço
- prioridade
- data
- status
- empresa responsável
- fornecedor responsável

Estados possíveis:

- Open
- Pending
- In Progress
- Completed
- Cancelled

---

# Fluxo geral

Empresa entra no sistema

↓

Cria um Service Request

↓

Seleciona um ServiceType

↓

O sistema encontra fornecedores compatíveis

↓

Fornecedor aceita

↓

Serviço fica "In Progress"

↓

Fornecedor conclui

↓

Empresa confirma

↓

Completed

---

# Exemplo completo

Empresa:

Hospital Central

Necessidade:

Transportar medicamentos.

A empresa cria:

Service Request

Tipo:

Transporte

O sistema verifica:

ServiceType = Transporte

↓

Roles permitidos:

- Caminhoneiro
- Motorista

↓

Procura Suppliers com esses Roles

↓

Mostra apenas eles.

---

Outro exemplo

Empresa:

Shopping

Necessidade:

Serviço de limpeza.

ServiceType:

Limpeza

Roles:

- Faxineiro

O sistema retorna apenas fornecedores que possuem esse Role.

---

# Isolamento entre empresas

Cada Company possui seus próprios dados.

Ou seja,

Company A nunca pode visualizar:

- Service Types da Company B
- Suppliers da Company B
- Service Requests da Company B

Toda consulta deve ser filtrada utilizando o Company ID presente no token JWT.

---

# Segurança

Atualmente o sistema utiliza autenticação baseada em JWT.

Fluxo:

Login

↓

Backend valida email e senha

↓

Gera JWT

↓

Frontend envia JWT em todas as requisições

↓

Backend valida o token através de um filtro (AuthFilter)

↓

Request segue normalmente.

No futuro pretende-se substituir o armazenamento do token por Cookies HttpOnly.

---

# Arquitetura

Frontend

- React
- React Router
- CSS Modules

Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven

Banco

- MySQL

---

# Organização do Backend

Controller

Responsável apenas por receber requisições HTTP.

↓

Service

Contém regras de negócio.

↓

Repository

Responsável pelo acesso ao banco utilizando Spring Data JPA.

↓

Banco

---

# DTOs

A comunicação entre Controller e Frontend ocorre através de DTOs.

As Entities não são expostas diretamente.

---

# Repositories

O projeto utiliza Spring Data JPA.

Exemplo:

```java
Optional<ServiceType> findByIdAndCompany_Id(int id, int companyId);
```

O Spring gera automaticamente a consulta SQL.

---

# Relacionamentos

As Entities utilizam relacionamentos JPA.

Exemplo:

ServiceType

↓

ManyToOne

↓

Company

Ou seja,

uma Company possui vários ServiceTypes.

Cada ServiceType pertence a apenas uma Company.

---

# Sistema de validações

O projeto começou a implementar validações reutilizáveis utilizando Spring AOP.

Foi criada uma annotation personalizada:

```java
@ExistsInDB(...)
```

Objetivo:

Antes da execução do método anotado, verificar automaticamente se o registro realmente existe no banco.

Fluxo:

Controller

↓

Método anotado

↓

Proxy criado pelo Spring

↓

@Before

↓

Reflection

↓

Repository

↓

Validação

↓

Método original

Essa arquitetura reduz repetição de código entre diferentes Services.

---

# Dashboard

O Dashboard apresenta indicadores importantes da empresa.

Exemplos:

- Solicitações abertas
- Solicitações canceladas
- Solicitações em andamento
- Solicitações concluídas hoje

Esses indicadores são carregados via endpoint próprio.

---

# Estrutura de autenticação

Fluxo atual

Frontend

↓

POST /api/login

↓

Backend valida credenciais

↓

JWT

↓

Frontend envia

Authorization:

Bearer token

↓

AuthFilter

↓

Controller

---

# Funcionalidades implementadas

✔ Login

✔ JWT

✔ Spring Security

✔ Auth Filter

✔ DTOs

✔ Dashboard

✔ CRUD inicial de Service Types

✔ Spring Data JPA

✔ Relacionamentos JPA

✔ Validação automática via Annotation + AOP (em desenvolvimento)

---

# Funcionalidades futuras

- CRUD completo de Suppliers
- CRUD completo de Roles
- CRUD completo de Service Requests
- Associação Supplier ↔ Roles
- Associação ServiceType ↔ Roles
- Dashboard completo
- Upload de documentos
- Sistema de notificações
- Auditoria
- RBAC (Role Based Access Control)
- Cookies HttpOnly
- Refresh Token
- Logs centralizados
- Cache
- Paginação
- Pesquisa avançada
- Histórico de alterações

---

# Filosofia do projeto

O SupplyGate não busca apenas resolver um problema de negócio.

Ele também serve como projeto de estudo para aprofundamento em desenvolvimento Backend utilizando Java e Spring.

Alguns dos conceitos estudados e aplicados durante seu desenvolvimento incluem:

- Arquitetura em camadas
- DTO Pattern
- Repository Pattern
- Dependency Injection
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- Reflection
- Spring AOP
- Annotations customizadas
- Proxies
- Bean Lifecycle
- Relacionamentos JPA
- Clean Code
- Separação de responsabilidades
- Escalabilidade
- Reutilização de código

O objetivo final é construir um sistema suficientemente complexo para demonstrar domínio tanto das ferramentas do ecossistema Spring quanto dos conceitos internos que fazem esses frameworks funcionarem.