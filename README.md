<div align="center">

# 💸 Gestão de Despesas API — Spring Boot

API REST desenvolvida com **Java 17+** e **Spring Boot** para demonstrar, na prática, separação em camadas, paginação, cache com `@Cacheable`, medição real de performance e tratamento consistente de erros.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?style=for-the-badge)
![H2 Database](https://img.shields.io/badge/H2-In--Memory-06B6D4?style=for-the-badge)
![Cache](https://img.shields.io/badge/Spring%20Cache-%40Cacheable-4F46E5?style=for-the-badge)

</div>

---

## 🎯 Objetivo Pedagógico

Mostrar como um CRUD simples pode evoluir para um serviço mais próximo de produção, cobrindo:

- **Design limpo:** organização em camadas (`Controller`, `UseCase`, `Repository`), filtros e tratamento de erros.
- **Performance e escala:** paginação com `Pageable` / `@PageableDefault` e cache por chave composta.
- **Observabilidade básica:** medição de tempo de execução com `StopWatch` e `System.currentTimeMillis()`.

---

## 🏗️ Arquitetura

```text
HTTP Request
   │
   ▼
Controller (validações, filtros, @PageableDefault)
   │
   ▼
UseCase (regras de negócio, @Cacheable, StopWatch)
   │
   ▼
Repository (Spring Data JPA)
   │
   ▼
H2 Database (5.000 registros gerados via CommandLineRunner)
