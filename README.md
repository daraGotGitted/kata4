# Kata 4 - Creación de un servicio web con Javalin

## Objetivo de la entrega
El objetivo de esta kata consiste en la creación de un servidor con Javalin.

## Cómo compilar y ejecutar
Compilar y ejecutar desde entorno Idea Intellij.

## Dependencias y versión de JDK
JDK Version 27

io.javalin 7.3.0<br>
org.slf4j 2.0.20<br>
com.google.code.gson 2.15.0<br>

## Estructura de la entrega y clases principales
```
├── pom.xml
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── Main.java
│   │   │   └── ulpgc
│   │   │       └── software
│   │   │           ├── Book.java
│   │   │           ├── BookManager.java
│   │   │           └── BookServer.java
│   │   └── resources
│   └── test
│       └── java
└── target
    ├── classes
    │   ├── Main.class
    │   └── ulpgc
    │       └── software
    │           ├── Book.class
    │           ├── BookManager.class
    │           └── BookServer.class
    └── generated-sources
        └── annotations
```

## Enlace al vídeo explicativo de máximo 7 minutos
## Descripción breve de cómo se repitió la kata
Rep-1: Se implementa soporte para autores<br>
Rep-2: Se implementa método y endpoint para listar libros por autor<br>
Rep-3: Se mejora la estructura general del servidor<br>

## Evidencias de verificación o pruebas realizadas
Resultados de pruebas

`curl 'http://localhost:7070/book?id=0'`
```
{
  "id": 0,
  "title": "La vida desnuda",
  "author": "Monica Carrillo"
}
```

`curl 'http://localhost:7070/author/Monica%20Carrillo'`
```
[
  {
    "id": 0,
    "title": "La vida desnuda",
    "author": "Monica Carrillo"
  }
]
```

`curl 'http://localhost:7070/book?id=999'`
```
Couldn't find book
```

`curl 'http://localhost:7070/author/sdadsd'`
```
No books found for author
```
