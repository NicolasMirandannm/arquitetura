# Ambientes de estudo

Fatos verificados em 16/11/2026 na sessão de configuração do repositório (não é sessão de estudo). Reverificar antes de depender deles: versões e limites mudam.

## Nuvem (Claude Code na web, ambiente "Estudo Arquitetura")

- Verificado: Java e Maven e Gradle instalados; PostgreSQL 16 instalado (cliente e pacote do servidor; servidor não foi iniciado); git 2.43; gh; Node 22; Python 3.13; 4 vCPU; 16 GB de RAM; disco com folga.
- Verificado: o cliente Docker existe, mas o **daemon não está rodando** (`docker run` falhou). Não foi testado se dá para subir um.
- Rede limitada: Maven Central, Docker Hub e GitHub responderam ao teste; um build real ainda não foi feito.
- Container efêmero: só o que foi enviado por push ao repositório sobrevive.
- Execução em VM compartilhada: medições de desempenho (M10) têm ruído; registrar como fator de confusão.
- Provável inviável ou a verificar: M6 (atrasos de rede induzidos), M11 (containers e Kubernetes) e M13 (Prometheus, Grafana, Kafka, ELK) por depender de Docker e privilégios.

## Notebook e PC (local)

Levantado em 07/12/2026 pelo app desktop do Claude (fatos verificados do aparelho; o restante segue pendente).

- Verificado: PC "nicolas", Windows x64, usuário `nicol`. Pasta do repositório: `C:\Users\nicol\OneDrive\Área de Trabalho\estudos_local\arquitetura` (dentro do OneDrive).
- Verificado: existem `.m2` (Maven já usado) e a pasta `supplio-spl137` no perfil do usuário.
- Verificado: o repositório local está em `main`, com `origin` apontando para https://github.com/NicolasMirandannm/arquitetura.
- Atenção: o shell que o Claude usa aqui é uma VM Linux (4 vCPU, ~3 GB de RAM), não o Windows. Esses números **não** descrevem a máquina; não usar para planejar medições de M10.
- Atenção: pasta dentro do OneDrive pode gerar conflito de sincronização com o git (arquivos `.git` em sincronização). Avaliar mover o repo para fora do OneDrive.
- Pendente (preencher com você): CPU, RAM, versão do JDK, Maven/Gradle, Docker Desktop (instalado? WSL2?), editor, e o notebook.

## Acesso ao repositório

- Repositório: https://github.com/NicolasMirandannm/arquitetura
- Em 16/11/2026 o push a partir da nuvem foi recusado: o Claude GitHub App não está instalado nesse repositório. Só afeta sessões na nuvem.
- Decisão de 07/12/2026: as sessões passam a ser **locais, neste PC**, na pasta do repositório. O push usa as credenciais git da própria máquina; não depende do GitHub App. Ainda não foi testado um push a partir daqui.
