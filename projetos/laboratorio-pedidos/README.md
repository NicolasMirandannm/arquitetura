# Laboratório: API de pedidos

- Objetivo de aprendizado: laboratório evolutivo da formação. Começa com requisitos e C4 (M1), refatoração (M2), arquitetura de código (M3), DDD (M4) e vai acrescentando componentes só no módulo que os exige (ver seção 8 de `metodo/ROADMAP.md`).
- Stack: Java, Spring Boot, PostgreSQL, cobrança simulada. Versões: definir ao criar o `app/`.
- Estrutura: `sessoes/` (uma por sessão), `docs/adr/`, `docs/diagramas/`, `docs/experimentos/`, `app/` (código, ainda não criado).
- Estado (11/12/2026): `app/` em Java 21 puro, monólito modular `lab.loja` (catalogo, pagamentos, pedidos; eventos em memória) com testes e teste de arquitetura por jdeps; rodar com `bash build.sh`. Sem ADR nem experimento ainda (ADR de organização pendente, R13).
- Limitações: dados sintéticos; medições de desempenho na nuvem têm ruído (ver `progresso/AMBIENTE.md`).
