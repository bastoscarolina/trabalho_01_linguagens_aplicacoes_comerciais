## Testes e Evidências 
 - GET /chamados
![Lista todos os chamados](image-13.png)
```
https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados
```

```
[
  {
    "id": 1,
    "titulo": "Esqueci minha senha",
    "solicitante": "Adriana Lima",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Mouse não funciona",
    "solicitante": "Camila Santana",
    "setor": "Financeiro",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 4,
    "titulo": "Computador não liga",
    "solicitante": "Evandro Mesquita",
    "setor": "RH",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Computador não conecta com wifi",
    "solicitante": "Fernanda Gentil",
    "setor": "Redação",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 6,
    "titulo": "Recuperar senha",
    "solicitante": "Gustavo Kirten",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 7,
    "titulo": "Teclado não funciona",
    "solicitante": "Humberto Leão",
    "setor": "Operações",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Substituição cartão de acesso",
    "solicitante": "Iana Marques",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 9,
    "titulo": "Projetor não liga",
    "solicitante": "Julia Lins",
    "setor": "Marketing",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 10,
    "titulo": "Substituição carregador do computador",
    "solicitante": "Livia Magnavita",
    "setor": "Redação",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  }
]
```
 - GET /chamados/{id}
 ![Busca por ID existente](image-14.png)
 ```
https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/10
 ```
 ```
 {
  "id": 10,
  "titulo": "Substituição carregador do computador",
  "solicitante": "Livia Magnavita",
  "setor": "Redação",
  "prioridade": "BAIXA",
  "status": "ABERTO"
}
 ```
 
 - GET /chamados/setor?nome=financeiro
 ![Busca por nome do setor minúsculo](image-15.png)
  ```
 https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/setor?nome=financeiro
 ```
 ```
 [
  {
    "id": 2,
    "titulo": "Mouse não funciona",
    "solicitante": "Camila Santana",
    "setor": "Financeiro",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 6,
    "titulo": "Recuperar senha",
    "solicitante": "Gustavo Kirten",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  }
]
 ```
 - GET /chamados/prioridade?nivel=alta
 ![Busca por nível de prioridade](image-16.png)
  ```
 https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/prioridade?nivel=alta
 ```
 ```
 [
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 4,
    "titulo": "Computador não liga",
    "solicitante": "Evandro Mesquita",
    "setor": "RH",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Substituição cartão de acesso",
    "solicitante": "Iana Marques",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  }
]
 ```
 - GET /chamados/busca?texto=impressora
 ![Busca por parte do texto do título](image-17.png)
  ```
 https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/busca?texto=impressora
 ```
 ```
 [
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  }
]
 ```
 - GET /chamados/criticos
 ![Busca chamados críticos](image-18.png)
  ```
  https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/criticos
 ```
 ```
 [
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 8,
    "titulo": "Substituição cartão de acesso",
    "solicitante": "Iana Marques",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  }
]
 ```
 - GET /chamados/resumo
 ![Resume chamados](image-19.png)
  ```
 https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/resumo
 ```
 ```
 {
  "ABERTOS": 4,
  "EM_ANDAMENTO": 3,
  "RESOLVIDOS": 3,
  "TOTAL": 10
}
 ```
 - POST /chamados
 ```
  curl -i -X POST localhost:8080/chamados   -H "Content-Type: application/json"   -d '{"titulo":"Monitor não liga","solicitante":"Marina Sena","setor":"RH","prioridade":"MEDIA"}'
 ```
 ![Novo resumo](image-20.png)
  ```
  https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados/resumo
 ```
 ```
 {
  "ABERTOS": 5,
  "EM_ANDAMENTO": 3,
  "RESOLVIDOS": 3,
  "TOTAL": 11
}
 ```
 ![Retorna todos chamados](image-21.png)
  ```
  https://ideal-disco-v7gvp56wx5qc6p6v-8080.app.github.dev/chamados
 ```
 ```
 [
  {
    "id": 1,
    "titulo": "Esqueci minha senha",
    "solicitante": "Adriana Lima",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Mouse não funciona",
    "solicitante": "Camila Santana",
    "setor": "Financeiro",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 4,
    "titulo": "Computador não liga",
    "solicitante": "Evandro Mesquita",
    "setor": "RH",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Computador não conecta com wifi",
    "solicitante": "Fernanda Gentil",
    "setor": "Redação",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 6,
    "titulo": "Recuperar senha",
    "solicitante": "Gustavo Kirten",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 7,
    "titulo": "Teclado não funciona",
    "solicitante": "Humberto Leão",
    "setor": "Operações",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Substituição cartão de acesso",
    "solicitante": "Iana Marques",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 9,
    "titulo": "Projetor não liga",
    "solicitante": "Julia Lins",
    "setor": "Marketing",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 10,
    "titulo": "Substituição carregador do computador",
    "solicitante": "Livia Magnavita",
    "setor": "Redação",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 11,
    "titulo": "Monitor não liga",
    "solicitante": "Marina Sena",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  }
]
 ```
PUT /chamados/id

![Todos os chamados antes do put](image-22.png)
```
curl -i -X PUT http://localhost:8080/chamados/12 \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Monitor piscando","solicitante":"Marcos Souza","setor":"Financeiro","prioridade":"MEDIA","status":"EM_ANDAMENTO"}'
```
![Todos os chamados depois do put](image-23.png)
```
[
  {
    "id": 1,
    "titulo": "Esqueci minha senha",
    "solicitante": "Adriana Lima",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Mouse não funciona",
    "solicitante": "Camila Santana",
    "setor": "Financeiro",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 4,
    "titulo": "Computador não liga",
    "solicitante": "Evandro Mesquita",
    "setor": "RH",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Computador não conecta com wifi",
    "solicitante": "Fernanda Gentil",
    "setor": "Redação",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 6,
    "titulo": "Recuperar senha",
    "solicitante": "Gustavo Kirten",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 7,
    "titulo": "Teclado não funciona",
    "solicitante": "Humberto Leão",
    "setor": "Operações",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Substituição cartão de acesso",
    "solicitante": "Iana Marques",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 9,
    "titulo": "Projetor não liga",
    "solicitante": "Julia Lins",
    "setor": "Marketing",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 10,
    "titulo": "Substituição carregador do computador",
    "solicitante": "Livia Magnavita",
    "setor": "Redação",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 11,
    "titulo": "Monitor não liga",
    "solicitante": "Marina Sena",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 12,
    "titulo": "Monitor piscando",
    "solicitante": "Marcos Souza",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  }
]
```

Persistência de dados
Antes
![Resumo](image-24.png)

```
{
  "ABERTOS": 5,
  "EM_ANDAMENTO": 4,
  "RESOLVIDOS": 3,
  "TOTAL": 12
}
```
![Derruba aplicação](image-26.png)
![Religa aplicação](image-27.png)

DELETE /chamados/id
![Lista chamados antes](image-28.png)
![Deleta chamado 6](image-29.png)
![Lista chamados depois](image-30.png)

```
[
  {
    "id": 1,
    "titulo": "Esqueci minha senha",
    "solicitante": "Adriana Lima",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 2,
    "titulo": "Mouse não funciona",
    "solicitante": "Camila Santana",
    "setor": "Financeiro",
    "prioridade": "BAIXA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 3,
    "titulo": "Impressora não conecta",
    "solicitante": "Danilo Mesquita",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "ABERTO"
  },
  {
    "id": 4,
    "titulo": "Computador não liga",
    "solicitante": "Evandro Mesquita",
    "setor": "RH",
    "prioridade": "ALTA",
    "status": "RESOLVIDO"
  },
  {
    "id": 5,
    "titulo": "Computador não conecta com wifi",
    "solicitante": "Fernanda Gentil",
    "setor": "Redação",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 7,
    "titulo": "Teclado não funciona",
    "solicitante": "Humberto Leão",
    "setor": "Operações",
    "prioridade": "BAIXA",
    "status": "RESOLVIDO"
  },
  {
    "id": 8,
    "titulo": "Substituição cartão de acesso",
    "solicitante": "Iana Marques",
    "setor": "Marketing",
    "prioridade": "ALTA",
    "status": "EM_ANDAMENTO"
  },
  {
    "id": 9,
    "titulo": "Projetor não liga",
    "solicitante": "Julia Lins",
    "setor": "Marketing",
    "prioridade": "MEDIA",
    "status": "RESOLVIDO"
  },
  {
    "id": 10,
    "titulo": "Substituição carregador do computador",
    "solicitante": "Livia Magnavita",
    "setor": "Redação",
    "prioridade": "BAIXA",
    "status": "ABERTO"
  },
  {
    "id": 11,
    "titulo": "Monitor não liga",
    "solicitante": "Marina Sena",
    "setor": "RH",
    "prioridade": "MEDIA",
    "status": "ABERTO"
  },
  {
    "id": 12,
    "titulo": "Monitor piscando",
    "solicitante": "Marcos Souza",
    "setor": "Financeiro",
    "prioridade": "MEDIA",
    "status": "EM_ANDAMENTO"
  }
]
```

## Análise Técnica 
- Quais alterações foram realizadas em relação ao Trabalho 01.
As alterações feitas foram :salvamento em banco em vez de memória, a alteração de Chamado de record para classe, separação de responsabilidades entre repository, controller e dto e criação dos métodos put e delete.

- Como o Spring Data JPA e o Repository substituíram o armazenamento em memória.
O JPA permite mapear um determinada classe para uma tabela num banco de dados externo à aplicação e o repository permite manipular os dados do banco com comandos pré definidos

- Como funciona a persistência dos chamados no PostgreSQL.
O PostgresSQL é um banco relacional onde ficará armazenado os dados de um determinado chamado. A persistência se dá pois esse armazenamento não é em memória da aplicação.

- Qual é a diferença entre entidade JPA e DTO.
O DTO é o contrato de como o chamado será enviado pela aplicação e como é esperado a resposta. Ja a entidade JPA representa os dados a serem persistidos e anotações que indicam como esses dados serão armazenados no banco.

- Como funcionam as operações de atualização e exclusão.
As operações funcionam primeiramente buscando um determinado chamado pelo seu ID e se encontrado permite que o registro possa ser modificado, mantendo os requisitos funcionais estabelecidos no DTO, ou excluindo da base.

- Como configurar e executar a aplicação e o banco de dados.
primeiro é necessário subir o banco de dados docker start chamados-db, em seguida é subida a aplicação ./mvnw spring-boot:run e a partir dai a aplicação fica disponível para ser utilizada.


