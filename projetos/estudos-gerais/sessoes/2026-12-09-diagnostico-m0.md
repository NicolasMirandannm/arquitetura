# Sessão 2026-12-09, diagnóstico M0 (primeira sessão)

- Status: concluída (M0 encerrado às 10h44 por decisão do estudante; encerramento formal e tempo estudado pendentes)
- Projeto: estudos-gerais
- Data e fuso: 2026-12-09, America/Cuiaba
- Versão do método: ver `metodo/CHANGELOG.md`
- Modalidade: voz. Ambiente: local (PC).
- Tempo estudado (perguntado no encerramento):
- Módulo e tópico: M0, diagnóstico
- Objetivo único: completar perfil e estimar o nível real por bloco para escolher o primeiro tópico.
- Ponto de partida: S000 (2026-10-24), sem prática.

## Perfil (respostas do estudante)
- Objetivo: evoluir o repertório para tomar melhores decisões como arquiteto; o Supplio será o lugar de aplicar as decisões.
- Experiência declarada: ~5 anos de desenvolvimento (desde o estágio); ~2 anos na empresa atual, onde passou a responder pelas decisões técnicas do microsserviço do time. Java 17, Kafka, Kubernetes, microsserviços com um esquema de banco por serviço.

## Caso discutido: fluxo mensal de pagamento em lote (relato do estudante, dados genéricos)
Relato: ~20 mil itens/mês; processamento sequencial item a item estourava 30 min e abortava. Reestruturou em etapas assíncronas com Kafka (definição → extração por conta → montagem do arquivo → disponibilização), 8 partições (alinhadas a 8 pods), chave = ID do requisitório, e ajustes de consultas guiados por observabilidade. Tempo relatado: 2–3 h nas primeiras versões, depois 5–20 min. **Relato, não evidência demonstrada.**

| Pergunta | Resposta do estudante (resumo) | Classificação |
| --- | --- | --- |
| Entrega pelo menos uma vez: como evitar conta duplicada no arquivo? | Unicidade dependia da consulta atômica da definição; duplicidade era pega por validação manual. Depois esclareceu que a extração era idempotente (verifica processamento anterior e sobrescreve com o mesmo resultado) e que o furo era a inserção dos itens na definição. | parcialmente correta (melhorou ao esclarecer) |
| Como saber que o lote terminou? | Consultas de estado na base. Se um item falhasse, o arquivo nunca concluía; análise manual de DLQ e base. | correta mas superficial; lacuna de operação |
| Por que Kafka? Alternativas? | Já estava na stack; itens independentes permitem paralelizar; facilita acompanhar. Não comparou alternativas (pool de threads, lote no banco). | parcialmente correta |
| Buscar dados em lote (N+1)? | Argumentou manutenção, reutilização, testabilidade e dono dos dados por microsserviço (legítimo). Erros: disse que o pool abre conexão por consulta e que o custo cresce de forma exponencial; disse que consulta em lote "move o gargalo para o banco". | parcialmente correta |
| Como validou a carga antes de produção? | Testes locais com 500–1000 itens, não representativos; validação real era o dia do pagamento. Reconheceu falta de conhecimento em teste de carga. | correta (honesta), lacuna confirmada |
| Por que 8 partições; 10 consumidores? | Igual ao número de pods, por recomendação da infra; acreditava que mais partições gerariam disputa. Não citou a regra de uma partição por consumidor no grupo. | parcialmente correta |
| Chave de particionamento? | ID do requisitório, para manter ordem entre contas do mesmo requisitório e paralelizar entre requisitórios. | correta e completa |
| Rebalanceamento no meio do processamento? | Não sabe; nunca passou por isso. | não respondeu |

## Conceitos apresentados pelo tutor (não é aprendizado demonstrado)
- Consumidor idempotente; restrição única (lote + conta) com inserção que ignora existentes.
- Atomicidade ≠ unicidade.
- Lote com estado explícito (esperados/concluídos/falhos) e prazo com alerta.
- Problema N+1; custo real é ida e volta de rede por consulta, crescimento linear; pool reutiliza conexões.
- Kafka: no grupo, cada partição tem no máximo um consumidor; trabalho de I/O permite concorrência por pod.
- Rebalanceamento: mensagens lidas e não confirmadas são reentregues; a chave não substitui idempotência.
- Pool de threads como alternativa ao broker para paralelizar.

## Demonstrado sem ajuda
- Escolha e justificativa da chave de particionamento por ordem/independência.
- Reconhecimento da independência entre itens como base para paralelizar.

## Lacunas observadas
- Teste de carga em ambiente representativo (mais séria no caso).
- Comparação explícita de alternativas antes de decidir.
- Garantias de entrega do Kafka, rebalanceamento, conclusão e falha de lote.
- Custo de N+1 e funcionamento do pool de conexões (imprecisões técnicas).

## Mudança pedida pelo estudante
Às 10h22 pediu para sair do formato de entrevista e estudar a partir dos tópicos/temas que quer aprender (vai anexar uma lista). Diagnóstico por bloco de `CONCEITOS.md` ainda não feito.

## Plano combinado (10h24)
O estudante declarou: aprendeu por prática e de forma empírica, nunca estudou os conceitos por trás; conhece parte dos conceitos sem conseguir explicar em detalhe; usa Kubernetes mas não sabe como funcionam pods/Kubernetes; Kafka aprendido só pelo uso. Prioridades declaradas: performance, observabilidade, teste de carga, validação, infraestrutura, e passar pela maioria dos blocos da lista.

Formato acordado:
1. Concluir o M0: conversa curta por bloco (2 a 3 perguntas sobre o que ele sabe do conceito, não sobre experiência), para marcar o ponto de partida de cada bloco na `MATRIZ.md`.
   - Blocos já sondados pelo caso de hoje: mensageria (M8), distribuídos (M9), performance (M10).
   - Infra/Kubernetes (M11): lacuna declarada, não precisa de sondagem.
   - Faltam: fundamentos (M1), design de código (M2), arquitetura de código (M3), DDD (M4), design de sistemas (M5), redes (M6), dados (M7), segurança (M12), observabilidade (M13).
2. Depois do M0, seguir a ordem do roadmap (M1 → M14), cada módulo preparando o seguinte. Prioridades dele ficam em M10 (performance, teste de carga), M11 (infra, Kubernetes) e M13 (observabilidade). Só pular um módulo se o diagnóstico mostrar domínio.
3. Cada sessão de estudo: verificação curta do que ele já sabe → explicação do tutor → 5 perguntas por conceito → exercício → registro.

## Diagnóstico por bloco

### Fundamentos (M1) — 10h35
| Pergunta | Resposta do estudante (resumo) | Classificação |
| --- | --- | --- |
| Requisito funcional × não funcional, com exemplo no fluxo de pagamento | Funcional = regra de negócio (requisitório em andamento, contas individualizadas, dados para o banco); não funcional = "independe do negócio" (tempo de resposta, segurança), sem números. | correta mas superficial |
| Tornar "geração do arquivo rápida" mensurável | "Deve levar no máximo X segundos." Sem volume, ambiente nem critério de sucesso. | parcialmente correta |
| O que é ADR e o que contém | Confundiu com instruções de contexto para agente de IA. | incorreta |
| Aumentar disponibilidade sacrifica o quê? | Custo (servidores redundantes). Não citou consistência nem complexidade operacional. | parcialmente correta |

Apresentado pelo tutor (não demonstrado): requisito não funcional nasce do negócio e precisa de medida; cenário de atributo de qualidade (fonte, estímulo, artefato, ambiente, resposta, medida); estrutura do ADR (contexto, decisão, alternativas, consequências, status; substituir, não reescrever); disponibilidade × consistência (CAP) e complexidade operacional.

Veredito: intuição prática presente, vocabulário e ferramentas formais ausentes. Não sabe escrever requisito mensurável nem ADR. **Ponto de partida: M1 completo, sem pular nada.**

### Design de código (M2) — 10h41
| Pergunta | Resposta do estudante (resumo) | Classificação |
| --- | --- | --- |
| Alta coesão e baixo acoplamento; exemplo Java de acoplamento alto | Ideia de separar responsabilidades por domínio; exemplo foi tabela/objeto gigante com pessoa, processo e requisitório (baixa coesão, nível de dados), não acoplamento em código. | parcialmente correta |
| O que é o D do SOLID e onde aparece no Spring | Descreveu injeção de dependência via `@Autowired` e beans; disse que o Spring monta na compilação. | parcialmente correta (confundiu DIP com DI; erro sobre compilação) |

Apresentado pelo tutor (não demonstrado): coesão (um motivo para mudar) × acoplamento (mudar A obriga mudar B); exemplo de serviço acoplado a cliente HTTP concreto; DIP × DI; abstração pertence ao alto nível; dá para usar DI e violar DIP; beans montados na inicialização.

Veredito: noção intuitiva de separar responsabilidades; conceitos de design confundidos entre si. **Ponto de partida: M2 completo.**

### Decisão do estudante (10h44)
Interromper o diagnóstico antecipado dos demais blocos (M3 em diante). Motivo declarado: prefere estudar tudo do zero, em ordem, e decidir na entrada de cada módulo, com contexto, se algo pode ser pulado. O diagnóstico passa a ser feito no início de cada módulo (já previsto na seção 2 do roadmap: "diagnóstico curto antes de cada módulo").

## Veredito honesto por bloco
- Fundamentos (M1): não demonstrado; intuição sem ferramentas formais (requisito mensurável, ADR, trade-off além de custo).
- Design de código (M2): não demonstrado; confunde coesão/acoplamento e DIP/DI.
- Mensageria (M8), distribuídos (M9), performance (M10): experiência prática relatada; base conceitual com lacunas (garantias de entrega, rebalanceamento, idempotência ponta a ponta, conclusão de lote, N+1, pool de conexões, teste de carga).
- Infra/Kubernetes (M11): lacuna declarada.
- M3–M7, M12, M13: não avaliados; diagnóstico na entrada de cada módulo.
- Não há base para atribuir nível profissional global.

## Revisão do roadmap (10h30)
A pedido do estudante, verificação termo a termo da lista de conceitos contra o roadmap: cobertura completa. Acrescentados tópicos fora da lista (roadmap v3.1, ver `metodo/CHANGELOG.md`).

## Encerramento
- Decisão: avançar para M1, do zero, em ordem.
- Próximo passo exato: iniciar M1 com o conceito "o que é arquitetura e requisitos funcionais × não funcionais / atributos de qualidade", pelo método das 5 perguntas.
- Exercício do M1 e evidência esperada: escrever 3 cenários de atributo de qualidade mensuráveis (performance, disponibilidade, confiabilidade) e um ADR com alternativas e consequências negativas para "pedido chama pagamento síncrono ou assíncrono?", em `projetos/laboratorio-pedidos/docs/adr/`.
- Revisão agendada: na próxima sessão, sem gabarito — "Qual a diferença entre injeção e inversão de dependência?"
- Alterações de método: roadmap v3.1 (ver `metodo/CHANGELOG.md`).
- Tempo estudado: não informado (perguntar no encerramento formal).
- Commit e push: a cargo do estudante (commits manuais); registro pendente até o push.
