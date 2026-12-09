# PROMPT — IMPLEMENTAÇÃO DA TELA DE ABERTURA DO AGROAJUDA

## Objetivo
Adicionar uma tela de abertura (Splash Screen) ao aplicativo AgroAjuda, exibida imediatamente quando o usuário abrir o aplicativo.

## 1. Visual da tela
A tela deve ser extremamente simples, organizada e agradável, respeitando integralmente a identidade visual que já está definida no projeto.

Elementos:
- Logo atual do AgroAjuda centralizada.
- Nome "AgroAjuda".
- Frase: "Conectando quem cultiva a quem entende."

A tela deve utilizar as cores, o tema, a tipografia e o estilo visual já existentes no aplicativo.

## 2. Funcionamento
- A tela deve aparecer ao iniciar o aplicativo.
- Permanecer visível por aproximadamente 2 segundos.
- Encaminhar automaticamente o usuário para a tela de Login (conforme o fluxo atual do NavGraph).
- Não permitir que o botão voltar retorne à Splash Screen.

## 3. Restrições obrigatórias
- Utilizar Kotlin, Jetpack Compose e Material 3.
- Respeitar a arquitetura e a navegação existentes.
- Reutilizar a logo já existente no projeto.
- Não alterar banco de dados ou ViewModels existentes.
- Não adicionar bibliotecas desnecessárias.
