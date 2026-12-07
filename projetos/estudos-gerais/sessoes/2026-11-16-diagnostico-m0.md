# Sessão 2026-11-16, diagnóstico M0 (primeira sessão)

- Status: em andamento
- Projeto: estudos-gerais
- Data e fuso: 2026-11-16
- Versão do método (`metodo/CHANGELOG.md`): v3.0
- Modalidade: computador (notebook Windows, declarado). Ambiente: nuvem (Claude Code na web)
- Tempo estudado (perguntado no encerramento):
- Módulo e tópico: M0, diagnóstico por bloco
- Objetivo único: estimar o nível real por bloco de `metodo/CONCEITOS.md` e escolher o primeiro tópico.
- Ponto de partida: perfil já preenchido; nenhuma evidência prática; S000 apenas oral.

## Revisão feita e respostas
(nenhuma; revisões R01–R03 não são pré-requisito)

## Perguntas do diagnóstico
| Bloco | Pergunta | Resposta do estudante (resumo) | Classificação |
| --- | --- | --- | --- |
| Ambiente | Onde está e o que tem? | Notebook Windows, 16 GB RAM, JDK 21 (incerto), Docker rodando. Declarado, não verificado. | n/a (levantamento) |
| Fundamentos (M1) | O time pede "rápido e escalável" no sistema de pedidos. Como transformar isso em requisitos testáveis? | "Não sei". | não respondeu |
| Fundamentos (M1) | Para dizer que `POST /pedidos` está rápido, qual medida e qual valor? | Tempo de resposta, menos de 200 ms. Sem estatística (média/percentil), sem carga, sem ponto de medição, sem origem do número. | correta mas superficial |
| Fundamentos (M1) | 990 req a 50 ms e 10 a 5 s (média ~100 ms): "menos de 200 ms" foi cumprido? O que mudaria na medição? | "Não", sem justificar e sem dizer o que mudaria (percentil, carga). Concluiu por conta própria que precisa recomeçar do básico. | parcialmente correta |

## Decisão do estudante (2026-12-07)
Pausar o diagnóstico para estudar material gratuito sobre medição de latência e cenários de qualidade; refazer uma segunda rodada depois. Lista em `projetos/estudos-gerais/docs/material-m1-medir-desempenho.md`. Observação do tutor: a evidência é de 2 respostas em 1 bloco; sustenta lacuna em requisitos de qualidade mensuráveis, não "começar tudo do zero". Demais blocos seguem não avaliados.
