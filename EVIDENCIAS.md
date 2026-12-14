# Evidencias de Ejecución - BiblioExpress (Programación III)

## 1. Consultar Materiales Disponibles (`GET /api/materiales/disponibles`)

Lista de libros y revistas precargados en memoria mediante `HashMap` y devueltos a través de `MaterialResponseDTO`.
![Disponibles](capturas/01-disponibles.jpg)

## 2. Registrar Préstamo (`POST /api/prestamos/prestar`)

Préstamo del material `LIB-001` (_Clean Code_) al socio `2` (María Gómez - Socio Premium).
![Prestar](capturas/02-prestar.jpg)

## 3. Registrar Devolución con Estrategia de Multa y Beneficio (`POST /api/prestamos/devolver`)

Devolución con 4 días de atraso aplicando la estrategia `FIN_DE_SEMANA` ($600 base) y el descuento del 50% correspondiente a `SocioPremium` ($300 final).
![Devolver](capturas/03-devolver.jpg)

## 4. Depurar DNIs Duplicados en Una Pasada (`POST /api/socios/depurar-duplicados`)

Limpieza de duplicados utilizando `HashSet` (de 5 DNIs recibidos a 3 DNIs únicos).
![Depurar DNIs](capturas/04-duplicados.jpg)

## 5. Manejo Global de Excepciones (`404 Not Found`)

Respuesta JSON controlada por `GlobalExceptionHandler` ante un código de material inexistente (`LIB-999`).
![Error 404](capturas/05-error404.jpg)
