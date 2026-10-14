# SupplyGate — Guia de Conclusão

> **Regra de ouro deste documento:** ele existe pra você **terminar** o projeto, não pra alimentá-lo infinitamente. Toda vez que bater uma vontade de "seria legal adicionar X", a resposta por padrão é `FUTURE.md`, não o código.

---

## 1. Frase-guia

> **O SupplyGate está concluído quando uma empresa consegue abrir uma solicitação, o sistema achar fornecedores compatíveis por Role, um fornecedor aceitar, e a empresa confirmar a conclusão — tudo autenticado e isolado por empresa.**

Esse é o **core loop**. Tudo que não participa dele é pós-MVP: upload de arquivo, notificação, auditoria, RBAC, cache, fila, refresh token sofisticado, avaliação de fornecedor. Isso tudo vai pro `FUTURE.md`, não pro sprint atual.

O projeto já provou o conceito (auth + ServiceType funcionando). A fase agora não é "inventar", é **consolidar, conectar e fechar o ciclo.**

---

## 2. Modelo de domínio decidido

Pra não ficar reabrindo essa discussão, aqui vai o modelo fechado:

```
Company
 ├─ 1:N ServiceType ──N:M── Role
 ├─ 1:N Supplier ────N:M── Role
 └─ 1:N ServiceRequest
         ├─ N:1 ServiceType
         ├─ N:1 Supplier (selecionado, nullable até seleção)
         └─ 1:N Application
                 └─ N:1 Supplier
```

**Regra de compatibilidade (MVP):** um Supplier é compatível com uma ServiceRequest quando possui **todas** as Roles exigidas pelo ServiceType daquela request. (Regra "possui pelo menos uma" fica como variante futura, se quiser testar depois.)

**Application existe para quê:** é o registro de candidatura. Fluxo: Supplier compatível vê a request → se candidata (`Application PENDING`) → Company escolhe um candidato → `ACCEPTED`, os demais `REJECTED` automaticamente.

Estados de `Application`:
```
PENDING → ACCEPTED
PENDING → REJECTED
PENDING → WITHDRAWN (supplier desiste)
```

Estados de `ServiceRequest` (versão simples, sem over-engineering):
```
OPEN → IN_PROGRESS → COMPLETED
  ↓         ↓
CANCELLED CANCELLED
```
`COMPLETED → OPEN` nunca é uma transição válida. Isso é regra de **Service**, não um PUT genérico aceitando qualquer status.

---

## 3. Ordem de desenvolvimento

A dependência entre essas fases é real — pular uma trava a próxima.

### Fase 1 — Supplier e Role como entidades JPA completas
- [ ] `Supplier` e `Role` com repository JPA (hoje são manuais/parciais)
- [ ] Relação `N:M` entre `Supplier` e `Role`
- [ ] Relação `N:M` entre `ServiceType` e `Role`
- [ ] CRUD básico de ambos, isolado por `company_id`

### Fase 2 — ServiceRequest
- [ ] Entidade JPA com os campos: título, descrição, serviceType, prioridade, data, status, company
- [ ] Criar, consultar, cancelar (só quando `OPEN`)
- [ ] Sem lógica de matching ainda — só o CRUD básico funcionando

### Fase 3 — Matching
- [ ] Dado um `ServiceRequest`, buscar `Supplier`s cujo conjunto de Roles cobre as Roles exigidas pelo `ServiceType`
- [ ] Essa é a parte mais interessante tecnicamente — vale usar JPQL ou Specification em vez de só `findBy` derivado
- [ ] Testar isoladamente: fornecedor compatível aparece, incompatível não aparece

### Fase 4 — Application (candidatura)
- [ ] Supplier lista requests compatíveis e se candidata
- [ ] Company lista candidaturas de uma request
- [ ] Company seleciona um candidato → `ServiceRequest.supplier` preenchido, `status = IN_PROGRESS`, demais applications `REJECTED`

### Fase 5 — Execução e conclusão
- [ ] Supplier marca conclusão (ou já conclui direto, se você não quiser o fluxo de dupla confirmação)
- [ ] Company confirma → `status = COMPLETED`
- [ ] Nesse ponto: **core loop fechado, MVP funcional de ponta a ponta.** 🎯

### Fase 6 — Segurança (antes de qualquer polimento)
- [ ] `PasswordEncoder` em vez de comparação em texto puro
- [ ] Tirar `password` dos claims do JWT
- [ ] `AuthFilter` lendo o cookie explicitamente pelo nome `accesstoken`
- [ ] Corrigir o `<target>21oi</target>` torto no `pom.xml`

### Fase 7 — Dashboard real
- [ ] Trocar os placeholders por queries reais: abertas, em andamento, concluídas hoje, canceladas

### Fase 8 — Testes (prioridade, não tudo)
- [ ] Autenticação (login válido/inválido, token expirado, rota sem auth)
- [ ] Multi-tenancy (Company A não lê/altera/exclui dados de Company B) — **isso é o teste mais importante do projeto**
- [ ] Matching (compatível aparece, incompatível não aparece)
- [ ] Transições de estado inválidas são rejeitadas

### Fase 9 — Docker e encerramento
- [ ] `docker-compose` com backend + frontend + MySQL
- [ ] README atualizado (setup, endpoints, decisões)
- [ ] Remover código morto, endpoints placeholder não implementados
- [ ] Rodar o fluxo completo manualmente uma última vez
- [ ] **Parar.**

### Fase 10 — Só depois disso: generalizar o `@ExistsInDB`
É tentador mexer nisso antes, porque é a parte mais "elegante" tecnicamente. Mas hoje só tem um uso real (`ServiceType`). Generalizar agora é abstração sem necessidade. Volte a ela quando `Supplier`, `Role` e `ServiceRequest` também precisarem da mesma validação — aí a generalização nasce de um problema real, não hipotético.

---

## 4. Camadas: quem faz o quê

```
Controller → recebe HTTP, valida entrada, chama Service, devolve resposta
Service    → regra de negócio, autorização contextual, transições de estado
Repository → só busca/persiste dado, sem decidir nada
```

Regra prática antes de escrever uma classe ou método:
> "Que responsabilidade do domínio isso representa?"

Se a resposta for "nenhuma, é só porque parece organizado", não crie ainda.

**Exemplo de autorização em `selectSupplier`:** a Service precisa checar, nessa ordem — request existe → pertence à Company autenticada → está em estado que permite seleção → supplier existe → supplier tem candidatura válida → só então atualiza o estado. Isso é autorização contextual, não só "supplier existe".

---

## 5. O que NÃO entra agora

Pra não reabrir escopo no meio do caminho:

- Kafka/RabbitMQ, microsserviços, Kubernetes
- Sistema de pagamento, chat, avaliação de fornecedor
- IA, marketplace sofisticado de candidaturas
- Notificações complexas, auditoria completa
- Refresh token elaborado, múltiplas estratégias de cache

Tudo isso é legítimo como ideia — mas é `FUTURE.md`, não backlog ativo.

---

## 6. Definition of Done

O projeto está pronto quando, sem exceção:

- [ ] Company e Supplier autenticam
- [ ] Company gerencia ServiceType, Role, Supplier
- [ ] Company cria ServiceRequest
- [ ] Sistema acha fornecedores compatíveis via Role
- [ ] Supplier se candidata, Company escolhe
- [ ] Fluxo chega em `COMPLETED`
- [ ] Multi-tenancy comprovado por teste (não só "deveria funcionar")
- [ ] PasswordEncoder + JWT sem senha no claim
- [ ] Dashboard com dados reais
- [ ] Docker sobe o projeto inteiro
- [ ] README reflete o estado real do sistema

Quando isso estiver marcado: **pare.** Funcionalidade nova vira v2.

---

## 7. Regra prática pra qualquer ideia nova que surgir

Antes de codar algo que não estava nesse roteiro, pergunte:

1. Isso é parte do core loop?
2. É necessário pro MVP ou só "seria legal"?
3. Vai atrasar o encerramento?

Se a resposta sincera for "não é necessário agora" → `FUTURE.md` e segue o roteiro.
