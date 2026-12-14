# library-api

REST API бібліотеки (Spring Boot 4, Java 17/21). Практична робота 6, варіант 1, Олег Бондаренко.

## Ендпоінти

| Метод | Шлях | Опис |
|---|---|---|
| GET | /api/info | сервіс, автор, версія Java |
| GET | /api/books | список книг |
| GET | /api/books/{id} | одна книга |
| POST | /api/books | додати книгу (JSON: title, author, year, available) |
| POST | /api/books/{id}/borrow | видати книгу |
| POST | /api/books/{id}/return | повернути книгу |
| DELETE | /api/books/{id} | видалити книгу |
| GET | /actuator/health | стан застосунку |

## Локальна збірка

```bash
./gradlew build -PjavaVersion=21
docker build --build-arg JAVA_VERSION=21 -t library-api:local .
docker run --rm -p 8080:8080 library-api:local
```

## CI/CD

- `.github/workflows/build.yml`: Gradle build і тести для Java 17 та 21; JAR-артефакти та source-info лише для push.
- `.github/workflows/docker-latest.yml`: після успішного Build у main публікує `java-XX-latest` і `java-XX-sha-<SHA>` у GHCR.
- `.github/workflows/docker-release.yml`: після Build для тега `vX.Y.Z` публікує `X.Y.Z-java-XX`.
- Pull Request проходить лише Build і тести, без публікації артефактів і образів.

Образи: `ghcr.io/<owner>/library-api`.
