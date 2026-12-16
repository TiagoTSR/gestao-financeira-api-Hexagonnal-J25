# Levantamento SonarQube — React

Data: 16/12/2026. Origem: painel Problems do VS Code com SonarQube for IDE em modo local.

Foram ativados 47 arquivos TypeScript e TSX, incluindo testes e arquivos de configuração. O painel apresentou 41 avisos do SonarQube. A ativação não comprova que toda análise pendente tenha concluído; arquivos ausentes da lista não devem ser considerados comprovadamente sem avisos. Uma análise conectada ao SonarQube Server ou Cloud pode ter regras e resultados diferentes.

As mensagens abaixo foram registradas conforme exibidas pelo editor. Locais adicionais citados pela extensão não são contados como novos avisos.

## app/lancamentos/[id]/page.tsx — 1 aviso

Arquivo: [app/lancamentos/[id]/page.tsx](../gestao-front-react/app/lancamentos/[id]/page.tsx)

- Linha 13, coluna 52: Mark the props of the component as read-only.

## app/pessoas/[id]/page.tsx — 1 aviso

Arquivo: [app/pessoas/[id]/page.tsx](../gestao-front-react/app/pessoas/[id]/page.tsx)

- Linha 13, coluna 48: Mark the props of the component as read-only.

## components/auth/AuthGuard.tsx — 1 aviso

Arquivo: [components/auth/AuthGuard.tsx](../gestao-front-react/components/auth/AuthGuard.tsx)

- Linha 7, coluna 27: Mark the props of the component as read-only.

## components/lancamentos/LancamentoCadastro.tsx — 8 avisos

Arquivo: [components/lancamentos/LancamentoCadastro.tsx](../gestao-front-react/components/lancamentos/LancamentoCadastro.tsx)

- Linha 50, coluna 36: Mark the props of the component as read-only.
- Linha 56, coluna 45: Prefer `Number.isNaN` over `isNaN`.
- Linha 99, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 123, coluna 52: Prefer `Number.parseFloat` over `parseFloat`.
- Linha 127, coluna 17: Extract this nested ternary operation into an independent statement.
- Linha 133, coluna 17: Extract this nested ternary operation into an independent statement.
- Linha 151, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 162, coluna 34: 'FormEvent' is deprecated.

## components/lancamentos/LancamentosPesquisa.tsx — 7 avisos

Arquivo: [components/lancamentos/LancamentosPesquisa.tsx](../gestao-front-react/components/lancamentos/LancamentosPesquisa.tsx)

- Linha 60, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 63, coluna 37: 'FormEvent' is deprecated.
- Linha 66, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 88, coluna 7: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 181, coluna 16: A form label must be associated with a control.
- Linha 261, coluna 39: Move this component definition out of the parent component and pass data as props.
- Linha 269, coluna 39: Move this component definition out of the parent component and pass data as props.

## components/login/LoginCard.tsx — 1 aviso

Arquivo: [components/login/LoginCard.tsx](../gestao-front-react/components/login/LoginCard.tsx)

- Linha 19, coluna 39: 'FormEvent' is deprecated.

## components/message/Message.tsx — 1 aviso

Arquivo: [components/message/Message.tsx](../gestao-front-react/components/message/Message.tsx)

- Linha 10, coluna 25: Mark the props of the component as read-only.

## components/navbar/Navbar.tsx — 3 avisos

Arquivo: [components/navbar/Navbar.tsx](../gestao-front-react/components/navbar/Navbar.tsx)

- Linha 65, coluna 9: Avoid non-native interactive elements. If using native HTML is not possible, add an appropriate role and support for tabbing, mouse, keyboard, and touch inputs to an interactive content element.
- Linha 65, coluna 9: Visible, non-interactive elements with click handlers must have at least one keyboard listener.
- Linha 105, coluna 13: Anchor used as a button. Anchors are primarily expected to navigate. Use the button element instead.

## components/pessoas/PessoaCadastro.tsx — 6 avisos

Arquivo: [components/pessoas/PessoaCadastro.tsx](../gestao-front-react/components/pessoas/PessoaCadastro.tsx)

- Linha 10, coluna 22: Remove this unused import of 'CriarPessoaRequest'.
- Linha 31, coluna 32: Mark the props of the component as read-only.
- Linha 37, coluna 41: Prefer `Number.isNaN` over `isNaN`.
- Linha 65, coluna 18: Prefer using nullish coalescing operator (`??`) instead of a ternary expression, as it is simpler to read.
- Linha 80, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 113, coluna 34: 'FormEvent' is deprecated.

## components/pessoas/PessoasPesquisa.tsx — 7 avisos

Arquivo: [components/pessoas/PessoasPesquisa.tsx](../gestao-front-react/components/pessoas/PessoasPesquisa.tsx)

- Linha 56, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 59, coluna 37: 'FormEvent' is deprecated.
- Linha 62, coluna 5: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 108, coluna 7: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 123, coluna 7: Anchor used as a button. Anchors are primarily expected to navigate. Use the button element instead.
- Linha 127, coluna 11: Promises must be awaited, end with a call to .catch, end with a call to .then with a rejection handler or be explicitly marked as ignored with the `void` operator.
- Linha 254, coluna 35: Move this component definition out of the parent component and pass data as props.

## components/providers/PrimeProvider.tsx — 1 aviso

Arquivo: [components/providers/PrimeProvider.tsx](../gestao-front-react/components/providers/PrimeProvider.tsx)

- Linha 10, coluna 31: Mark the props of the component as read-only.

## services/categoria.service.test.ts — 1 aviso

Arquivo: [services/categoria.service.test.ts](../gestao-front-react/services/categoria.service.test.ts)

- Linha 27, coluna 5: Prefer "expect(resultado).toHaveLength(2)" over this generic assertion for better reporting; it works on any object with a numeric length property.

## services/lancamento.service.test.ts — 1 aviso

Arquivo: [services/lancamento.service.test.ts](../gestao-front-react/services/lancamento.service.test.ts)

- Linha 49, coluna 5: Prefer "expect(resultado.conteudo).toHaveLength(1)" over this generic assertion for better reporting; it works on any object with a numeric length property.

## services/pessoa.service.test.ts — 1 aviso

Arquivo: [services/pessoa.service.test.ts](../gestao-front-react/services/pessoa.service.test.ts)

- Linha 40, coluna 5: Prefer "expect(resultado.conteudo).toHaveLength(1)" over this generic assertion for better reporting; it works on any object with a numeric length property.

## vitest.config.ts — 1 aviso

Arquivo: [vitest.config.ts](../gestao-front-react/vitest.config.ts)

- Linha 3, coluna 18: Prefer `node:path` over `path`.
