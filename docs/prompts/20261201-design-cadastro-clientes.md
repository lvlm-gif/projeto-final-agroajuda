# PROMPT — DESIGN DA TELA DE CADASTRO DE CLIENTES | AGROAJUDA

## 1. CONTEXTO
Estamos desenvolvendo o aplicativo AgroAjuda, um projeto Android feito em Kotlin e Jetpack Compose.
A tela `TelaCadastroCliente` já existe no projeto e possui os campos e funcionalidades necessários para o cadastro de clientes. Entretanto, atualmente apresenta um visual muito cru, simples e predominantemente em preto e branco.

## 2. OBJETIVO PRINCIPAL
Modificar visualmente a `TelaCadastroCliente.kt` para que ela fique parecida com as outras telas do AgroAjuda que já possuem cores e design definidos (como Login e Cadastro de Profissional).

## 3. REFERÊNCIAS VISUAIS
- **Cores**: Fundo `WhiteWarm` (#F7F7F2), títulos/rótulos `GreenDark` (#183D27), botões `GreenPrimary` (#397D45).
- **Componentes**: Logo centralizada com sombra, ilustração de colinas ao fundo (`LoginBackground`), campos de texto com bordas suaves e cantos arredondados (12dp).
- **Espaçamentos**: Margens laterais de 24dp e organização vertical harmônica.

## 4. O QUE DEVE SER ALTERADO
Trabalhe diretamente na `TelaCadastroCliente.kt` existente para:
- Aplicar as cores oficiais.
- Melhorar a aparência dos campos de preenchimento.
- Padronizar o botão "Cadastrar".
- Incluir a logo e estilizar título/textos.
- Ajustar espaçamentos e alinhamentos.

## 5. RESTRIÇÕES
- Não modificar o banco de dados Room, entidades, DAOs ou ViewModels.
- Manter todos os campos e validações funcionais existentes.
- Não adicionar novas dependências.
- Preservar a funcionalidade original de navegação.
