# 🚚 Sistema de Vehículos de Reparto

## 📌 Descripción del proyecto

Este proyecto consiste en el desarrollo de un sistema en consola en Java que permite gestionar vehículos de reparto de una empresa de logística.

El sistema permite registrar distintos tipos de vehículos, visualizarlos, controlar su disponibilidad y generar reportes generales.

---

## 🎯 Objetivo del challenger

Aplicar los conceptos fundamentales de la **Programación Orientada a Objetos (POO)** mediante un caso práctico realista.

Se busca reforzar:

* Encapsulación
* Herencia
* Polimorfismo
* Uso de colecciones
* Validación de datos
* Trabajo en equipo

---

## 🧠 Conceptos POO aplicados

### 🔒 Encapsulación

* Todos los atributos son `private`
* Uso de `getters` y `setters`
* Validaciones en los métodos `set`

### 🧬 Herencia

* Clase base: `Vehiculo`
* Clases hijas:

  * `Camion`
  * `Furgon`
  * `MotoReparto`

### 🎭 Polimorfismo

* Método sobrescrito: `mostrarDetalle()`
* Cada tipo de vehículo muestra su información de forma distinta

---

## 🏗️ Clases utilizadas

### 📦 `Vehiculo`

Clase base que contiene:

* patente
* marca
* modelo
* capacidad de carga
* disponibilidad

### 🚛 `Camion`

* Hereda de `Vehiculo`
* Atributo adicional: número de ejes

### 🚐 `Furgon`

* Hereda de `Vehiculo`
* Atributo adicional: volumen interior

### 🏍️ `MotoReparto`

* Hereda de `Vehiculo`
* Atributo adicional: caja térmica

### 🧠 `Main`

* Contiene el menú principal
* Maneja la interacción con el usuario
* Administra la lista de vehículos

---

## 📚 Estructura del proyecto

```
vehiculos-reparto/
│
├── src/
│   ├── Main.java
│   ├── Vehiculo.java
│   ├── Camion.java
│   ├── Furgon.java
│   └── MotoReparto.java
│
├── README.md
└── .gitignore
```

---

## ⚙️ Cómo ejecutar el programa

1. Clonar el repositorio:

```
git clone https://github.com/tu-usuario/vehiculos-reparto.git
```

2. Abrir el proyecto en tu IDE (IntelliJ, Eclipse o VS Code)

3. Ejecutar la clase:

```
Main.java
```

---

## 🧭 Menú del sistema

```
=== SISTEMA DE VEHÍCULOS DE REPARTO ===
1. Registrar camión
2. Registrar furgón
3. Registrar moto de reparto
4. Mostrar todos los vehículos
5. Mostrar vehículos disponibles
6. Marcar vehículo como no disponible
7. Mostrar reporte general
8. Salir
```

---

## 🧪 Validaciones implementadas

✔ No permite patentes duplicadas
✔ No permite campos vacíos
✔ No permite valores negativos
✔ Manejo de errores en entrada de datos
✔ El sistema no se cae ante entradas inválidas

---

## 📊 Ejemplo de uso

```
Patente: ABC123
Marca: Toyota
Modelo: Hilux
Capacidad: 1200
Número de ejes: 2

→ Camión registrado correctamente
```

---

## 👥 Integrantes del equipo

* Kevin Lizama
* Brandon Inastroza
* Matías Celis
* Valentina Llanten
* Natasha Cruz
* Camila Valdebenito

---

## 🚀 Posibles mejoras (Bonus)

* Guardar datos en archivos
* Filtro por tipo de vehículo
* Ordenar vehículos
* Interfaz gráfica
* Cálculo de consumo por vehículo

---

## 📌 Conclusión

Este proyecto permitió aplicar de forma práctica los pilares fundamentales de la programación orientada a objetos, logrando un sistema modular, reutilizable y fácil de mantener.
