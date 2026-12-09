# Sessão 2026-12-09, M1 — atributos de qualidade e fechamento teórico do M1

- Status: concluída (M1 encerrado como introdução teórica, por decisão do estudante; exercício do M1 pendente)
- Projeto: estudos-gerais
- Data e fuso: 2026-12-09, America/Cuiaba (~11h45–14h05)
- Versão do método: v3.1
- Modalidade: voz, com material escrito no chat. Ambiente: local (PC).
- Tempo estudado: ~2h (declarado pelo estudante)
- Módulo e tópico: M1, Fundamentos de arquitetura — temas 2 a 8 (atributos de qualidade, cenários, restrições, trade-offs, ADR, C4, evolução)
- Objetivo único: ter a visão completa dos fundamentos do M1 e um material de consulta.
- Ponto de partida: sessão `2026-12-09-m1-o-que-e-arquitetura.md` (tema 1 em aula, revisão curta pendente).

## Revisão feita e respostas
Nenhuma. A revisão curta do tema 1 foi adiada a pedido do estudante, e a revisão do M1 inteiro foi oferecida no fim e recusada ("por enquanto está bom").

## Conceitos apresentados
Aula expositiva por voz (não é aprendizado demonstrado):
- requisitos funcionais × não funcionais; por que os não funcionais decidem a arquitetura;
- atributos de qualidade, um por um (performance, escalabilidade, disponibilidade, confiabilidade, segurança, manutenibilidade, observabilidade, testabilidade, portabilidade, custo) e os conflitos entre eles;
- cenários mensuráveis (fonte, estímulo, artefato, ambiente, resposta, medida), percentis × média, noves de disponibilidade, utility tree;
- restrições × preferências × premissas; falsa restrição;
- trade-offs, análise com critérios ponderados, ponto de sensibilidade e ponto de trade-off, reversibilidade (portas de mão única e de mão dupla);
- ADR: estrutura, exemplo (pagamento assíncrono), quando escrever;
- C4: níveis 1 a 4, com exemplo visual do sistema de pedidos (contexto, contêineres, componentes);
- evolução: último momento responsável, evitar projetar demais, fitness functions.

Mudança de formato pedida pelo estudante (13h34): o M1 fica como introdução teórica, sem laboratório, com um guia de consulta. A prática (teoria + laboratório) começa no M2.

Materiais produzidos (artefatos no claude.ai, fora do repositório):
- "M1 — Fundamentos de arquitetura": introdução e resumo do M1, conceito por conceito, com diagramas C4 (https://claude.ai/artifact/LcPUsUYnFF42ZRGkinKcHd).
- "Guia de arquitetura de software": glossário de consulta de M1 a M14, Java e IA (https://claude.ai/artifact/NK18eVcCmLtjDarVfJy4Bt).

## 5 perguntas por conceito
Não feitas nesta sessão (formato expositivo pedido pelo estudante).

## Demonstrado sem ajuda
Nada. O estudante ouviu e acompanhou; não houve resposta, exercício nem decisão própria para avaliar.

## Exercício
- Proposto: 3 cenários de atributo de qualidade para o laboratório de pedidos e um ADR "pedido chama pagamento síncrono ou assíncrono?".
- Tentativa do estudante: não houve. **Pendente.**
- Ajuda utilizada: o material traz um ADR de exemplo sobre esse mesmo tema; quando o exercício for feito, o estudante deve escrever com as próprias palavras e defender uma alternativa diferente ou um contexto diferente.

## Evidências e verificações
- Evidências: material escrito (artefatos acima); nenhuma resposta do estudante registrada.
- Verificações não executadas: as 5 perguntas, a revisão curta e o exercício.

## Erros e correções
Nenhum registrado (não houve respostas).

## Dúvidas em aberto
Nenhuma levantada pelo estudante.

## Estado
- Fundamentos de arquitetura (M1): Não demonstrado → **Em estudo (explicado; nada demonstrado)**. Justificativa: conteúdo completo apresentado, sem avaliação.
- Limitações da avaliação: sessão inteiramente expositiva; o estado não pode avançar sem resposta própria do estudante.

## Veredito honesto
- Demonstrou de fato: nada novo. Acompanhou a explicação completa do M1 e pediu o material certo (um guia de consulta e um exemplo visual do C4).
- Lacuna mais séria: o diagnóstico do M0 mostrou que ele não sabia escrever um requisito mensurável nem o que é um ADR, e isso continua sem verificação. Ouvir a explicação não é o mesmo que conseguir fazer.
- Para fechá-la: escrever, sem consultar o material, um cenário mensurável completo e um ADR curto com alternativa rejeitada e consequência negativa, de preferência no início do M2 ou como primeiro exercício do laboratório.

## Encerramento
- Decisão: avançar para o M2 em uma nova sessão, com o exercício do M1 pendente.
- Próximo passo exato: nova sessão, M2 (Princípios e design de código), no formato teoria + laboratório. Abrir com 2 perguntas de revisão do M1 (R04, R05) e o diagnóstico curto do M2.
- Revisões agendadas: R04, R05 e R06 em `REVISOES.md`.
- Alterações de plano: M1 conduzido como introdução teórica, sem laboratório (registrado em `HISTORICO_DO_PLANO.md`).
- Commit e push: a cargo do estudante (o tutor não tem acesso ao git nesta sessão). Registro pendente até o push.
