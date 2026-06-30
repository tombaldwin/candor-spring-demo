# candor Spring demo

A 30-second demo of **[candor](https://candor.poly.io)** — the capability gate for code — catching an
architecture violation that code review misses.

## The service

A small layered order service:

| package | role |
|---|---|
| `com.shop.web` | `OrderController` — the HTTP entry point |
| `com.shop.service` | `OrderService` — `@Transactional`; persists via the repository |
| `com.shop.persistence` | `OrderRepository` — a Spring Data `CrudRepository` |
| `com.shop.domain` | `Order`, `FxRates`, `Quote` — *pure business logic… or so it looks* |

The architecture rule is one line — [`arch.policy`](arch.policy):

```
deny Net Db Fs com.shop.domain   # the domain is pure business logic — no I/O, even transitively
```

## The bug

`Order.priceGBP()` reads like pure pricing arithmetic. But **three calls deep** —
`Order.priceGBP → FxRates.gbpPer → Quote.fetch` — it opens an HTTP connection. A reviewer skims
`priceGBP`, sees a multiplication, and approves it; the network call is hidden two files away.

## Run it

```sh
./run.sh
```

(Needs a JDK and [jbang](https://jbang.dev). **No Spring install** — the handful of
`org.springframework.*` / `javax.*` types here are minimal annotation stubs so the demo builds with just
a compiler. candor reads the compiled bytecode either way, and is genuinely Spring-aware on a real app.)

candor fails the CI gate (**exit 1**):

```
[AS-EFF-006] `com.shop.domain.Order.priceGBP` performs { Net }, forbidden by policy (scope `com.shop.domain`): `deny Net Db Fs com.shop.domain`
[AS-EFF-006] `com.shop.domain.FxRates.gbpPer`  performs { Net }, …
[AS-EFF-006] `com.shop.domain.Quote.fetch`     performs { Net }, …
```

and shows the call path review missed:

```
com.shop.domain.Order.priceGBP
  → com.shop.domain.FxRates.gbpPer
    → com.shop.domain.Quote.fetch   [Net source @ Quote.java:6]
```

Note what candor does **not** flag: the legitimate database write in `OrderService` (the persistence
layer's job, reached through the service). candor tracks *which* layer actually performs an effect,
transitively — so it's precision, not "alarm on everything."

## What candor is

candor maps which functions in your code can reach the network, filesystem, database or a subprocess —
across the whole call graph, on real bytecode — and turns your architecture rules into a CI gate. Engines
for the JVM, Rust, TypeScript and Swift, conforming to one shared spec. Open source (MIT / Apache-2.0).

→ **[candor.poly.io](https://candor.poly.io)** · built by **[Polymorphism](https://www.poly.io)**
