# Histórico do plano (pessoal)

Mudanças no método genérico ficam em `metodo/CHANGELOG.md`. Aqui, o que mudou no plano deste estudante.

## 2026-12-11 — Novo M15 (fitness functions), no fim do plano
- Motivo: na sessão do M3, o estudante se interessou por fitness functions e quer conhecer as ferramentas a fundo, entender como fazer à mão e como configurar cada uma; avalia que é complexo de implementar e quer um marco só para isso, deixado para o final.
- Mudanças: método v3.2 com o M15 depois do M14. No M3 ficam só a ideia de fitness function e as regras estruturais feitas no laboratório (jdeps).
- Decisões do estudante na mesma sessão: exercício do M1 (R07) fica para depois de concluir todos os módulos, junto com R04/R05; foco agora é avançar nos marcos e praticar.
- Impacto no progresso: nenhum módulo muda de estado.

## 2026-12-09 — M2 pulado com evidência; sessões em modo local sem git
- M2 substituído por teste prático de revisão de código e dado como pulado com evidência (`2026-12-09-m2-teste-pratico.md`). Próximo: M3.
- Revisões verbais de conceitos básicos (R04, R05) adiadas pelo estudante para depois de todos os módulos.
- Sessões pelo chat com a pasta local conectada, sem git (o chat não alcança o GitHub). A pasta local é a fonte de estado; protocolo atualizado com a seção "Sessão local pelo chat".

## 2026-12-09 — M2 trocado por teste prático
- Motivo: o estudante avalia que design de código (SOLID, princípios) importa pouco para o objetivo dele, porque a IA aplica bem, e que aprende melhor na prática do que com teoria abstrata. Prioriza modularização e ferramentas do Java para performance.
- Mudanças: a aula do M2 é substituída por um teste prático (revisar código com problemas de design). Se ele passar, o M2 é pulado com evidência e segue-se para o M3. A antecipação da trilha Java para logo depois do M3 fica em aberto.
- Impacto no progresso: nenhum ainda; a matriz só muda com o resultado do teste.

## 2026-12-09 — M1 como introdução teórica
- Motivo: o estudante avaliou que estudar os fundamentos com perguntas e exercício, antes de ter prática, viraria vocabulário sem entendimento. Preferiu ouvir todo o conteúdo do M1 e ter um guia de consulta.
- Mudanças: o M1 foi dado em formato expositivo (aula por voz + documento de consulta), sem as 5 perguntas e sem laboratório. O formato teoria + laboratório começa no M2. O exercício do M1 (cenários + ADR) fica pendente (R07).
- Impacto no progresso: M1 fica "em estudo", sem demonstração; não conta como concluído pelo critério de saída do roadmap até o exercício ser feito.

## 2026-11-16 — Repositório como fonte de estado (método v3.0)
- Motivo: estudar em notebook e PC e em sessões na nuvem sem perder contexto. Antes, o estado vivia em arquivos soltos (`01_ROADMAP_E_PROMPTS.md`, `02_DIARIO_DE_ESTUDOS.md`, `README.md`, `principais_conceitos_arquitetura_software.md`, `prompt_diario.md`) anexados a cada chat.
- Mudanças: parte genérica em `metodo/`; estado pessoal em `progresso/`; sessões e artefatos por projeto em `projetos/<projeto>/`; prompts em arquivos individuais; diário único dividido em resumo, matriz, revisões, backlog e um arquivo por sessão.
- Impacto no progresso: nenhum. S000 migrada para `projetos/estudos-gerais/sessoes/2026-10-24-sondagem-inicial.md`; matriz e revisões preservadas. Os arquivos antigos foram substituídos pelos novos; a cópia da v2.0 continua na pasta local `_backup-2026-11-15`.

## 2026-11-15 — Plano v1.0 → v2.0
- Motivo: cobrir todos os conceitos da lista do estudante, com avaliação extremamente crítica e sincera.
- Diagnóstico da v1.0: arquitetura concentrada no último módulo; ausentes ou superficiais, entre outros, SOA, serverless, batch, CDC, webhooks, gRPC, vertical slice, CAP/PACELC, bulkhead, rate limiting, service discovery, lock distribuído, leader election, event sourcing, read/write-through, autoscaling, Amdahl, teoria de filas, CDN, service mesh, regiões/zonas, object storage, OAuth2/OIDC/JWT, RBAC/ABAC, OWASP, auditoria, zero trust, SLA, health/readiness/liveness, gestão de incidentes e chaos engineering.
- Mudanças: módulos M0–M14 na ordem da progressão do estudante; seção de postura crítica; método das 5 perguntas obrigatório; mapa de cobertura; estudos de caso; novos prompts; matriz ampliada.
- Impacto no progresso: nenhum, pois nenhum módulo havia sido iniciado.

## 2026-10-24 — v1.0
- Consolidação inicial após a sondagem S000; nenhuma etapa concluída.
