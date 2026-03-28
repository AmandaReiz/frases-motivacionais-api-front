# Gerador de Frases Motivacionais

Projeto com frontend estatico e backend Java Spring Boot.

## Preview

![Preview do projeto](./print.png)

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

## Preview

![Preview do projeto](./print.png)
