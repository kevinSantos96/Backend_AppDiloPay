## Principales endpoints:
# obtener ordern por referencia method GET
http://localhost:3030/api/v1/ordenes/1

# obtener todas las ordenes method GET
http://localhost:3030/api/v1/ordenes

# actualizar Orden method POST
http://localhost:3030/api/v1/actualizarOrden/1
body:
{
  "estado":"PAGADA"
}

# crear Nueva Orden method POST
http://localhost:3030/api/v1/nuevaOrden
body: 
{
  "monto":12500.40,
  "moneda": "HNL",
  "destinatario":"kevin santos",
  "descripcion":"Hola Mundo!",
  "estado":"PENDIENTE"
}

# validar version de la app method POST
http://localhost:3030/api/v1/app_config
body:
{
  "version":"1.1.0"
}
