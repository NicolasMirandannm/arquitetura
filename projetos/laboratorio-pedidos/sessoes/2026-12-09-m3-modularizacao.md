# Sessão 2026-12-09, M3 — modularização (camadas → hexagonal → módulos)

- Status: concluída (encerrada pelo estudante em 2026-12-11 14h04; ADR e revisão curta do M3 ficaram pendentes por decisão dele)
- Projeto: laboratorio-pedidos
- Data e fuso: 2026-12-09, America/Cuiaba (início 15h43)
- Versão do método: v3.1
- Modalidade: voz. Ambiente: local (PC), pasta `C:\estudo\arquitetura`; código compilado e executado no container do chat (JDK 21.0.13, sem Maven/rede).
- Tempo estudado: 2–3 h somando 09/12 e 11/12 (informado pelo estudante).
- Módulo e tópico: M3, Arquitetura de código e modularização
- Objetivo único: entender o que cada organização de código protege (camadas, hexagonal, por feature/módulo) e impor as regras por teste de arquitetura no laboratório.
- Ponto de partida: M2 pulado com evidência; laboratório sem código. Formato pedido: conteúdo primeiro, revisão curta só no fim do tema.

## Conceitos apresentados
(explicados pelo tutor, **não demonstrados**)
- Bloco 1: o que o M3 protege (direção das dependências e custo de mudança); Layered Architecture; camadas fechadas × abertas; antipadrão sinkhole; limite da arquitetura em camadas (o negócio depende da infraestrutura).
- Fitness function: regra de arquitetura verificada por teste automatizado.
- Bloco 4 (por voz, 11/12): ADR (contexto, opções, decisão, consequências, status; não se edita, se substitui; sem consequência negativa está incompleto); arquitetura evolutiva e fitness functions (atômica × holística, disparada × contínua, estática × dinâmica) e ferramentas Java (ArchUnit com freeze, Spring Modulith verify, module-info, jdeps, Maven Enforcer, OWASP Dependency-Check, SonarQube, PIT, JMH, Gatling/k6, SLO em produção).
- Bloco 3 (por voz, 11/12): Package by Layer × Package by Feature; Vertical Slice; monólito modular (API pública pequena, DTOs na fronteira, comunicação por API síncrona ou por evento, cada módulo dono dos dados, cópia de nome/preço no pedido, sem ciclos); registro de publicações do Spring Modulith (tabela event_publication, @ApplicationModuleListener, reenvio após reinício não ligado por padrão, limpeza) — detalhes de garantia de entrega ficam para M8/M9. Tese do estudante sobre JPA como domínio discutida (concessões do JPA ao modelo).
- Bloco 2 (por voz, retomado em 11/12): Hexagonal / Ports & Adapters (portas de entrada e saída, adaptadores, porta pertence ao domínio); custo (peças, mapeamentos, JPA no domínio × modelo separado, interface-cerimônia); quando é exagero (CRUD, protótipo, serviço descartável; aplicar só onde dói); Clean/Onion e a Dependency Rule.

## Decisões e respostas do estudante
| Ponto | Resposta (resumo) | Classificação |
| --- | --- | --- |
| Violação controller → DAO: fechar a camada ou abrir a leitura? (tutor deu só 2 opções) | Fechar no service: com o DAO, o controller também teria acesso a escrita, sem garantia contra acesso indevido. Depois, sem pista: interface só de leitura e uma fachada de consulta sem métodos de escrita, agrupando DAOs. | Correta (a pergunta limitava a 2 opções; classificação revista pelo tutor). Fachada de consulta = embrião de CQRS. |
| O que impede a fachada de consulta virar classe-deus? | "O contexto da classe": uma fachada por contexto. Não citou o que garante (teste de arquitetura). | Parcialmente correta |
| Porta de cobrança devolve o quê? | Enum (não booleano). | Correta |
| Revisão do código do tutor: porta `ConsultarPedido` com um só método + service que só repassa | Criticou sem pista: interface por método é cerimônia; prefere interface por recurso; interface separada só com mais de uma implementação real (ex.: fontes de consulta diferentes). | Correta |
| Interface por recurso expõe escrita a quem só lê? | Controller é de recurso (POST/GET/DELETE); expor operações de negócio que tratam o salvar não é problema; o que não pode vazar para outras camadas é o salvar cru do repositório. | Correta e completa (limite apontado pelo tutor: com dezenas de métodos e consumidores muito diferentes, separar leitura e escrita) |
| Tese: três modelos (DTO, domínio, entidade JPA) é improdutivo; usar a entidade JPA como domínio; evitar SQL | Escolha pragmática correta; argumentos errados: mapeamento custaria performance (custa µs contra ms do banco) e "evitar SQL" (ORM esconde N+1/lazy; update condicional do estoque é SQL/JPQL explícito). | Parcialmente correta |
| Que concessões o JPA impõe ao modelo de negócio? | Mapeamentos de-para, ID, campos não persistidos. Faltou: construtor vazio, campos/classe não final (proxies), equals/hashCode com ID gerado, coleções do Hibernate e grafos de relacionamento, dirty checking. | Correta mas superficial |
| Como você organiza um monólito modular? | Pacote por contexto, fachada como API pública com DTOs, internos escondidos; cada módulo com o próprio module-info (JPMS) exportando só a fachada; teste de arquitetura. Evento só para consistência eventual, e no entender dele exige broker. | Correta na organização (tutor retirou a crítica ao saber que há um module-info por módulo); parcialmente correta em eventos: evento interno não exige broker; broker se justifica quando o evento sai do processo. |
| Pedidos sabe da aprovação por chamada ou evento? | Evento, "porque na chamada direta a aplicação cai e o processamento se perde; no evento a mensagem fica salva". | Parcialmente correta: escolha certa, justificativa errada (chamada direta pode rodar na mesma transação; evento comum do Spring é que se perde). Motivos certos: evitar ciclo pedidos↔pagamentos; aprovação real chega por webhook, já é assíncrona. |
| Timeout: que valor representa "não sei se cobrou"? Onde fica o id da transação? | Um valor genérico "sem resposta"; propôs gerar um id e armazená-lo antes de disparar a cobrança. | Parcialmente correta: intuição certa (id gerado e gravado antes), mas o id do gateway só existe depois da resposta; o que se grava antes é a referência própria (chave de idempotência), usada para consultar/conciliar. |

## Exercício
- Passo 1 (feito pelo tutor, decisão do estudante pendente): laboratório criado em camadas, package by layer (`app/`), Java 21 puro. `ArquiteturaCamadasTest` (jdeps) com 3 regras: modelo sem dependências, nada depende de camada de cima, camadas fechadas.

- Passo 2 (11/12, feito pelo tutor a partir das decisões do estudante): refatoração para hexagonal. `dominio` (Pedido com `referenciaPagamento` gerada antes da cobrança e `registrarCobranca`; `StatusCobranca` APROVADA/RECUSADA/INDETERMINADA; status `PAGAMENTO_EM_VERIFICACAO`), `aplicacao` (portas de entrada `CriarPedido`/`ConsultarPedido`; portas de saída `GatewayPagamento`, `PedidoRepositorio extends PedidoLeitura`, `ProdutoRepositorio`; casos de uso), `adaptadores` (controller, repositórios em memória, `MercadoPagoAdapter` traduzindo approved/rejected/timeout). `App` como composition root. Pedido gravado antes de cobrar. Conciliação do INDETERMINADO fica para o M9.
- Passo 3 (11/12, decisão do estudante): uma porta de entrada por recurso, `PedidoUseCase` (criar, consultar), implementada por `PedidoService`; removidas `CriarPedido`, `ConsultarPedido`, os dois services e `PedidoLeitura` (movidos para `_to_delete/app-hexagonal-portas-por-metodo/`). Regra do estudante virou teste: adaptador de entrada não usa porta de saída.
- Passo 4 (11/12, decisões do estudante; implementação do tutor): monólito modular em `lab.loja` com módulos `catalogo`, `pagamentos`, `pedidos` (cada um com `api`, `dominio`, `aplicacao`, `adaptadores`) e `compartilhado.eventos` (barramento em memória, síncrono, **não durável**: limitação registrada). Pedidos chama `CatalogoApi.reservar` (síncrono; item guarda nome e preço da hora da compra) e `PagamentosApi.solicitarCobranca`; pagamentos publica `PagamentoAprovado/Recusado/Indeterminado`, e `ReacoesAPagamento` (pedidos) reage. Pedido com transições idempotentes. Lacuna consciente: estoque não é devolvido na recusa (compensação/saga, M9). Versão hexagonal guardada em `_to_delete/app-hexagonal/` (a pasta anterior já tinha sido apagada pelo estudante).
- A versão em camadas não estava commitada; foi movida para `projetos/laboratorio-pedidos/_to_delete/app-camadas/` (o tutor não pode apagar arquivos na pasta).

## Erros e correções
- Achou que se poderia gravar antes o id do gateway (o que se grava antes é a referência própria).
- Mapeamento entre modelos "comprometeria a performance" (custa microssegundos contra milissegundos do banco).
- "Evitar SQL" como regra: o ORM esconde N+1/lazy; o update condicional do estoque exige SQL/JPQL explícito.
- Evento como garantia contra queda: chamada direta na mesma transação faz rollback; evento comum do Spring é que se perde.
- Evento interno "exige broker": broker só quando o evento sai do processo.

## Estado
- Arquitetura de código (M3): Não avaliado → Com apoio. Decisões de desenho corretas e crítica de código sem pista; implementação feita pelo tutor; justificativas técnicas com erros; sem ADR e sem revisão posterior.
- Limitações da avaliação: sessão por voz; nenhum código escrito pelo estudante; build não executado na máquina dele.

## Veredito honesto
- Demonstrou de fato: bom julgamento pragmático de desenho (interface por recurso, fronteira do salvar cru, fachada por contexto, módulos com module-info) e olho crítico ao revisar código.
- Lacuna mais séria: acerta a escolha e erra o porquê. Em cinco momentos a justificativa técnica estava errada (performance de mapeamento, SQL, evento contra queda, broker, id do gateway). Em banca ou entrevista, a justificativa é o que é avaliado.
- Para fechá-la: escrever sozinho o ADR do laboratório com alternativas e consequências negativas, e em cada decisão dizer o mecanismo (o que acontece no banco, na transação, na rede), não só a preferência.

## Encerramento
- Decisão: avançar para o M4 (DDD); M3 fica "com apoio", com ADR pendente.
- Próximo passo exato: decidir com o estudante se a trilha Java vem antes do M4; se não, abrir o M4 no laboratório (agregado Pedido, contextos Pedidos/Catálogo/Pagamentos já existentes como módulos, ACL para o gateway).
- Revisões agendadas: R11–R14 em `progresso/REVISOES.md`.
- Commit e push: modo local, a cargo do estudante.

## Alterações de plano nesta sessão
- 11/12: novo M15 "Fitness functions e arquitetura evolutiva", no fim do plano (método v3.2), a pedido do estudante.
- 11/12: exercício do M1 (R07) adiado pelo estudante para depois de concluir todos os módulos.

- Ajuda utilizada: o tutor implementou todo o código; o estudante decidiu o desenho e revisou (decisão dele, por já ter escrito código assim). Pista do tutor nas perguntas sobre id de cobrança e concessões do JPA.
- Alternativas e trade-offs **ignorados** pelo estudante: custo do sinkhole ao fechar a camada; o que garante a fachada por contexto (teste); custo do JPMS com Spring/Hibernate; durabilidade de evento interno; devolução do estoque na recusa (compensação).
- Não feito: ADR "organização do laboratório" (pendente, R13); revisão curta de fim de tema; as 5 perguntas por conceito no formato do método (substituídas por decisões de modelagem e revisão de código, conforme o formato pedido pelo estudante).

## Demonstrado sem ajuda
- Criticou, revisando o código do tutor, a porta de entrada com um único método e o service que só repassa (cerimônia); propôs interface por recurso e o critério certo para interface separada (mais de uma implementação real).
- Regra de fronteira: operações de negócio podem ser expostas; o salvar cru do repositório não pode vazar para fora da camada de aplicação.
- Fachada de consulta sem escrita como alternativa ao service vazio (embrião de CQRS).
- Monólito modular com um module-info por módulo, exportando só a fachada (relato da prática dele).
- Escolhas corretas de modelagem: enum de cobrança com estado de "sem resposta"; evento para a aprovação do pagamento.

## Evidências e verificações
- `bash build.sh` no container: App rodou; `PedidoServiceTest` 3/3 OK; `ArquiteturaCamadasTest` FALHOU de propósito: `PedidoController -> PedidoDao` (apresentação pulou a camada de negócio).
- Sem rede: Spring, JUnit e ArchUnit não foram usados; o teste de arquitetura usa `jdeps` do JDK.
- 11/12, `bash build.sh` (hexagonal) no container: App rodou (aprovado → PAGO; valor 19,99 → timeout simulado → PAGAMENTO_EM_VERIFICACAO); `CriarPedidoServiceTest` 4/4 OK com gateway falso por lambda (sem o truque do valor); `MercadoPagoAdapterTest` 3/3 OK; `ArquiteturaHexagonalTest` (jdeps, Dependency Rule) OK, 261 dependências.
- Prova de que o teste pega violação: numa cópia descartável, `Pedido` importando `MercadoPagoClient` → FALHA "domínio não depende de nada de fora dele".
- 11/12, após o passo 3: build OK; `PedidoServiceTest` 4/4, `MercadoPagoAdapterTest` 3/3, `ArquiteturaHexagonalTest` OK (246 dependências). Prova da nova regra: numa cópia, `PedidoController` com campo `PedidoRepositorio` → FALHA "adaptador de entrada não usa porta de saída".
- Autoria: desenho e decisões (enum de cobrança, referência própria, porta por recurso, salvar cru não vaza) do estudante; implementação do tutor, revisada pelo estudante por decisão dele (11/12: "já escrevi código assim"). Não conta como implementação demonstrada.
- 11/12, passo 4: build OK; App (aprovado → PAGO, R$ 20.000 → RECUSADO, 19,99 → EM_VERIFICACAO); `PedidoServiceTest` 5/5 (inclui reentrega do evento, idempotente); `PagamentoServiceTest` 5/5; `ArquiteturaModulosTest` OK, grafo `{pedidos=[catalogo, pagamentos]}`. Prova: numa cópia, pedidos usando `catalogo.dominio.Produto` → FALHA "usa interno de catalogo"; pagamentos referenciando `pedidos.api.PedidoUseCase` → FALHA "ciclo entre módulos: pagamentos <-> pedidos" (mesmo usando só a API).
- Não executado: build na máquina Windows do estudante.
