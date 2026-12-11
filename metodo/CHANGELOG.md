# Changelog do método

## v3.2 — 2026-12-11
- Novo módulo M15, "Fitness functions e arquitetura evolutiva", no fim da sequência (depois do M14), com pré-requisitos M3, M10 e M13: tipos de fitness function, implementação manual, ferramentas (ArchUnit, Spring Modulith, JPMS, Maven Enforcer, OWASP Dependency-Check, SonarQube, PIT, testes de contrato, JMH, Gatling/k6, SLO) e governança. Numeração dos módulos anteriores inalterada.

## v3.1 — 2026-12-09
- Revisão de cobertura: todos os conceitos da lista já constavam nos módulos (verificação termo a termo).
- Acréscimos fora da lista, por relevância para arquitetos: padrões de projeto, Testcontainers e dívida técnica (M2); API Gateway e BFF (M5); hashing consistente (M7); processamento de streams (M8); programação reativa × virtual threads, ferramentas e ambiente de teste de carga (M10); estratégias de deploy e feature flags (M11); papel do arquiteto: design doc/RFC, comunicação de trade-offs e governança (M14); arquitetura de sistemas com LLMs (trilha IA).
- Nova trilha transversal "Java": recursos da plataforma para concorrência, JVM, medição, dados, resiliência, segurança e footprint, distribuídos nos módulos M2, M7–M12.

## v3.0 — 2026-11-16
- O repositório passa a ser a fonte única de estado. Separação em `metodo/` (genérico), `progresso/` (pessoal) e `projetos/<projeto>/` (sessões e artefatos).
- Prompts movidos para `metodo/prompts/`, um arquivo por situação; a seção 9 do roadmap virou índice. Novos: `00-protocolo-git.md` (sincronização, checkpoints, push confirmado) e `99-encerrar-sessao.md`.
- `02-sessao-diaria.md` incorpora o antigo `prompt_diario.md`: não fixar nem perguntar duração; tempo perguntado no encerramento.
- Diário único substituído por resumo, matriz, revisões, backlog e um arquivo por sessão; modelos em `metodo/modelos/`. A regra "entregar sempre o arquivo completo" passa a valer só quando não há acesso ao repositório.
- Dados pessoais retirados do roadmap e levados para `progresso/PERFIL.md`.
- Conteúdo curricular (módulos M0–M14, 5 perguntas, postura crítica) inalterado em relação à v2.0.

## v2.0 — 2026-11-15
- Módulos M0–M14 cobrindo toda a lista de conceitos; seção de postura crítica e sincera; método das 5 perguntas; mapa de cobertura; estudos de caso; novos prompts.

## v1.0 — 2026-10-24
- Consolidação inicial.
