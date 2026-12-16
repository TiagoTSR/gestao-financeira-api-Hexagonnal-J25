# Levantamento SonarQube — backend

Data: 16/12/2026. Origem: painel Problems do SonarQube for IDE no VS Code, em modo local.

Foram ativados os 183 arquivos Java de `src/main/java`; o painel apresentou 76 avisos em 33 arquivos. Ativar os arquivos não comprova, por si só, que toda análise pendente tenha concluído; arquivos ausentes desta lista não devem ser considerados comprovadamente sem avisos. Os testes em `src/test` não foram incluídos. Os números de linha e as mensagens refletem o estado do código no momento da verificação. A análise local pode diferir de um SonarQube Server ou Cloud conectado e seu perfil de qualidade.

Os avisos abaixo estão reproduzidos conforme o painel. As referências a locais adicionais indicam outros pontos relacionados ao mesmo alerta, não novas ocorrências na contagem.

## DataIntegrityMessageResolver.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/in/web/exception/DataIntegrityMessageResolver.java](../src/main/java/com/decodex/br/adapters/in/web/exception/DataIntegrityMessageResolver.java)

- Linha 11, coluna 51: Define a constant instead of duplicating this literal "Já existe uma categoria com este nome." 3 times. [+2 locations]

## ExcelStyleFactory.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/out/excel/style/ExcelStyleFactory.java](../src/main/java/com/decodex/br/adapters/out/excel/style/ExcelStyleFactory.java)

- Linha 20, coluna 53: Define a constant instead of duplicating this literal "Segoe UI" 9 times. [+8 locations]

## RelatorioSolicitacaoEntity.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/out/persistence/entity/RelatorioSolicitacaoEntity.java](../src/main/java/com/decodex/br/adapters/out/persistence/entity/RelatorioSolicitacaoEntity.java)

- Linha 56, coluna 59: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## TenantEntity.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/out/persistence/entity/TenantEntity.java](../src/main/java/com/decodex/br/adapters/out/persistence/entity/TenantEntity.java)

- Linha 30, coluna 55: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## LancamentoEstatisticaAdapter.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/out/persistence/LancamentoEstatisticaAdapter.java](../src/main/java/com/decodex/br/adapters/out/persistence/LancamentoEstatisticaAdapter.java)

- Linha 76, coluna 42: Define a constant instead of duplicating this literal "dataVencimento" 3 times. [+2 locations]

## LancamentoSpecification.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/adapters/out/persistence/specification/LancamentoSpecification.java](../src/main/java/com/decodex/br/adapters/out/persistence/specification/LancamentoSpecification.java)

- Linha 26, coluna 51: Refactor this method to reduce its Cognitive Complexity from 32 to the 15 allowed. [+18 locations]
- Linha 43, coluna 50: Define a constant instead of duplicating this literal "dataVencimento" 3 times. [+2 locations]

## PessoaSpecification.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/out/persistence/specification/PessoaSpecification.java](../src/main/java/com/decodex/br/adapters/out/persistence/specification/PessoaSpecification.java)

- Linha 23, coluna 47: Refactor this method to reduce its Cognitive Complexity from 19 to the 15 allowed. [+12 locations]

## S.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/adapters/S.java](../src/main/java/com/decodex/br/adapters/S.java)

- Linha 3, coluna 14: Remove this empty class, write its code or make it an "interface".

## CategoriaFilter.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/application/dto/categoria/CategoriaFilter.java](../src/main/java/com/decodex/br/application/dto/categoria/CategoriaFilter.java)

- Linha 10, coluna 12: Add a nested comment explaining why this method is empty, throw an UnsupportedOperationException or complete the implementation.

## LancamentoFilter.java — 11 avisos

Arquivo: [src/main/java/com/decodex/br/application/dto/lancamento/LancamentoFilter.java](../src/main/java/com/decodex/br/application/dto/lancamento/LancamentoFilter.java)

- Linha 26, coluna 12: Add a nested comment explaining why this method is empty, throw an UnsupportedOperationException or complete the implementation.
- Linha 53, coluna 14: Rename this method name to match the regular expression '^[a-z][a-zA-Z0-9]*$'.
- Linha 53, coluna 14: Update this method so that its implementation is not identical to "setDataVencimentoDe" on line 49. [+1 location]
- Linha 65, coluna 14: Rename this method name to match the regular expression '^[a-z][a-zA-Z0-9]*$'.
- Linha 65, coluna 14: Update this method so that its implementation is not identical to "setDataVencimentoAte" on line 61. [+1 location]
- Linha 77, coluna 14: Rename this method name to match the regular expression '^[a-z][a-zA-Z0-9]*$'.
- Linha 77, coluna 14: Update this method so that its implementation is not identical to "setDataPagamento" on line 73. [+1 location]
- Linha 129, coluna 14: Rename this method name to match the regular expression '^[a-z][a-zA-Z0-9]*$'.
- Linha 129, coluna 14: Update this method so that its implementation is not identical to "setCategoriaId" on line 125. [+1 location]
- Linha 141, coluna 14: Rename this method name to match the regular expression '^[a-z][a-zA-Z0-9]*$'.
- Linha 141, coluna 14: Update this method so that its implementation is not identical to "setPessoaId" on line 137. [+1 location]

## PessoaCreateDTO.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/application/dto/pessoa/PessoaCreateDTO.java](../src/main/java/com/decodex/br/application/dto/pessoa/PessoaCreateDTO.java)

- Linha 45, coluna 19: Refactor this method to reduce its Cognitive Complexity from 16 to the 15 allowed. [+16 locations]

## PessoaFilter.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/application/dto/pessoa/PessoaFilter.java](../src/main/java/com/decodex/br/application/dto/pessoa/PessoaFilter.java)

- Linha 14, coluna 9: Add a nested comment explaining why this method is empty, throw an UnsupportedOperationException or complete the implementation.

## PessoaUpdateDTO.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/application/dto/pessoa/PessoaUpdateDTO.java](../src/main/java/com/decodex/br/application/dto/pessoa/PessoaUpdateDTO.java)

- Linha 45, coluna 19: Refactor this method to reduce its Cognitive Complexity from 16 to the 15 allowed. [+16 locations]

## RelatorioDownloadDTO.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/application/dto/relatorio/RelatorioDownloadDTO.java](../src/main/java/com/decodex/br/application/dto/relatorio/RelatorioDownloadDTO.java)

- Linha 3, coluna 15: Override equals, hashCode and toString to consider array's content in the method [+1 location]

## JwtAuthenticationFilter.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/config/security/JwtAuthenticationFilter.java](../src/main/java/com/decodex/br/config/security/JwtAuthenticationFilter.java)

- Linha 51, coluna 55: Replace "ignored" with an unnamed pattern.
- Linha 51, coluna 64: Remove this block of code, fill it in, or add a comment explaining why it is empty.

## TokenService.java — 5 avisos

Arquivo: [src/main/java/com/decodex/br/config/security/TokenService.java](../src/main/java/com/decodex/br/config/security/TokenService.java)

- Linha 42, coluna 33: Define a constant instead of duplicating this literal "gestao-financeira-api" 3 times. [+2 locations]
- Linha 44, coluna 32: Define a constant instead of duplicating this literal "tenant_id" 3 times. [+2 locations]
- Linha 64, coluna 43: Replace "exception" with an unnamed pattern.
- Linha 85, coluna 28: Replace "exception" with an unnamed pattern.
- Linha 98, coluna 28: Replace "exception" with an unnamed pattern.

## Categoria.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/domain/model/Categoria.java](../src/main/java/com/decodex/br/domain/model/Categoria.java)

- Linha 10, coluna 2: Make this private field "final", it is never reassigned. [+1 location]

## Lancamento.java — 8 avisos

Arquivo: [src/main/java/com/decodex/br/domain/model/Lancamento.java](../src/main/java/com/decodex/br/domain/model/Lancamento.java)

- Linha 19, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 45, coluna 12: Constructor has 9 parameters, which is greater than 7 authorized.
- Linha 53, coluna 12: Constructor has 13 parameters, which is greater than 7 authorized.
- Linha 65, coluna 69: Extract this nested ternary operation into an independent statement.
- Linha 72, coluna 12: Constructor has 8 parameters, which is greater than 7 authorized.
- Linha 77, coluna 12: Constructor has 12 parameters, which is greater than 7 authorized.
- Linha 128, coluna 80: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.
- Linha 159, coluna 17: Method has 8 parameters, which is greater than 7 authorized.

## Pessoa.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/domain/model/Pessoa.java](../src/main/java/com/decodex/br/domain/model/Pessoa.java)

- Linha 13, coluna 2: Make this private field "final", it is never reassigned. [+2 locations]

## Tenant.java — 8 avisos

Arquivo: [src/main/java/com/decodex/br/domain/model/Tenant.java](../src/main/java/com/decodex/br/domain/model/Tenant.java)

- Linha 8, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 9, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 10, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 11, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 12, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 18, coluna 46: Remove the unnecessary boolean literal.
- Linha 19, coluna 78: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.
- Linha 23, coluna 52: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## Usuario.java — 4 avisos

Arquivo: [src/main/java/com/decodex/br/domain/model/Usuario.java](../src/main/java/com/decodex/br/domain/model/Usuario.java)

- Linha 11, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 12, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 15, coluna 5: Make this private field "final", it is never reassigned. [+1 location]
- Linha 22, coluna 71: Define a constant instead of duplicating this literal "00000000-0000-0000-0000-000000000001" 3 times. [+2 locations]

## DashboardService.java — 3 avisos

Arquivo: [src/main/java/com/decodex/br/domain/service/DashboardService.java](../src/main/java/com/decodex/br/domain/service/DashboardService.java)

- Linha 34, coluna 28: Refactor this method to reduce its Cognitive Complexity from 17 to the 15 allowed. [+15 locations]
- Linha 35, coluna 79: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.
- Linha 37, coluna 36: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## CategoriaController.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/features/categoria/api/CategoriaController.java](../src/main/java/com/decodex/br/features/categoria/api/CategoriaController.java)

- Linha 51, coluna 51: Extract this nested ternary operation into an independent statement.
- Linha 52, coluna 51: Extract this nested ternary operation into an independent statement.

## LancamentoController.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/features/lancamentos/api/LancamentoController.java](../src/main/java/com/decodex/br/features/lancamentos/api/LancamentoController.java)

- Linha 59, coluna 51: Extract this nested ternary operation into an independent statement.
- Linha 60, coluna 51: Extract this nested ternary operation into an independent statement.

## LancamentoApplicationService.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/features/lancamentos/application/LancamentoApplicationService.java](../src/main/java/com/decodex/br/features/lancamentos/application/LancamentoApplicationService.java)

- Linha 112, coluna 29: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## ParcelamentoFactory.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/features/lancamentos/application/ParcelamentoFactory.java](../src/main/java/com/decodex/br/features/lancamentos/application/ParcelamentoFactory.java)

- Linha 33, coluna 20: Extract this nested ternary operation into an independent statement.
- Linha 65, coluna 77: Cast one of the operands of this subtraction operation to a "long".

## LancamentoRepositoryAdapter.java — 3 avisos

Arquivo: [src/main/java/com/decodex/br/features/lancamentos/infrastructure/persistence/LancamentoRepositoryAdapter.java](../src/main/java/com/decodex/br/features/lancamentos/infrastructure/persistence/LancamentoRepositoryAdapter.java)

- Linha 31, coluna 32: Define a constant instead of duplicating this literal "dataVencimento" 3 times. [+2 locations]
- Linha 106, coluna 16: Call transactional methods via an injected dependency instead of directly via 'this'.
- Linha 174, coluna 16: Call transactional methods via an injected dependency instead of directly via 'this'.

## PessoaController.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/features/pessoa/api/PessoaController.java](../src/main/java/com/decodex/br/features/pessoa/api/PessoaController.java)

- Linha 51, coluna 51: Extract this nested ternary operation into an independent statement.
- Linha 52, coluna 51: Extract this nested ternary operation into an independent statement.

## RelatorioFile.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/features/relatorios/application/model/RelatorioFile.java](../src/main/java/com/decodex/br/features/relatorios/application/model/RelatorioFile.java)

- Linha 3, coluna 15: Override equals, hashCode and toString to consider array's content in the method [+1 location]

## RelatorioSolicitacao.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/features/relatorios/application/model/RelatorioSolicitacao.java](../src/main/java/com/decodex/br/features/relatorios/application/model/RelatorioSolicitacao.java)

- Linha 9, coluna 15: Override equals, hashCode and toString to consider array's content in the method [+1 location]

## RelatorioAsyncApplicationService.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/features/relatorios/application/RelatorioAsyncApplicationService.java](../src/main/java/com/decodex/br/features/relatorios/application/RelatorioAsyncApplicationService.java)

- Linha 34, coluna 36: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.
- Linha 59, coluna 31: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## RelatorioProcessingApplicationService.java — 2 avisos

Arquivo: [src/main/java/com/decodex/br/features/relatorios/application/RelatorioProcessingApplicationService.java](../src/main/java/com/decodex/br/features/relatorios/application/RelatorioProcessingApplicationService.java)

- Linha 68, coluna 35: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.
- Linha 98, coluna 43: Explicitly specify the time zone by passing a ZoneId or a Clock to the .now() method.

## GestaoFinanceiraApiHexagonalJ25Application.java — 1 aviso

Arquivo: [src/main/java/com/decodex/br/GestaoFinanceiraApiHexagonalJ25Application.java](../src/main/java/com/decodex/br/GestaoFinanceiraApiHexagonalJ25Application.java)

- Linha 16, coluna 21: Refactor this method to reduce its Cognitive Complexity from 21 to the 15 allowed. [+17 locations]


