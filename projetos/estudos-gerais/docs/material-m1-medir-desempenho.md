# Material: transformar "rápido e escalável" em requisito testável

Origem: diagnóstico M0 de 2026-11-16 (ver sessão `2026-11-16-diagnostico-m0.md`). Lacuna observada: perguntas 2 e 4.

**Status das fontes:** achadas por busca em 2026-12-07; só vi títulos e resumos, não abri as páginas. Antes de assistir, confira se o link abre, o idioma e se é gratuito. Nenhuma foi avaliada em qualidade por mim.

## Ordem sugerida (do mais curto ao mais longo)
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
