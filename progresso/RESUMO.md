# Resumo de retomada

Atualizado em: 2026-12-09 15h33, sessão `2026-12-09-m2-teste-pratico.md`; antes, sessões `2026-12-09-diagnostico-m0.md`, `2026-12-09-m1-o-que-e-arquitetura.md` e `2026-12-09-m1-atributos-de-qualidade.md` (em `projetos/estudos-gerais/sessoes/`).

- Objetivo: tornar-se arquiteto de software com repertório de decisões, com foco em performance, escalabilidade e qualidade de implementação; aplicar no Supplio.
- Escopo: roadmap v3.1 (M0–M14, trilha Java transversal e trilha IA).
- Estado: **M0 concluído. M1 dado como introdução teórica** (todo o conteúdo explicado; nada demonstrado; exercício pendente). Fundamentos e design de código diagnosticados no M0 como não demonstrados; M8–M10 com prática relatada e lacunas conceituais; Kubernetes como lacuna declarada.
- Decisão do estudante: estudar tudo do zero, em ordem; o M1 foi só teórico; a partir do M2, teoria + laboratório.
- Material de consulta (artefatos no claude.ai): "M1 — Fundamentos de arquitetura" (https://claude.ai/artifact/LcPUsUYnFF42ZRGkinKcHd) e "Guia de arquitetura de software", glossário M1–M14 (https://claude.ai/artifact/NK18eVcCmLtjDarVfJy4Bt).
- Tópico ativo: **M3, Arquitetura de código e modularização**. O M2 foi **pulado com evidência** (teste prático oral em 09/12/2026): o estudante identificou god method, acoplamento a infraestrutura (DIP), regra fora do domínio e setters quebrando invariantes. Lacunas que surgiram no teste e ficam para os módulos certos: mecanismo de esgotamento do pool e locks (M7/M10), condição de corrida no estoque (M7/M10), escrita dupla/outbox e idempotência (M9).
- Projeto ativo: `laboratorio-pedidos` para a prática a partir do M2; sessões teóricas em `estudos-gerais`.
- Próximo passo exato: nova sessão no M3 (modularização e organização do projeto), em formato teoria + laboratório, sem revisão verbal de abertura. Decidir com o estudante se a trilha Java vem logo depois do M3. Pendência: exercício do M1 (R07) na primeira sessão com laboratório.
- Trilha Java: hoje distribuída do M7 ao M10; o estudante pode pedir para antecipá-la logo depois do M3 (a decidir com ele).
- Revisões pendentes: R01–R03, R06–R10 (ver `REVISOES.md`), ativadas no módulo de cada uma. R04 e R05 adiadas pelo estudante para depois de concluir todos os módulos: não abrir sessões com revisão verbal de conceitos básicos.
- Formato de aula pedido pelo estudante: **conteúdo primeiro**, explicação completa com exemplos, como palestra; nada de questionário durante a aula; perguntas só numa revisão curta no fim de cada tema. Gosta de material escrito para consulta e de exemplos visuais.
- Observações para o tutor: postura crítica e sincera; uma pergunta por mensagem; não transformar a sessão em entrevista sobre experiência profissional; sessões frequentemente por voz; commits e pushes feitos pelo próprio estudante.
