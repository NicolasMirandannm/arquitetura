# Backlog e pendências

## Abertas
- [ ] Testar o primeiro push a partir deste PC (credenciais git locais) e confirmar com `git ls-remote origin main`.
- [ ] Decidir se o repositório sai do OneDrive (risco de conflito com `.git`).
- [ ] Normalizar fins de linha: o `git status` mostra todos os arquivos como modificados por CRLF. Adicionar `.gitattributes` com `* text=auto` ou ajustar `core.autocrlf`, e só então commitar.
- [ ] (Só para sessões na nuvem; não bloqueia as locais) Instalar o Claude GitHub App no repositório `NicolasMirandannm/arquitetura` (https://github.com/apps/claude/installations/select_target) ou reconectar o GitHub nas configurações de conectores do claude.ai. Sem isso o push a partir da nuvem é recusado.
- [ ] Anexar o repositório ao ambiente em nuvem "Estudo Arquitetura" para as próximas sessões já começarem com o clone.
- [ ] Testar o ciclo completo em duas máquinas: sessão curta no PC, push confirmado, sessão no notebook lendo o que o PC gravou.
- [ ] Levantar recursos do notebook e do PC (preencher `AMBIENTE.md`) antes de definir a stack local.
- [ ] Verificar se o Docker daemon sobe no ambiente em nuvem; se não, laboratórios com containers rodam local.
- [ ] Preencher o perfil e fazer o diagnóstico M0 por bloco (`01-primeira-sessao.md`).
- [ ] Avaliar as competências ainda não observadas.
- [ ] Verificar versões e documentação oficial antes de configurar ferramentas; revisar licenças e recursos gratuitos.
- [ ] Registrar o momento de estudar IA básica.
- [ ] Escolher qual broker aprofundar primeiro no M8 (RabbitMQ ou Kafka) e registrar em ADR.
- [ ] A partir do M5, alternar laboratório com estudos de caso em domínios diferentes.

## Concluídas
- [x] Definir onde guardar código e evidências: repositório criado em 16/11/2026, com `projetos/<projeto>/{sessoes,docs,app}`.
- [x] Duração por sessão: decidida pelo estudante, sem fixar nem perguntar no início; tempo perguntado no encerramento (decisão do `prompt_diario`, incorporada ao método v3.0 em 16/11/2026).
