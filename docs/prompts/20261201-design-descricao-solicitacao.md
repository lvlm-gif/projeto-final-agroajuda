# PROMPT — IMPLEMENTAÇÃO DO DESIGN DA TELA DE DESCRIÇÃO DA SOLICITAÇÃO

## 1. OBJETIVO
Melhorar o design da tela de Descrição da Solicitação (`TelaDescricaoSolicitacao.kt`) para que ela siga a identidade visual do aplicativo AgroAjuda, adotando os padrões estéticos estabelecidos nas outras telas (Login, Cadastro).

## 2. TELA ALVO
- **Arquivo**: `app/src/main/java/com/example/agroajuda/ui/ui/features/TelaDescricaoSolicitacao.kt`

## 3. SITUAÇÃO ATUAL
A tela apresenta um design simplificado ("cru"), com fundo branco puro, textos pretos e componentes básicos sem a estilização temática do projeto (cores verdes oficiais, logo, ilustração de fundo e tipografia padronizada).

## 4. REFERÊNCIAS VISUAIS UTILIZADAS
- **Cores**: `WhiteWarm` (#F7F7F2) para o fundo, `GreenDark` (#183D27) para títulos e rótulos, e `GreenPrimary` (#397D45) para botões.
- **Componentes**: Logo centralizada com sombra, ilustração de colinas ao fundo (`LoginBackground`), campos de texto com bordas suaves e cantos arredondados (12dp).
- **Espaçamentos**: Margens laterais de 24dp e organização vertical harmônica.

## 5. ALTERAÇÕES VISUAIS SOLICITADAS
- Aplicar o fundo `WhiteWarm` e a ilustração de colinas (`LoginBackground`).
- Incluir a logo do AgroAjuda no topo, centralizada.
- Estilizar o título "Descreva sua solicitação" e o texto de orientação.
- Padronizar o campo de texto (multilinha) com o estilo do projeto (cantos arredondados de 12dp, cores oficiais).
- Padronizar o botão "Enviar solicitação" com a cor oficial (`GreenPrimary`).
- Ajustar espaçamentos e alinhamentos.

## 6. RESTRIÇÕES QUE DEVEM SER RESPEITADAS
- NÃO MODIFICAR O BANCO DE DADOS.
- Não alterar a lógica de envio da solicitação ou navegação.
- Manter a obrigatoriedade do preenchimento e a validação existente.
- Não adicionar novas dependências.
- Preservar a funcionalidade original.
