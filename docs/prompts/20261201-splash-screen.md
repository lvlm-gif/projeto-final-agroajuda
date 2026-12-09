# Prompt: Implementação da Splash Screen como Tela Inicial

## Objetivo
Configurar a Splash Screen existente para ser a primeira tela exibida ao abrir o AgroAjuda, realizando a transição automática para a Home após um curto período.

## Requisitos
- Definir `NavTarget.Splash` como o `startDestination` no `NavGraph`.
- Configurar o tempo de exibição na Splash Screen (aprox. 2 segundos).
- Após o tempo, navegar para `NavTarget.Home`.
- Remover a Splash Screen da pilha de navegação após a transição.
- Manter a logo e a frase institucional existentes.
- Corrigir eventuais erros de compilação nos arquivos afetados.

## Restrições
- Não alterar o banco de dados.
- Não adicionar funcionalidades de clima.
- Não modificar o design das outras telas.
- Preservar a arquitetura MVVM.
