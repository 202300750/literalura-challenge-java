Literalura - Challenge Java
Descripción
Literalura es una aplicación en Java con Spring Boot que permite buscar, registrar y listar libros y autores usando datos de la API de Gutendex. Incluye funcionalidades para filtrar libros por idioma, consultar autores vivos en un año específico y evitar registros duplicados en la base de datos.
________________________________________
Tecnologías utilizadas
•	Java 17+
•	Spring Boot 4 / Spring Data JPA
•	Hibernate / JPA
•	H2 Database (o MySQL/PostgreSQL según configuración)
•	Gutendex API para datos de libros
•	Maven para gestión de dependencias
________________________________________
Funcionalidades
1.	Buscar libro por título usando la API de Gutendex.
2.	Registrar libros y autores en la base de datos evitando duplicados.
3.	Listar todos los libros registrados.
4.	Filtrar libros por idioma y mostrar la cantidad de libros por idioma.
5.	Listar todos los autores registrados.
6.	Consultar autores vivos en un año determinado usando derived queries.
7.	Validación de entradas del usuario para evitar errores.
Notas
•	La aplicación utiliza Streams de Java y derived queries de Spring Data JPA para filtrar y consultar datos.
•	La base de datos puede ser H2 para pruebas locales o cualquier otra compatible con Spring Boot.
•	El proyecto es una práctica para reforzar conceptos de Java, Spring Boot, JPA y consumo de APIs.
