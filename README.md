
– (IMPORTANTE PRIMERO ESTO) Crear base de datos local MySQL Laragon:
– BASE DE DATOS NECESARIAS

-- USUARIOS
CREATE DATABASE db_usuarios_dev;
CREATE DATABASE db_usuarios_test;

-- PRODUCTOS
CREATE DATABASE db_productos_dev;
CREATE DATABASE db_productos_test;

-- PEDIDOS
CREATE DATABASE db_pedidos_dev;
CREATE DATABASE db_pedidos_test;

-- PAGOS
CREATE DATABASE db_pagos_dev;
CREATE DATABASE db_pagos_test;

– ENVIO
CREATE DATABASE db_envios_dev;
CREATE DATABASE db_envios_test;

-- PUNTOS
CREATE DATABASE db_puntos_dev;
CREATE DATABASE db_puntos_test;

-- RECLAMOS
CREATE DATABASE db_reclamos_dev;
CREATE DATABASE db_reclamos_test;

– RESENAS
CREATE DATABASE db_resenas_dev;
CREATE DATABASE db_resenas_test;

-- WISHLIST
CREATE DATABASE db_wishlist_dev;
CREATE DATABASE db_wishlist_test;

-- INVENTARIO
CREATE DATABASE db_inventario_dev;
CREATE DATABASE db_inventario_test;

Descripción del proyecto
GameStore es una plataforma de comercio electrónico orientada a un publico juvenil-adulto interesado en videojuegos, cuyo objetivo es ofrecer una experiencia de compra completa: gestión de usuarios, catálogo de productos, generación de pedidos, procesamiento de pagos, seguimiento de envios, sistema de puntos de fidelización, gestión de reclamos, reseñas de productos y lista de deseos (wishlist).
El sistema fue desarrollado bajo una arquitectura de microservicios independientes, cada uno con su propia base de datos y responsabilidad acotada dentro del dominio del negocio, comunicados entre sí mediante llamadas REST y centralizados a través de un API Gateway.
Integrantes:
-Marcelo Dervis
-Tomas Huiriqueo
-Maria Ignacia Urrutia














-- Primero ejecute usuarios,luego ejecute productos, luego pedido 
y por ultimo los demas microservicios en el siguiente orden: pagos, envios, puntos, reclamos, resenas, wishlist, inventario, apigateaway, eureka.

-- Abrir laragon y conectarse a mysql,luego crear las siguientes tablas en el QUERY:
CREATE DATABASE db_usuarios_dev;
CREATE DATABASE db_usuarios_test;
CREATE DATABASE db_productos_dev;
CREATE DATABASE db_productos_test;
CREATE DATABASE db_pedidos_dev;
CREATE DATABASE db_pedidos_test;
CREATE DATABASE db_pagos_dev;
CREATE DATABASE db_pagos_test;
CREATE DATABASE db_envios_dev;
CREATE DATABASE db_envios_test;
CREATE DATABASE db_puntos_dev;
CREATE DATABASE db_puntos_test;
CREATE DATABASE db_reclamos_dev;
CREATE DATABASE db_reclamos_test;
CREATE DATABASE db_resenas_dev;
CREATE DATABASE db_resenas_test;
CREATE DATABASE db_wishlist_dev;
CREATE DATABASE db_wishlist_test;
CREATE DATABASE db_inventario_dev;
CREATE DATABASE db_inventario_test; 

-- Crear nuestro usuario desde el postman con la siguiente direccion:
http://localhost:8080/api/v1/usuarios

-- y la siguiente estructura en el body con json: 
-- Vamos a crear a Patroclo como ejemplo
{   
    "nombre": "Patroclo",
    "correo": "holasoypatroclo@correo.cl",
    "tipoDeUsuario": "ROLE_USER",
    "password": "MiPasswordSeguro123"
}
-- Una vez confirmada la creacion de usuario mediante el 201 OK
-- Vamos a conectarnos a esta direccion desde el postman para hacer el login: 
http://localhost:8080/auth/login
-- y poner el postman en modo POST en body con json y ingresar lo siguiente
{
  "correo": "holasoypatroclo@correo.cl",
  "password": "MiPasswordSeguro123"
}

-- En el body json debe dar el token que ese tiene que copiar y pegar,
-- ir a la pestaña de autorizacion  , seleccionar el Bearer Token y pegar
-- asegurar que hizo la conexion y luego ingresar a la url de usuarios.

-- Luego podemos proceder a hacer el producto , ingrese a esta url  
http://localhost:8080/api/v1/productos
-- poner el postman en post y crear el producto
>>>>>>> 16aeccd6226dc78acb0c0b410d8fa4e38fabdf62

Lista de microservicios implementados
Microservicio
Puerto
Descripción
eureka-server
8761
Servidor de registro y descubrimiento de servicios
api-gateway
8080
Punto de entrada único, enrutamiento y validación JWT
usuarios
8081
Registro, autenticación y gestión de usuarios
productos
8082
Catalogo de productos de la tienda
pedidos
8083
Creacion y gestion de pedidos de compra
pagos
8084
Procesamiento de pagos asociados a pedidos
envio
8085
Seguimiento y estado de envíos
puntos
8086
Sistema de puntos de fidelizacion por usuario
reclamos
8087
Gestión de reclamos asociados a pedidos
resenas
8088
Reseñas y calificaciones de productos
wishlist
8089
Lista de deseos por usuario
inventario
8090
Control de stock de productos



Creando un nuevo usuario
Antes de acceder  cualquier microservicio necesitamos crear un usuario a través de POSTMAN haciendo un POST en la siguiente dirección  http://localhost:8080/api/v1/usuarios y en body escribiremos el siguiente json:

{  
"nombre": "Patroclo",
"correo": "holasoypatroclo@correo.cl",
"tipoDeUsuario": "ROLE_USER",
"password": "MiPasswordSeguro123"
}

<<<<<<< HEAD
Los datos del usuario Patroclo pueden ser los que tu quieras, este es solo un ejemplo.
Una vez hecho el post deberíamos recibir el siguiente mensaje por parte de POSTMAN además de un 200 OK:
{
"id": 22,
"nombre": "Patroclo",
"correo": "holasoypatroclo@correo.cl",
"password": "$2a$10$SrnJhw5L.k8xoYo7MrZtIuDlyClZgpAyOXKax6WRj3JrELGvMYICi",
"tipoDeUsuario": "ROLE_USER"
}
Iniciando sesión
Ahora con nuestro nuevo usuario creado vamos a ir al siguiente enlace desde POSTMAN: http://localhost:8080/auth/login
Vamos a hacer un POST con el siguiente json en el body:
{
"correo": "holasoypatroclo@correo.cl",
"password": "MiPasswordSeguro123"
}

Deberíamos recibir el siguiente mensaje donde se nos entregue un Bearer Token, además de un 200 OK:
{
"token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJob2xhc295cGF0cm9jbG9AY29ycmVvLmNsIiwicm9sIjoiUk9MRV9VU0VSIiwiaWF0IjoxNzgzNzIwNDExLCJleHAiOjE3ODM4MDY4MTF9._3x8MeykRh2Zh9uFT8mPPGcCO6P6_42xpOc9_JD-DOQ",
"tipo": "Bearer"
}
(Este es un ejemplo por lo cual no servirá)
Debemos copiar el Bear Token y en la sección de Authorization de Postman, tenemos que elegir el Auth Type como Bearer Token y pegar el token entregado por POSTMAN.
Este token nos permitirá validar nuestras credenciales de usuario y con esto podremos acceder a los siguientes microservicios a través de Api Gateway.



Rutas principales del API Gateway
Todas las solicitudes hacia los microservicios de negocio deben realizarse a través del API Gateway (http://localhost:8080), el cual valida el token JWT mediante POSTMAN y enruta la solicitud al servicio correspondiente.
Ruta:				Servicio destino:
/auth/**			usuarios (login y emisión de token)
/api/v1/usuarios/**		usuarios
/api/v1/productos/**		productos
/api/v1/pedidos/**		pedidos
/api/v1/pagos/**		pagos
/api/v1/envios/**		envio
/api/v1/puntos/**		puntos
/api/v1/reclamos/**		reclamos
/api/v1/resenas/**		resenas
/api/v1/wishlists/**		wishlist
/api/v1/inventario/** 		inventario
























Enlaces a la documentación Swagger:
URL Swagger (local)                                                             	Microservicio
http://localhost:8082/doc/swagger-ui/index.html	productos
http://localhost:8083/doc/swagger-ui/index.html	pedidos
http://localhost:8084/doc/swagger-ui/index.html	pagos
http://localhost:8085/doc/swagger-ui/index.html	envio
http://localhost:8086/doc/swagger-ui/index.html	puntos
http://localhost:8087/doc/swagger-ui/index.html	reclamos
http://localhost:8088/doc/swagger-ui/index.html	resenas
http://localhost:8089/doc/swagger-ui/index.html	wishlist
http://localhost:8090/doc/swagger-ui/index.html	inventario




Comandos para levantar docker
primero se busca la carpeta del archivo
y desde ahi se ejecuta en el powershell

mvn clean package -DskipTests (los comprime)

docker compose up --build(lo buildea y lo levanta)

docker compose ps (para ver el estado)



luego debemos generar el pedido , para eso ingresamos esta url en postman
http://localhost:8080/api/v1/pedidos

poner el postman en post y crear pedido 

{
        "productoId": 1,
        "nombreProducto": "Teclado Mecánico RGB",
        "usuarioId": 1
]


Debido a que usamos SWAGGER vamos a usar los siguientes enlaces para facilitar el GET POST PUT y DELETE
los microservicios en orden seria

URL Swagger (local)                                Microservicio
http://localhost:8082/doc/swagger-ui/index.html    productos
http://localhost:8083/doc/swagger-ui/index.html    pedidos
http://localhost:8084/doc/swagger-ui/index.html    pagos
http://localhost:8085/doc/swagger-ui/index.html    envio
http://localhost:8086/doc/swagger-ui/index.html    puntos
http://localhost:8087/doc/swagger-ui/index.html    reclamos
http://localhost:8088/doc/swagger-ui/index.html    resenas
http://localhost:8089/doc/swagger-ui/index.html    wishlist
http://localhost:8090/doc/swagger-ui/index.html    inventario
>>>>>>> 16aeccd6226dc78acb0c0b410d8fa4e38fabdf62

















