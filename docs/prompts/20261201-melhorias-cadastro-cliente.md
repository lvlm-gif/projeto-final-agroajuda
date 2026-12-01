# PROMPT — MELHORIAS NA TELA DE CADASTRO DE CLIENTE | AGROAJUDA

## 1. OBJETIVO DA TAREFA
Implementar duas melhorias funcionais na tela de Cadastro de Cliente (`TelaCadastroCliente.kt`), mantendo o design visual estabelecido e garantindo a navegação correta e a segurança na visualização de dados sensíveis.

## 2. MELHORIAS SOLICITADAS

### Seta para Voltar
- **Localização**: Topo da tela.
- **Ação**: Ao ser clicada, deve retornar o usuário à página de LOGIN.
- **Implementação**: Utilizar o `IconButton` com o ícone `ArrowBack` e o callback de navegação existente.

### Visualização de Senha (Ícone de Olhinho)
- **Localização**: Dentro do campo de senha, no lado direito (`trailingIcon`).
- **Comportamento**: 
    - Por padrão, a senha deve estar oculta (caracteres mascarados).
    - Adicionar o ícone de "olhinho" (Material Icons) para alternar a visibilidade.
    - Ao clicar, mostrar o texto da senha; ao clicar novamente, ocultar.
- **Estilo**: Deve respeitar o design atual do campo de texto (cantos arredondados, cores oficiais).

## 3. RESTRIÇÕES
- NÃO alterar o banco de dados (Room, entidades, DAOs).
- NÃO modificar a estrutura de persistência.
- NÃO alterar o design de outras telas.
- Preservar o design visual restaurado na etapa anterior.
- Seguir os padrões de documentação e nomenclatura da equipe.
