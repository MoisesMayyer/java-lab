# Contribuindo

Contribuições são bem-vindas, especialmente propostas de exercícios relacionados
à matemática, à física e à ciência da computação.

## Antes de contribuir

Verifique se a proposta:

- Está relacionada ao objetivo do repositório;
- Pratica os conteúdos indicados no [`roadmap.md`](roadmap.md);
- Não duplica um exercício existente;
- Possui dificuldade e escopo compatíveis com a etapa correspondente;
- Não exige bibliotecas ou configurações externas sem necessidade.

## Como propor um exercício

Abra uma issue ou pull request descrevendo a proposta. Novos exercícios devem
ser adicionados dentro da pasta temática correspondente em
`src/exercicios`.

Utilize a seguinte estrutura de diretórios:

```text
src/exercicios/
└── 01-fundamentals/
    └── ex11_nome-do-exercicio/
        └── enunciado.md
```

O nome da pasta deve seguir o padrão:

```text
exNN_nome-do-exercicio
```

Use o próximo número disponível na etapa e escreva o nome em `snake_case`.

## Padrão do enunciado

O arquivo `enunciado.md` deve seguir este modelo:

```markdown
# Exercício NN: Título do exercício

## Enunciado

Descreva de forma clara o problema que deverá ser resolvido.
Informe os dados de entrada, o processamento esperado e o resultado.

## Exemplo

**Entrada:** descrição ou valor de entrada
**Saída:** resultado esperado

## Conceitos

- Conceito Java praticado
- Conceito matemático, físico ou computacional relacionado
- Outro conceito relevante
```

O exercício deve informar claramente:

- O assunto ou etapa do `roadmap` praticado;
- O problema a ser resolvido;
- Os dados de entrada e a saída esperada;
- Os conceitos envolvidos;
- Um exemplo de entrada e saída, quando isso ajudar na compreensão.

## Pull requests

Na descrição do pull request, informe:

- O que foi adicionado ou alterado;
- A etapa do `roadmap` relacionada;
- O assunto praticado;
- Se o enunciado foi revisado para seguir este padrão.

Mantenha o escopo pequeno e não altere arquivos Java, configurações ou a
estrutura existente sem necessidade.

As contribuições devem adicionar ou melhorar os enunciados. Soluções em Java
não são obrigatórias e não devem ser incluídas sem necessidade, pois o objetivo
do repositório é permitir a resolução individual dos exercícios.
