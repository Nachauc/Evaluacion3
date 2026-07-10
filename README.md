
**Descripcion Proyecto**

El proyecto trata sobre una tienda de videojuegos de compra online, que estará enfocada a un público juvenil - adulto ,
 dónde el propósito es brindar el mejor servicio para compras relacionadas al mundo del entretenimiento gamer ,
 con precios justos y una gran variedad.

Este proyecto busca que el usuario pueda iniciar sesion , crear productos, actualizar, eliminar,y listar, crear pedidos, listar pedidos, poder realizar un pago y terminar con un envio 
de los productos.


**Nombre Integrantes**
--Marcelo Dervis.
--Tomas Huiriqueo.
--Maria Ignacia Urrutia.

**Funcionalidades Implementadas**

Impletamos endpoints Restful, validacion de datos y reglas de negocio ,manejo global de excepciones, dependencias,JPA,DTO,JWT,spring security,CRUD,APIs externas y CRS.


** Pasos a seguir**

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

{
  "nombre": "Monitor Gamer 24 pulgadas",
  "precio": 185000,
  "descripcion": "Monitor LED Full HD 144Hz con FreeSync",
  "categoria": "Computación"
}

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

















