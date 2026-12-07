# Prompt — Integração com Retrofit no AgroAjuda

**Data do registro:** 07/12/2026  
**Projeto:** AgroAjuda  
**Tecnologia:** Kotlin, Android Studio e Retrofit

> Observação: este documento registra uma versão reconstruída do prompt utilizado, com base nas funcionalidades e na estrutura da implementação realizada.

## Objetivo

Implementar a comunicação do aplicativo AgroAjuda com uma API utilizando Retrofit, seguindo uma organização adequada das responsabilidades e mantendo a estrutura existente do projeto.

## Prompt reconstruído

Analise a estrutura atual do projeto AgroAjuda e implemente uma integração com uma API adequada ao contexto do aplicativo utilizando Retrofit e Gson.

A implementação deve:

1. Configurar as dependências necessárias do Retrofit e do conversor Gson.
2. Criar uma interface de serviço para definir as requisições à API.
3. Configurar uma instância do Retrofit com a URL base da API.
4. Criar DTOs para representar os dados recebidos da API.
5. Organizar a comunicação com a API por meio de um Repository.
6. Utilizar ViewModel para gerenciar os dados e o estado da requisição.
7. Representar os estados de carregamento, sucesso e erro.
8. Verificar a necessidade da permissão de acesso à internet no AndroidManifest.xml.
9. Implementar testes para verificar o funcionamento da comunicação.
10. Respeitar os padrões e a arquitetura já existentes no projeto.

Antes de criar ou modificar arquivos, analise a estrutura existente para evitar duplicações e alterações desnecessárias. Não substitua funcionalidades ou telas que já estejam implementadas.

## Arquivos relacionados à implementação

- `AgroWeatherService.kt`
- `RetrofitClient.kt`
- `WeatherResponseDto.kt`
- `WeatherRepository.kt`
- `WeatherViewModel.kt`

## Resultado esperado

Uma integração organizada com a API, utilizando Retrofit, com tratamento dos estados de carregamento, sucesso e erro, permitindo que o aplicativo receba e disponibilize os dados obtidos pela comunicação.