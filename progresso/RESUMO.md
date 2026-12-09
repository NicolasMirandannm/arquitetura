# Resumo de retomada

Atualizado em: 2026-12-09, sessões `2026-12-09-diagnostico-m0.md`, `2026-12-09-m1-o-que-e-arquitetura.md` e `2026-12-09-m1-atributos-de-qualidade.md` (em `projetos/estudos-gerais/sessoes/`).

- Objetivo: tornar-se arquiteto de software com repertório de decisões, com foco em performance, escalabilidade e qualidade de implementação; aplicar no Supplio.
- Escopo: roadmap v3.1 (M0–M14, trilha Java transversal e trilha IA).
- Estado: **M0 concluído. M1 dado como introdução teórica** (todo o conteúdo explicado; nada demonstrado; exercício pendente). Fundamentos e design de código diagnosticados no M0 como não demonstrados; M8–M10 com prática relatada e lacunas conceituais; Kubernetes como lacuna declarada.
- Decisão do estudante: estudar tudo do zero, em ordem; o M1 foi só teórico; a partir do M2, teoria + laboratório.
- Material de consulta (artefatos no claude.ai): "M1 — Fundamentos de arquitetura" (https://claude.ai/artifact/LcPUsUYnFF42ZRGkinKcHd) e "Guia de arquitetura de software", glossário M1–M14 (https://claude.ai/artifact/NK18eVcCmLtjDarVfJy4Bt).
- Tópico ativo: **M2, Princípios e design de código, substituído por um teste prático de entrada** (decisão do estudante, 09/12/2026 14h12). O estudante considera design de código (SOLID etc.) de pouco valor para o objetivo dele, porque a IA o aplica bem; diz que reconhece acoplamento e mistura de conceitos na prática, mas não na teoria abstrata. Prioridades declaradas: modularização e organização do projeto (M3) e ferramentas da linguagem Java para performance (trilha Java).
- Projeto ativo: `laboratorio-pedidos` para a prática a partir do M2; sessões teóricas em `estudos-gerais`.
- Próximo passo exato: nova sessão. Abrir com R04 e R05 (uma pergunta por vez). Depois, **teste prático do M2**: entregar um trecho de código Java/Spring com problemas de design (acoplamento, baixa coesão, responsabilidades misturadas, dependência na direção errada) e pedir que o estudante aponte o que está errado, como corrigiria e qual o trade-off. Se ele identificar e justificar sem ajuda, o M2 fica **pulado com evidência** e segue-se para o M3 (modularização); se não, trabalhar só as lacunas encontradas, sempre a partir de código. A diferença entre DI e DIP entra no teste. Pendência: exercício do M1 (R07) na primeira sessão com laboratório.
- Trilha Java: hoje distribuída do M7 ao M10; o estudante pode pedir para antecipá-la logo depois do M3 (a decidir com ele).
- Revisões pendentes: R01–R07 (ver `REVISOES.md`) e "injeção × inversão de dependência" (ligada ao M2).
- Formato de aula pedido pelo estudante: **conteúdo primeiro**, explicação completa com exemplos, como palestra; nada de questionário durante a aula; perguntas só numa revisão curta no fim de cada tema. Gosta de material escrito para consulta e de exemplos visuais.
- Observações para o tutor: postura crítica e sincera; uma pergunta por mensagem; não transformar a sessão em entrevista sobre experiência profissional; sessões frequentemente por voz; commits e pushes feitos pelo próprio estudante.
