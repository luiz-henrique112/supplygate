#   Domain

## Regras de compatibilidade
- Um `Supplier` é compatível com uma `ServiceRequest` quando possui TODAS as `Roles` exigidas pelo `ServiceType` (não basta ter pelo menos uma, por agora, isso ficará pra depois).

## Ciclo de vida da `Application`
```
PENDING  ->  ACCEPTED    (empresa aprovou)
PENDING  ->  REJECTED    (empresa rejeitou ou aprovou outro)
PENDING  ->  WITHDRAWN   (Supplier desiste)
```
Quando uma `Application` vira `ACCEPTED` pra um `Supplier`, todas as outras `PENDING` da mesma `ServiceRequest` viram `REJECTED` pra os outros (Isso é regra, e não PUT genérico).

## Estados da `ServiceRequest`
```
OPEN → IN_PROGRESS → COMPLETED
  ↓         ↓
CANCELLED CANCELLED
```
`COMPLETED → OPEN` nunca é uma transição válida. Isso é regra de **Service**, não um PUT genérico aceitando qualquer status.
`ServiceRequest` fica invisivel para `Suppliers` após `COMPLETED`
---




## Relações
- `Supplier` N:M `Role` (dono: `Supplier`)
- `ServiceType` N:M `Role` (dono: `ServiceType`)
- `ServiceRequest` N:M `ServiceType` (dono: `ServiceRequest`): uma request tem **um ou mais** types, no mínimo um
- `ServiceRequest` N:1 `Company`
- `Application` N:1 `Supplier` e N:1 `ServiceRequest`