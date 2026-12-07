# Material: transformar "rápido e escalável" em requisito testável

Origem: diagnóstico M0 de 2026-11-16 (ver sessão `2026-11-16-diagnostico-m0.md`). Lacuna observada: perguntas 2 e 4.

**Status das fontes:** achadas por busca em 2026-12-07; só vi títulos e resumos, não abri as páginas. Antes de assistir, confira se o link abre, o idioma e se é gratuito. Nenhuma foi avaliada em qualidade por mim.

## ESSENCIAL (versão curta, pedida pelo estudante em 2026-12-07)
Só 2 vídeos, depois prática. Não assisti; conferir os primeiros minutos.
1. https://www.youtube.com/watch?v=yOV_xAmcs4I (percentis x média, português)
2. https://www.youtube.com/watch?v=3ueRon96070 (SLI, SLO, SLA, português)
Prática: ver "Exercício 1" abaixo. Todo o resto da página é opcional.

## Exercício 1 (evidência esperada: código no notebook + texto)
a) Em Java 21, simule 1000 latências: 990 de 50 ms e 10 de 5000 ms. Calcule média, p95, p99 e máximo e diga qual delas aprova "menos de 200 ms".
b) Escreva um cenário para `POST /pedidos` com as 5 partes: fonte, estímulo, ambiente, resposta, medida (ex.: percentil + valor + carga + período).
c) Diga de onde vem o seu número (negócio, palpite, comparação) e como você mediria de verdade.
Entregar: o código (ou colar), os números obtidos e o cenário.

## Ordem sugerida (opcional, material completo) (do mais curto ao mais longo)
1. Texto: Google SRE Book, cap. 4 "Service Level Objectives" (gratuito, inglês): https://sre.google/sre-book/service-level-objectives
   - Foco: o que é SLI, SLO, SLA; por que percentil e não média; por que escolher poucos indicadores.
2. Texto: artigo da OneUptime "P50 vs P95 vs P99 Latency Explained": https://oneuptime.com/blog/post/2025-09-15-p50-vs-p95-vs-p99-latency-percentiles/markdown
3. Vídeo (inglês, ~55 min): Gil Tene, "How NOT to Measure Latency". Página do InfoQ: https://www.infoq.com/presentations/latency-pitfalls/ . Há também uma versão da SpringOne 2013 comentada em https://spring.io/blog/2014/06/03/springone2gx-2013-replay-how-not-to-measure-latency (vídeo do YouTube embutido lá). Mais denso; vale como segunda passada.
4. Texto: SEI/CMU, "Reasoning About Software Quality Attributes" (gratuito, inglês): https://insights.sei.cmu.edu/library/reasoning-about-software-quality-attributes
   - Foco: cenário de atributo de qualidade (fonte, estímulo, ambiente, resposta, medida).
5. Vídeo (inglês): Devoxx, "The Art to Define and Test System Quality Attributes", listado em https://classcentral.com/course/youtube-vdcluj22-volodymir-fedak-the-art-to-define-and-test-system-quality-attributes-195263

## Em português
- Alura, "Observabilidade: confiabilidade e SLOs": https://www.alura.com.br/conteudo/observabilidade-confiabilidade-slos . Não verifiquei se é gratuito.
- Cursa, "SLOs e métricas de confiabilidade percebida pelo usuário" (texto): https://cursa.app/pt/pagina/slos-e-metricas-de-confiabilidade-percebida-pelo-usuario

## Não encontrei
Uma playlist gratuita em português dedicada a cenários de atributos de qualidade. Se você achar uma, me passe o link e eu comento o que ela cobre.

## Como estudar (para a segunda rodada valer)
- Anote, com suas palavras, sem copiar: (a) por que média engana; (b) o que é p95/p99; (c) o que é SLI e SLO; (d) as 5 partes de um cenário de qualidade.
- Escreva 1 cenário seu para `POST /pedidos` (pode estar errado; é para eu corrigir).
- Não precisa decorar nada: a segunda rodada usará um cenário novo, com perguntas curtas.

## Vídeos no YouTube (acrescentado em 2026-12-07, a pedido do estudante: aprende melhor com áudio e vídeo)
Achados por busca; só vi título e descrição, não assisti. Qualidade e profundidade não verificadas. Ordem sugerida:

1. Percentis e média (português): https://www.youtube.com/watch?v=yOV_xAmcs4I ("Percentis explicados: por que P95 e P99 importam mais que a média") e https://www.youtube.com/watch?v=pC6L2hIklDM ("P99, P90 e Métricas de Latência Explicadas").
2. Percentis (inglês, mais aprofundados): https://www.youtube.com/watch?v=co2LZv0n4U4 ("Latency is a distribution, not a number") e https://www.youtube.com/watch?v=0Ygu9UD0jqs ("Why Averages Lie").
3. SLI, SLO, SLA (português): https://www.youtube.com/watch?v=3ueRon96070 ("O que é SLI, SLO, e SLA"). Em inglês: https://www.youtube.com/watch?v=Th7mNJgYA6g ("SLO, SLA, SLI Clearly Explained").
4. Requisitos não funcionais e atributos de qualidade (português): https://www.youtube.com/watch?v=IL3pwOEantI ([APS03]) e https://www.youtube.com/watch?v=QYWRg3JhDeg (desempenho, segurança, usabilidade). Em inglês: https://www.youtube.com/watch?v=V1kuJIgkNms ("Quality Attribute Workshop") e https://www.youtube.com/watch?v=p9Mj0MQqPAM.
5. Medição correta de latência (inglês, avançado, para depois): https://m.youtube.com/watch?v=m8nq3cbMgY4 (P99 CONF, "How to Measure Latency").

Lacuna da busca: não achei vídeo que una requisito de qualidade com SLO e cenário mensurável. Os vídeos de RNF tendem a ser genéricos (graduação); o de "Quality Attribute Workshop" é o mais próximo de cenário.
