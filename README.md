# Pilar 3 - Polimorfismo

Exercício sobre o pilar de **Polimorfismo** da Programação Orientada a Objetos, usando as classes `Animal`, `Cachorro` e `Gato` em Java.

## Sobre

Esse projeto continua direto de onde o **Pilar 2 (Herança)** parou. Vale entender a ligação entre os dois antes de mexer no código:

No pilar 2, criamos `Animal` como classe pai e `Cachorro` como classe filha, usando `extends`. O `Cachorro` herdou tudo de `Animal` (o `nome`, a `idade`, o `dormir()`) e sobrescreveu o `comer()` com seu próprio comportamento (`@Override`). Isso já era polimorfismo acontecendo, só que ainda não havíamos explorado a parte mais poderosa dele.

Aqui no pilar 3, duas coisas mudam:

1. **Entra uma segunda classe filha**, `Gato`, que também estende `Animal` e também sobrescreve `comer()`, mas com um comportamento diferente do `Cachorro`.
2. **A gente passa a tratar `Cachorro` e `Gato` como se fossem só `Animal`.** Ou seja, em vez de declarar `Cachorro rex = new Cachorro(...)`, a gente declara `Animal animal1 = new Cachorro(...)`. O tipo da variável é o pai (`Animal`), mas o objeto de verdade guardado nela é do tipo filho (`Cachorro` ou `Gato`).

É exatamente isso que é polimorfismo: a mesma variável (`Animal`), a mesma chamada de método (`.comer()`), mas o comportamento que executa depende do tipo real do objeto por trás — não do tipo declarado da variável. O `Cachorro` come ração, o `Gato` come peixe, e cada um "sabe" fazer isso sozinho, mesmo sendo chamado da mesma forma.

Por isso o polimorfismo depende da herança: sem o `extends` e sem o `@Override` do pilar 2, não teria como o `Animal` "virar" um `Cachorro` ou um `Gato` na hora de rodar o programa. A herança monta a estrutura (o parentesco entre as classes); o polimorfismo é o que você ganha de recompensa por ter montado essa estrutura direito — a possibilidade de tratar tipos diferentes de forma uniforme, sem precisar de um `if` pra cada tipo.

O exemplo mais forte disso está na lista: `List<Animal> animais = List.of(animal1, animal2)` guarda um `Cachorro` e um `Gato` lado a lado, como se fossem farinha do mesmo saco. No `for`, a gente chama `a.comer()` pra cada um sem saber (nem precisar saber) qual é qual — e cada objeto responde com o seu próprio comportamento.

## Estrutura

```
Animal.java     # Classe pai (vem do pilar 2)
Cachorro.java   # Classe filha, sobrescreve comer() (vem do pilar 2)
Gato.java       # Nova classe filha, também sobrescreve comer()
Main.java       # Demonstra polimorfismo: mesma variável Animal, comportamentos diferentes
```

## Como executar

```bash
javac Animal.java Cachorro.java Gato.java Main.java
java Main
```

### Saída esperada

```
Rex está comendo ração.
Mimi está comendo peixe.
Rex está comendo ração.
Mimi está comendo peixe.
```

## Tecnologias

- Java
