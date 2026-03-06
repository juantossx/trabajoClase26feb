Requerimientos
R1 - Crear cuenta con saldo $0
Entradas:
- Monto con el que se va a abrir la cuenta

Proceso:
1. Registrar la cuenta con saldo $0

Salida:
1. Mensaje que confirme la creación de la cuenta


R2 - Crear cuenta con saldo mayor a $0
Entradas:
- Monto con el que se va a abrir la cuenta

Proceso:
1. Validar que el monto no sea menor o igual a $0
2. Registrar la cuenta con el saldo asignado

Salida:
1. Mensaje que confirme la creación de la cuenta
2. Mensaje que alerte si el monto es menor o igual a $0


R3 - Depositar monto en cuenta
Entradas:
- Monto a depositar

Proceso:
1. Validar que el monto sea mayor a $0
2. Adicionar el monto al saldo y actualizar saldo

Salida:
1. Mensaje de confirmación del depósito con el saldo actual
2. Mensaje de alerta si el monto es menor o igual a $0


R4 - Retirar monto en cuenta
Entradas:
- Monto a retirar

Proceso:
1. Validar que el monto sea mayor a $0
2. Descontar el monto al saldo y actualizar saldo
3. Validar que el saldo sea mayor o igual al monto

Salida:
1. Mensaje de confirmación del retiro con el saldo actual
2. Mensaje de alerta si el monto es menor o igual a $0
3. Mensaje de alerta si el saldo es menor al monto


R5 - Ver saldo en cuenta
Entradas:
- Ninguna

Proceso:
1. Mostrar el saldo en cuenta

Salida:
1. Visualizar el saldo actual