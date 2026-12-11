# Sessão 2026-12-09, M2 — teste prático de design de código

- Status: concluída (encerrada pelo estudante às 15h40; tempo estudado não informado, ~1h13 pelo horário, 14h27–15h40)
- Projeto: estudos-gerais
- Data e fuso: 2026-12-09, America/Cuiaba (início 14h27)
- Versão do método: v3.1
- Modalidade: voz. Ambiente: local (PC).
- Tempo estudado: ~1h13 estimado pelo horário (14h27–15h40); o estudante pode corrigir.
- Módulo e tópico: M2, Princípios e design de código, substituído por teste prático de entrada
- Objetivo único: verificar com código se o estudante identifica e corrige problemas de design (acoplamento, coesão, responsabilidades, direção de dependência, DI × DIP); se sim, M2 pulado com evidência e segue para o M3.
- Ponto de partida: M1 explicado, nada demonstrado. Revisões R04 e R05 abrem a sessão.

## Revisão feita e respostas
Não feita. R04 e R05 adiadas pelo estudante (14h37): revisa conceitos básicos só depois de concluir todos os módulos; prefere modelagem, implementação, implantação e testes a revisão verbal.

## Conceitos apresentados
(explicados pelo tutor, **não demonstrados**)
- Esgotamento do pool de conexões (Hikari padrão 10) e das threads do Tomcat quando a transação fica aberta durante HTTP lento; locks de linha do estoque retidos durante a espera; timeout padrão de clientes HTTP pode ser infinito.
- Escrita dupla e transactional outbox; idempotência do consumidor e chave de idempotência no gateway. (Fora do escopo do M2: pertence a M5/M9.)
- DIP: a abstração pertence ao domínio, com nome e tipos do domínio (`GatewayPagamento`, `ResultadoCobranca`); interface vale em fronteiras externas também pela testabilidade.
- Regra no enum `TipoCliente`; política de desconto separada quando a regra crescer.
- Métodos de intenção (`confirmarPagamento()`, `recusar()`) no lugar de setters; JPA com campos privados e construtor protegido.
- `new` dentro do método como dependência escondida; `EstoqueInsuficienteException` com `@ControllerAdvice`; `findById().get()` lança `NoSuchElementException`.
- "Tudo ou nada" no pedido é decisão de negócio, não defeito.
- Condição de corrida no estoque: lock pessimista (`SELECT FOR UPDATE`), otimista (`@Version`) ou update atômico condicional (`... WHERE estoque >= ?` conferindo linhas afetadas).

## Respostas do teste (oral, por voz)
Formato: teste prático de revisão de código, não as 5 perguntas por conceito.

| Ponto | Pergunta / estímulo | Resposta do estudante (resumo) | Classificação |
| --- | --- | --- | --- |
| Problemas gerais | "Quais problemas você vê, do mais grave ao menos?" | God method em `criarPedido`; difícil testar e evoluir; gateway e e-mail no mesmo fluxo transacional; falha do e-mail após cobrança faz rollback do pedido com o cliente já cobrado; propõe separar criação do pedido e cobrança com retry. Disse que controller e entidade estavam "ok". | Correta e completa no fluxo de pagamento/e-mail; incorreta ao considerar controller e entidade ok |
| Controller e entidade | Pressão: entidade JPA devolvida pela API, setters, status em String | Camada de aplicação com DTO de entrada/saída e mapper, protegendo clientes de mudanças do modelo; enum para tipos e status. | Correta (após pista) |
| Transação aberta na chamada HTTP | "Gateway respondendo em 30 s num pico: o que acontece?" | Timeout faz rollback do pedido enquanto a cobrança pode seguir no gateway; falha externa para as vendas. Não nomeou o mecanismo. | Parcialmente correta |
| Escrita dupla (fora do escopo do M2) | "Pedido commitado e app cai antes de publicar o evento" | Primeiro: rollback desfaz (incorreta, o cenário era pós-commit). Depois: citou outbox sem saber o mecanismo. | Incorreta → parcialmente correta. Tutor reconheceu que saiu do escopo (M9). |
| DIP × DI | Service recebe `MercadoPagoClient` concreto pelo construtor | Não respeita DIP: acopla o core a infraestrutura externa; criar interface com o contrato que o service precisa e implementação por gateway. | Correta (faltou: interface pertence ao domínio e devolve tipo do domínio) |
| Quando não abstrair | "Quando a interface é só cerimônia?" | Quando a dependência é estável/versionada e não vai mudar. | Correta mas superficial (faltou testabilidade em fronteiras externas) |
| Regra de desconto | if/else sobre `tipoCliente` no service | Regra de domínio, mover para `Pedido.calcularDesconto`. Após pista: percentual no enum `TipoCliente`. | Parcialmente correta → correta após pista |
| Setters públicos | "Setters para `total` e `status`: o que fazem com a regra?" | Tornam a regra frágil; remover setters. | Correta (faltou: métodos de intenção que validam transições) |
| Pontos menores | `new RelatorioVendasHelper()`, `findById().get()`, `RuntimeException` | CSV em disco impede escala horizontal; exceção de negócio própria; `get()` quebra sem tratamento. Considerou rollback do pedido inteiro por falta de 1 item um defeito. | Parcialmente correta |
| Concorrência de estoque | (não identificada pelo estudante) | Reconheceu a condição de corrida só depois de apontada. | Não respondeu |

## Demonstrado sem ajuda
- Identificar método com responsabilidades demais e o custo para teste e evolução.
- Risco de efeitos externos (gateway, e-mail) no mesmo fluxo transacional, com o cenário concreto de cliente cobrado sem pedido.
- DIP: depender de contrato em vez de implementação concreta de infraestrutura, com o motivo (core não muda por troca de gateway).
- Levar regra de negócio do service para o domínio.
- Efeito de setters públicos sobre invariantes.
- Estado em disco local impede escala horizontal.

## Exercício
- Proposto: revisão arquitetural de `PedidoService` (`projetos/estudos-gerais/exercicios/m2-teste-pratico/PedidoService.java.md`), sem gabarito no repositório.

## Evidências e verificações
- Observação: `git fetch` falhou nesta máquina (HTTP 403 do proxy); clone local estava em `main`, alinhado com o último `origin/main` conhecido (1116d04). Commits e push a cargo do estudante.

## Erros e correções
- Disse que controller e entidade estavam ok (expõem entidade JPA, setters, status em String).
- Tratou queda pós-commit como rollback (escrita dupla).
- Considerou "tudo ou nada" um bug.
- `findById().get()`: disse NullPointer; é `NoSuchElementException`.
- Não percebeu a condição de corrida no estoque.

## Dúvidas em aberto

## Estado
- Princípios de design (M2): Não demonstrado → **Demonstrado em revisão de código (oral)**. M2 **pulado com evidência**. Justificativa: identificou sozinho o núcleo dos problemas de design e corrigiu DIP, regra no domínio e invariantes com pistas pequenas.
- Limitações da avaliação: tudo oral, sem código escrito nem teste executado; algumas respostas vieram após pista do tutor.

## Veredito honesto
- Demonstrou de fato: enxerga responsabilidades misturadas, acoplamento a infraestrutura e os riscos de consistência do fluxo; sabe a correção de DIP, DTO/mapper, enum e encapsulamento.
- Lacuna mais séria: sabe que algo trava ou quebra, mas não nomeia o mecanismo (pool de conexões, locks, condição de corrida). Concorrência no estoque passou batida.
- Para fechá-la: no M7/M10, reproduzir no laboratório o esgotamento do pool e a venda dupla do último item, medir e corrigir com update atômico.

## Encerramento
- Decisão: avançar para o M3 (modularização).
- Lacunas anotadas para módulos futuros: R08 (pool/transação com HTTP, M7/M10), R09 (concorrência de estoque, M7/M10), R10 (escrita dupla/outbox e idempotência, M9).
- Tempo estudado: a perguntar no encerramento.
- Registro: gravado na pasta local (modo local pelo chat, sem git; decisão do estudante às 15h40). Versionar fica com o estudante.
