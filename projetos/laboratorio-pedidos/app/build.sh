#!/usr/bin/env bash
# Compila e roda tudo com o JDK 21+ (sem Maven, sem rede).
# No Windows: rode no Git Bash (troque ":" por ";" no -cp se usar o PowerShell).
set -u
cd "$(dirname "$0")"
rm -rf out && mkdir -p out/main out/test
javac -encoding UTF-8 -d out/main $(find src/main/java -name '*.java') || exit 1
javac -encoding UTF-8 -d out/test -cp out/main $(find src/test/java -name '*.java') || exit 1
J="java -Dstdout.encoding=UTF-8 -cp out/main:out/test"
rc=0
echo "== App";         $J lab.loja.App || rc=1
echo "== Testes";      $J lab.loja.pedidos.PedidoServiceTest || rc=1
                       $J lab.loja.pagamentos.PagamentoServiceTest || rc=1
echo "== Arquitetura"; $J lab.loja.arquitetura.ArquiteturaModulosTest out/main || rc=1
exit $rc
