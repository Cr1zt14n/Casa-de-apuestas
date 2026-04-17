## Ejemplos de ejecución en consola

### Menú principal

Al iniciar el programa, se muestra el menú con las opciones disponibles.

```
=== CASA DE APUESTAS ===
1. Registrar jugador
2. Registrar evento
3. Crear apuesta
4. Listar tickets
5. Mostrar saldo de jugador
0. Salir
Opcion:
```

---

### Registro de jugador

Se ingresa la información básica del jugador.

```
Opcion: 1
Nombre: Juan Perez
ID: J1
Saldo inicial: 50000
Jugador registrado
```

---

### Registro de evento

Se registran los datos del evento con sus cuotas.

```
Opcion: 2
Codigo: E1
Descripcion: Real Madrid vs Barcelona
Cuota local: 1.8
Cuota empate: 2.5
Cuota visitante: 2.0
Evento registrado
```

---

### Creación de apuesta simple

El usuario selecciona una sola opción de un evento.

```
Opcion: 3
ID jugador: J1
Monto apuesta: 10000
1. Apuesta simple
2. Apuesta multiple
1
Codigo evento: E1
1. Local 2. Empate 3. Visitante
1
Ganancia posible: 18000.0
Apuesta creada
```

---

### Creación de apuesta múltiple

Se agregan varias líneas de apuesta.

```
Opcion: 3
ID jugador: J1
Monto apuesta: 5000
1. Apuesta simple
2. Apuesta multiple
2
Cuantas lineas: 2
Codigo evento: E1
1. Local 2. Empate 3. Visitante
1
Codigo evento: E1
1. Local 2. Empate 3. Visitante
3
Ganancia posible: 18000.0
Apuesta creada
```

---

### Listado de tickets

Se muestran las apuestas registradas.

```
Opcion: 4
Ticket: T1 Jugador: Juan Perez
Ticket: T2 Jugador: Juan Perez
```

---

### Validación de saldo

El sistema impide apuestas si el saldo no es suficiente.

```
Opcion: 3
ID jugador: J1
Monto apuesta: 100000
Saldo insuficiente
```

---

### Consulta de saldo (función adicional)

```
Opcion: 5
ID jugador: J1
Saldo: 35000.0
```

---

### Salida del programa

```
Opcion: 0
```
