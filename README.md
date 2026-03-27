# Gerador de Frases Motivacionais

Projeto com frontend estatico e backend Java Spring Boot.

## Estrutura

- `front/`: pagina HTML, CSS e JavaScript para consumir a API.
- `demo/`: backend Spring Boot com endpoint `GET /api/frase`.

## Rodando o backend localmente

No diretorio `demo`, execute:

```powershell
$env:MAVEN_OPTS='-Dmaven.repo.local=.m2/repository'
.\mvnw.cmd spring-boot:run
```

A API ficara disponivel em:

```text
http://localhost:8080/api/frase
```

## Rodando o frontend localmente

Abra `front/index.html` com uma extensao como Live Server, ou sirva a pasta `front/` com qualquer servidor estatico.

O frontend le a URL da API desta meta tag:

```html
<meta name="api-url" content="http://localhost:8080/api/frase">
```

Para producao, troque o `content` pela URL publicada no Railway.

## Deploy do backend no Railway

Use a pasta `demo/` como projeto Java Maven.

- Build command: `./mvnw test`
- Start command: `./mvnw spring-boot:run`
- Variavel opcional: `app.cors.allowed-origins=https://seu-frontend.vercel.app`

O Railway vai injetar `PORT`, e o app ja esta preparado para isso.

## Deploy do frontend na Vercel

Publique a pasta `front/` como site estatico.

Antes de publicar, atualize a meta tag `api-url` em `front/index.html` com a URL final do backend no Railway.
