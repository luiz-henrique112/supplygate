# Observations

## `@ExistsInDB` também cumpre isolamento por empresa
A validação usa `findByIdAndCompanyId`, então ela resolve "existe?" e "pertence a essa empresa?" na mesma query — por design, não por acidente. Se o registro existe mas pertence a outra empresa, a query simplesmente não encontra nada, e isso cai no mesmo caminho de erro de "não existe" — o que é o comportamento certo de segurança (não dá pra diferenciar "não existe" de "existe mas não é seu", senão vaza informação pra um possível atacante).

Isso só vale para os métodos que efetivamente usam a annotation. Não é algo automático pra todo o sistema.

## `@ExistsInDB`, do jeito que está implementada, exige que o primeiro parâmetro seja a entidade já montada
O validador (`ExistsInDB_validator`) extrai `id` e `companyId` chamando `.getId()` e `.getCompanyId()` **no primeiro argumento do método anotado**. Isso significa que ela só funciona em métodos que recebem a entidade inteira como parâmetro (ex.: `updateServiceType(ServiceType updatedType)`).

Decisão tomada: padronizar que **todo método anotado com `@ExistsInDB` recebe a entidade como primeiro parâmetro**. Resolve o problema sem precisar mexer no validador.

Troca que essa padronização carrega: `@ExistsInDB` nunca vai cobrir métodos que só recebem IDs soltos (como um `get` simples) — só serve pra update/delete, que naturalmente já têm a entidade em mãos. Isso é uma limitação de escopo consciente, não um bug.

## Método de leitura (`get`) não usa `@ExistsInDB`
Quando o método só recebe `id`/`companyId` soltos (não uma entidade montada), a validação de existência + isolamento é feita direto com `findByIdAndCompanyId(...).orElseThrow(...)`, sem precisar da annotation. Não é duplicação de trabalho — é o equivalente funcional da mesma validação, só que sem o AOP, porque o AOP não se aplicaria de qualquer jeito nesse formato de método.

```java
public Role getRole(Long id, Long companyId) {
    return roleRepository.findByIdAndCompanyId(id, companyId)
        .orElseThrow(() -> new ElementNotFound("Role não encontrada"));
}
```

## Dentro de um método anotado com `@ExistsInDB`, não revalidar
Como o `@Before` do AOP já roda antes do corpo do método, o método em si (update/delete) não precisa chamar `findByIdAndCompanyId` de novo — ele confia que, se chegou até ali, a validação já passou. O corpo só executa a operação (`save`, `delete`).

## Pergunta em aberto pro futuro (não decidida ainda)
Vale criar um segundo "modo" de uso do `@ExistsInDB` que aceite `(id, companyId)` direto, sem entidade montada, pra também cobrir `get`s? Ou manter a regra simples (annotation só pra escrita, leitura sempre manual com `orElseThrow`)?

Inclinação atual: manter como está. A regra fica mais simples de entender, e o `get` com `orElseThrow` já é curto o suficiente sem precisar de mais abstração em cima.

## `Set` nas relações `@ManyToMany` é `java.util.Set`, não um tipo do Hibernate
O Hibernate não cria um tipo de coleção próprio — ele usa as interfaces do `java.util` (`Set`, `List`, etc.) e, por baixo dos panos, costuma envolver numa implementação própria (`PersistentSet`) pra rastrear mudanças e fazer lazy loading. Isso é transparente: no código, declara e usa como `Set` comum (`import java.util.Set`).

`Set` é preferido a `List` em `@ManyToMany` porque não permite duplicatas — o que faz sentido de domínio (um Supplier não deveria ter a mesma Role duplicada na coleção).

## Dono da relação em `@ManyToMany` (`Supplier`↔`Role`, `ServiceType`↔`Role`)
"Dono" é conceito só do JPA/Hibernate, não existe no banco — a tabela intermediária não tem direção. O dono é quem declara o `@JoinTable` e é consultado pelo Hibernate pra gerar os `INSERT`/`DELETE` na tabela de junção. O outro lado usa `mappedBy` e só reflete a relação pra leitura — alterar só esse lado não persiste nada.

Analogia que fixou o conceito: **dono = porta** (é por ali que entra, muda, desfaz o vínculo de verdade). **Inverso = janela** (só mostra o que já está lá, não tem poder de ação próprio — mas reflete automaticamente qualquer mudança feita pela porta).

Decisão tomada: `Supplier` dono de `Supplier↔Role`, `ServiceType` dono de `ServiceType↔Role`. `Role` fica como lado passivo/inverso nas duas relações — vira uma entidade mais simples, só existindo pra ser referenciada, sem lógica de persistência própria pros vínculos.

Importante: quem decide **que** o vínculo deve existir (regra de autorização, verificação de `company_id`) é a Service/Company — isso é camada de negócio. "Dono da relação" é decisão técnica de mapeamento, e são coisas diferentes que não devem se confundir.

## `jakarta.persistence.*`, não `javax.persistence.*`
No Spring Boot 3.x (seu caso: 3.2.5), o pacote correto é `jakarta.persistence.*`. `javax.persistence.*` era o nome antigo, pré Spring Boot 3 — incompatível com a versão atual, gera erro de compilação se misturado.

## Convenção de getter/setter (JavaBeans) importa de verdade pro Spring
`getName()`, nunca `get_name()`. Isso não é estilo — Jackson (serialização JSON), Lombok, Hibernate (quando acessa via getter/setter) e Spring Data JPA dependem dessa convenção via reflection pra funcionar. CamelCase, prefixo `get`/`is`/`set` + nome do campo com primeira letra maiúscula.

Nomes de coluna no banco podem ser snake_case (`company_id` via `@Column(name = "company_id")`), mas o campo Java e os getters/setters seguem camelCase sempre (`companyId` / `getCompanyId()`).