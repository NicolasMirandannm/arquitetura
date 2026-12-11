# Resumo de retomada

Atualizado em: 2026-12-11 14h04, sessão `projetos/laboratorio-pedidos/sessoes/2026-12-09-m3-modularizacao.md`; antes, as sessões de 09/12 em `projetos/estudos-gerais/sessoes/`.

- Objetivo: tornar-se arquiteto de software com repertório de decisões, com foco em performance, escalabilidade e qualidade de implementação; aplicar no Supplio.
- Escopo: roadmap v3.2 (M0–M15, trilha Java transversal e trilha IA).
- Estado: **M0 concluído. M1 dado como introdução teórica** (todo o conteúdo explicado; nada demonstrado; exercício pendente). Fundamentos e design de código diagnosticados no M0 como não demonstrados; M8–M10 com prática relatada e lacunas conceituais; Kubernetes como lacuna declarada.
- Decisão do estudante: estudar tudo do zero, em ordem; o M1 foi só teórico; a partir do M2, teoria + laboratório.
- Material de consulta (artefatos no claude.ai): "M1 — Fundamentos de arquitetura" (https://claude.ai/artifact/LcPUsUYnFF42ZRGkinKcHd) e "Guia de arquitetura de software", glossário M1–M14 (https://claude.ai/artifact/NK18eVcCmLtjDarVfJy4Bt).
- Tópico ativo: **M3 encerrado em 11/12/2026 como "com apoio"** (sessão `projetos/laboratorio-pedidos/sessoes/2026-12-09-m3-modularizacao.md`); ADR do laboratório pendente (R13). Próximo: M4, DDD (ou trilha Java, a decidir). O M2 foi **pulado com evidência** (teste prático oral em 09/12/2026): o estudante identificou god method, acoplamento a infraestrutura (DIP), regra fora do domínio e setters quebrando invariantes. Lacunas que surgiram no teste e ficam para os módulos certos: mecanismo de esgotamento do pool e locks (M7/M10), condição de corrida no estoque (M7/M10), escrita dupla/outbox e idempotência (M9).
- Projeto ativo: `laboratorio-pedidos` para a prática a partir do M2; sessões teóricas em `estudos-gerais`.
- Laboratório: `projetos/laboratorio-pedidos/app/`, Java 21 puro (sem rede para Maven), monólito modular `lab.loja` com módulos catalogo, pagamentos e pedidos, eventos em memória (não duráveis), teste de arquitetura com jdeps. Rodar com `bash build.sh`. Lacunas deixadas para o M9: durabilidade dos eventos e devolução do estoque na recusa.
- Próximo passo exato: perguntar ao estudante se a trilha Java vem antes do M4; se não, abrir o M4 no laboratório (agregado Pedido e invariantes, contextos já existentes como módulos, ACL para o gateway). Sem revisão verbal de abertura. Exercício do M1 (R07) e R04/R05 só depois de concluir todos os módulos.
- Veredito do M3: acerta as escolhas de desenho, erra com frequência o porquê técnico; cobrar o mecanismo nas justificativas.
- Trilha Java: hoje distribuída do M7 ao M10; o estudante pode pedir para antecipá-la logo depois do M3 (a decidir com ele).
- Revisões pendentes: R01–R03, R06–R10 (ver `REVISOES.md`), ativadas no módulo de cada uma. R04 e R05 adiadas pelo estudante para depois de concluir todos os módulos: não abrir sessões com revisão verbal de conceitos básicos.
- Formato de aula pedido pelo estudante: **conteúdo primeiro**, explicação completa com exemplos, como palestra; nada de questionário durante a aula; perguntas só numa revisão curta no fim de cada tema. Gosta de material escrito para consulta e de exemplos visuais.
- Observações para o tutor: postura crítica e sincera; uma pergunta por mensagem; não transformar a sessão em entrevista sobre experiência profissional; sessões pelo chat, frequentemente por voz, em **modo local** (pasta `C:\estudo\arquitetura`; o chat grava os arquivos e não roda git; versionar fica com o estudante).
