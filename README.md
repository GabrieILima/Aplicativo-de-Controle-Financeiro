# Controle Financeiro Familiar

## Sobre o projeto

O Controle Financeiro Familiar é um projeto desenvolvido em Java com o objetivo de aplicar, na prática, conceitos de desenvolvimento de software, programação orientada a objetos e persistência de dados, ao mesmo tempo em que resolve um problema real: o gerenciamento das finanças de uma residência.

Mais do que um simples CRUD, o projeto busca evoluir gradualmente para um sistema completo de controle financeiro, permitindo acompanhar receitas, despesas, metas financeiras, compras parceladas, categorias personalizadas e o patrimônio financeiro da família.

Todo o desenvolvimento está sendo realizado com foco no aprendizado, priorizando boas práticas, modelagem de domínio e arquitetura de software.

---

## Objetivos

Este projeto possui dois objetivos principais:

- Desenvolver um sistema funcional para auxiliar no controle financeiro doméstico.
- Evoluir tecnicamente em Java, construindo uma base sólida em Programação Orientada a Objetos, Banco de Dados, JDBC e, futuramente, frameworks do ecossistema Java.

---

## Funcionalidades planejadas

### Gestão financeira

- Cadastro de receitas
- Cadastro de despesas
- Controle do saldo da família
- Histórico completo de movimentações
- Controle de compras parceladas
- Definição de metas financeiras
- Relatórios e gráficos
- Cadastro de categorias personalizadas
- Controle financeiro por integrante da família

### Categorias

- Cadastro de categorias
- Ativação e desativação de categorias
- Cor personalizada
- Ícone personalizado

### Compras parceladas

- Controle da quantidade de parcelas
- Valor das parcelas
- Parcelas pagas
- Parcelas restantes
- Acompanhamento da evolução da dívida

---

## Arquitetura

O projeto está sendo desenvolvido seguindo uma arquitetura em camadas:

```
View
↓
DAO
↓
Connection
↓
Banco de Dados
```

As regras de negócio permanecem nas classes do modelo, enquanto a camada DAO é responsável exclusivamente pela comunicação com o banco de dados.

---

## Conceitos estudados

Durante o desenvolvimento serão aplicados diversos conceitos, entre eles:

- Programação Orientada a Objetos
- Encapsulamento
- Herança
- Polimorfismo
- Composição
- Tratamento de Exceções
- JDBC
- SQL
- Modelagem de Banco de Dados
- Arquitetura em Camadas
- Padrão DAO
- Boas práticas de desenvolvimento Java

---

## 🛠️ Tecnologias

- Java
- JDBC
- MySQL (planejado)
- Git
- GitHub
- IntelliJ IDEA

---

## Status do projeto

Em desenvolvimento

O projeto está sendo construído de forma incremental. Cada funcionalidade será implementada e refinada ao longo do desenvolvimento, priorizando aprendizado, organização do código e boas práticas.

---

## Objetivo pessoal

Este projeto representa meu processo de evolução como desenvolvedor Java.

A proposta não é apenas construir uma aplicação funcional, mas compreender profundamente cada tecnologia utilizada, desde a modelagem das entidades até a comunicação com o banco de dados e a futura utilização de frameworks do ecossistema Java.

Cada classe, funcionalidade e decisão de arquitetura será implementada buscando aprendizado e evolução contínua.
