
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

---Primero ejecute usuarios,luego ejecute productos, luego pedido 
y por ultimo envios y pagos.

--Abrir laragon y conectarse a mysql,luego crear las siguientes tablas, usuario, producto,pedido,envios y pagos.

--- conectarse a esta direccion desde el postman para hacer el login
http://localhost:8081/auth/login
 
poner el postman en modo POST en body con Json y ingresar lo siguiente

{
  "username": "admin",
  "password": "1234"
}
 en el body json debe dar el token que ese tiene que copiar y pegar,
ir a la pestaña de autorizacion  , seleccionar el Bearer Token y pegar
asegurar que hizo la conexion y luego ingresar a la url de usuarios.

http://localhost:8081/api/v1/usuarios

poner el postman en post y crear usuario
    {
        "id": 1,
        "nombre": "Patroclo",
        "correo": "holasoypatroclo@correo.cl",
        "password": "MiPasswordSeguro123",
        "tipoDeUsuario": "ROLE_USER"

    }

Luego podemos proceder a hacer el producto , ingrese a esta url  
http://localhost:8082/api/productos
poner el postman en post y crear el producto

{
  "nombre": "Monitor Gamer 24 pulgadas",
  "precio": 185000,
  "descripcion": "Monitor LED Full HD 144Hz con FreeSync",
  "categoria": "Computación"
}

luego debemos generar el pedido , para eso ingresamos esta url en postman
http://localhost:8083/api/v1/pedidos

poner el postman en post y crear pedido 



{
        "id": 1,
        "productoId": 1,
        "nombreProducto": "Teclado Mecánico RGB",
        "usuarioId": 1
    }


luego en envios podemos ver el estado de un pedido , usando el siguiente url
http://localhost:8085/api/v1/envios haciendo un get 

















