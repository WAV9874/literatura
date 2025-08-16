# LiterAlura (Spring Boot + JPA + PostgreSQL)

App de consola que consulta la API **Gutendex**, guarda **libros** y **autores** en PostgreSQL y permite consultas por menú.

## Requisitos
- Java 17+ (ejecutado con JDK 24)
- Maven Wrapper (`mvnw` / `mvnw.cmd`)
- PostgreSQL 16+

## Configuración
`src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=alura1
spring.datasource.password=alura123
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Windows
.\mvnw spring-boot:run

1) Buscar libro por título y guardar (toma el primero)
2) Listar TODOS los libros
3) Listar AUTORES
4) Listar autores VIVOS en un año
5) Listar libros por IDIOMA
6) Cantidad de libros por idioma
7) Top 10 por descargas
0) Salir

com.alura.literatura
 ├─ cli/AppRunner.java
 ├─ domain/{Author,Book}.java
 ├─ dto/{GutendexAuthorDto,GutendexBookDto,GutendexResponse}.java
 ├─ http/GutendexClient.java
 ├─ repository/{AuthorRepository,BookRepository}.java
 ├─ service/LibraryService.java
 └─ LiteraturaApplication.java

