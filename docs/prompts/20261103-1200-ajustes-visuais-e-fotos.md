# Ajustes visuais e fotos — AgroAjuda

Quero realizar melhorias visuais na tela de status das solicitações e na exibição das fotos dos profissionais no aplicativo AgroAjuda.

Utilize os prints do protótipo criado no Lovable como referência visual, respeitando também as telas que já existem no projeto Android.

**IMPORTANTE:** Não quero reconstruir o aplicativo nem fugir da identidade visual atual. Quero apenas aprimorar a organização e a aparência, mantendo o funcionamento das funcionalidades existentes.

## 1. Tela de Minhas Solicitações

Utilize o protótipo do Lovable como referência, mas faça os seguintes ajustes:

### Cabeçalho
- Não adicionar ícone de notificação no canto superior direito. O aplicativo não possui essa funcionalidade.
- Manter o nome AgroAjuda centralizado na parte superior.
- A plantinha antes do nome pode ser mantida, pois representa a identidade do aplicativo, mas não é obrigatório criar ou modificar a logo.
- Reduzir bastante a área ocupada pelo fundo verde.
- O verde deve ficar concentrado na parte superior, próximo à identificação do aplicativo.
- O título "Minhas solicitações" deve ficar centralizado, com fundo branco ou claro, e não dentro de uma grande área verde.
- O texto "Toque em um cartão para ver os detalhes" também deve ficar centralizado e em uma cor adequada ao fundo claro.

### Cartões das solicitações
Gostei bastante do modelo de cartões do Lovable. Quero manter:
- Cantos arredondados;
- Sombras discretas;
- Foto do profissional;
- Nome e profissão;
- Situação atual da solicitação;
- Seta para expandir e recolher.

Cada solicitação deve aparecer inicialmente recolhida.

Ao clicar no cartão ou na seta, seus detalhes devem aparecer. Ao clicar novamente, devem ficar ocultos.

### Detalhes da solicitação
Na parte expandida, manter:
- Descrição da solicitação;
- Data;
- Telefone do profissional;
- Andamento da solicitação.

Manter a linha do tempo vertical com as três etapas já existentes:
1. Pendente;
2. Aceita;
3. Concluída.

Destacar visualmente a etapa atual e manter as demais em tons neutros.

A expansão deve acontecer de maneira suave e organizada. Cada cartão deve funcionar independentemente, sem misturar os dados de solicitações diferentes.

## 2. Correção das fotos dos profissionais

Existe um problema no aplicativo que precisa ser investigado e corrigido.

Atualmente, quando um profissional cadastra uma foto, ela aparece na tela de detalhes do profissional, mas não aparece na lista de "Profissionais disponíveis".

Quero que a mesma foto cadastrada seja exibida também no cartão do profissional na lista de profissionais disponíveis.

Antes de modificar o código:
- Analise como a foto está sendo cadastrada e armazenada.
- Identifique como a tela de detalhes consegue recuperar e exibir essa imagem.
- Verifique por que a lista de profissionais disponíveis não está exibindo a mesma imagem.
- Reaproveite a origem dos dados e o mecanismo de carregamento já existentes, sempre que possível.

A foto deve aparecer em tamanho adequado no cartão, com cantos arredondados.

Se o profissional não tiver foto cadastrada, manter o ícone padrão de usuário.

Não criar um novo cadastro de imagem, não duplicar informações e não alterar desnecessariamente a estrutura do banco de dados.

## 3. Cores e identidade visual

Utilizar exclusivamente a paleta já existente no projeto:

- GreenPrimary: #397D45
- GreenDark: #183D27
- GreenLight: #B9D1A8
- WhiteWarm: #F7F7F2
- GreenSecondary: #81C784
- GreenTertiary: #2E7D32
- BackgroundLight: #F1F8E9
- SurfaceLight: #FFFFFF
- OnPrimary: #FFFFFF
- OnBackground: #1B5E20
- OnSurface: #1B5E20

Reutilizar as cores existentes em Color.kt e Theme.kt. Não criar novos tons de verde sem necessidade.

Manter a aparência visual consistente com as outras telas do AgroAjuda.

## 4. Limites desta alteração

- Não criar uma nova tela de status.
- Não implementar barra de navegação inferior agora. A equipe ainda vai decidir como organizar essa parte.
- Não adicionar ícone de notificação.
- Não criar novas funcionalidades fora do que foi solicitado.
- Não alterar o fluxo de cadastro dos profissionais.
- Não modificar a lógica de criação e salvamento das solicitações.
- Não alterar entidades, DAOs, repositórios ou estrutura do banco Room sem necessidade comprovada.
- Não adicionar Firebase, APIs ou serviços externos.
- Não fazer refatorações gerais no projeto.

**Preservar integralmente o funcionamento atual do Room e das solicitações.** A persistência acabou de ser corrigida e está funcionando nos testes realizados.

## 5. Organização e documentação

Antes de implementar, analise os arquivos envolvidos e identifique exatamente onde as alterações serão necessárias.

Faça somente as mudanças relacionadas a este pedido, respeitando a arquitetura atual do projeto e as orientações do AGENTS.md.

Siga a regra de documentação do projeto:
- Salvar o prompt utilizado em `docs/prompts`.
- Salvar a resposta e o registro das alterações em `docs/outputs`.
- Utilizar nomes de arquivos com data e horário, seguindo o padrão já adotado no projeto.

Ao finalizar:
- Informar quais arquivos foram modificados.
- Explicar brevemente o que foi alterado.
- Informar se a correção das fotos foi realizada.
- Executar `app:assembleDebug` para verificar se o projeto compila.
- Não afirmar que houve teste no celular se ele não foi realizado.

O objetivo é aprimorar a apresentação visual sem comprometer nenhuma funcionalidade que já está funcionando.
