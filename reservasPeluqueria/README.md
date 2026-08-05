# 💇‍♀️ System CLI - Gestor de Reservas para Peluquería / Barbería

Un sistema interactivo en consola desarrollado en **Java** diseñado para la gestión integral de reservas, control de agendamiento en tiempo real y cálculo de ingresos. 

Este proyecto implementa buenas prácticas de programación estructurada, validación robusta de entrada de datos (I/O) y separación clara de responsabilidades por módulos.

---

## 🚀 Características Principales

* **Validaciones Robustas (`Validador.java`):** Control contra `InputMismatchException`, limpieza efectiva del búfer de `Scanner`, prevención de cadenas vacías y validaciones de rango.
* **Control de Horarios Sin Solapamiento:** Verificación lógica en tiempo real para evitar reservas duplicadas en la misma franja horaria.
* **Gestión de Memoria en Arreglos (`Operaciones.java`):** Implementación de cancelación de reservas mediante el algoritmo de desplazamiento a la izquierda (*left-shift*) y limpieza explícita de referencias.
* **Manejo de Reportes Financieros:** Cálculo dinámico e inmutable de ingresos diarios totales sin riesgo de acumulación residual.
* **Interfaz de Consola Ágil (`Menu.java`):** Menú interactivo simple e intuitivo para el usuario.

---

## 🛠️ Estructura del Proyecto

El código está organizado bajo el principio de separación de responsabilidades:

| Clase | Responsabilidad |
| :--- | :--- |
| `Main.java` | Punto de entrada de la aplicación y flujo principal del sistema. |
| `Menu.java` | Despliegue de la interfaz CLI y captura de opciones. |
| `Validador.java` | Métodos auxiliares de lectura, sanitización y validación de tipos de datos. |
| `Operaciones.java` | Lógica de negocio (altas, bajas, listado y cálculo de reportes financieros). |

---

## ⚙️ Reglas de Negocio

1. **Capacidad Máxima:** Hasta 10 reservas simultáneas por jornada.
2. **Horario de Atención:** Apertura de **6:00 AM** a **17:00 PM** (5:00 PM).
3. **Catálogo de Servicios y Tarifas:**
   * **Corte de cabello:** $25.000
   * **Tinte:** $60.000
   * **Manicure:** $30.000

---