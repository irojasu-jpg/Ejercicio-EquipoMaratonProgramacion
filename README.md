# Ejercicio 6.7 — Equipo Maratón de Programación

Solución al ejercicio 6.7 del libro *Ejercicios de programación orientada a
objetos con Java y UML* (capítulo de excepciones).

## Enunciado (resumen)

Un equipo de programadores que participa en una maratón de programación se
identifica con:

- Nombre del equipo (`String`).
- Universidad a la que representa (`String`).
- Lenguaje de programación que utilizará en la competición (`String`).
- Tamaño del equipo (`int`).
- Un conjunto de programadores que conforman el equipo (máximo 3, cada uno
  con nombre y apellidos).

Se requiere construir un programa orientado a objetos que permita registrar
un equipo y sus integrantes, lanzando excepciones cuando:

- Se intenta añadir un programador a un equipo ya completo (3 integrantes).
- El nombre o los apellidos de un programador contienen dígitos, o superan
  los 20 caracteres de longitud.

## Estructura del proyecto

```
Ejercicio-EquipoMaratonProgramacion/
├── README.md
├── src/
│   └── Excepciones/
│       ├── Programador.java                  # Clase Programador (nombre, apellidos)
│       ├── EquipoMaratonProgramacion.java     # Clase principal + main() de consola
│       └── EquipoMaratonProgramacionGUI.java  # Interfaz gráfica (Swing) que reutiliza ambas clases
├── diagrams/
│   ├── class_diagram.png
│   ├── use_case_diagram.png
│   └── Diagramas_EquipoMaratonProgramacion.docx
└── bin/                                       # Clases compiladas (generadas por javac)
```

> Nota: los nombres de archivo usan `EquipoMaratonProgramacion` (sin tilde)
> por compatibilidad de sistema de archivos; el contenido (Javadoc, cadenas,
> mensajes de excepción) conserva la tilde original del libro
> ("EquipoMaratónProgramación") donde corresponde.

## Compilación

Desde la raíz del proyecto:

```bash
javac -d bin src/Excepciones/*.java
```

## Ejecución — versión de consola

```bash
java -cp bin Excepciones.EquipoMaratonProgramacion
```

El programa solicita el nombre del equipo, la universidad y el lenguaje de
programación, y a continuación los datos (nombre y apellidos) de los 3
integrantes. Si algún nombre/apellido contiene dígitos se lanza la excepción
`java.lang.Exception: El nombre no puede tener dígitos.`, igual que en el
ejemplo de ejecución del libro (Figura 6.21).

## Ejecución — versión gráfica (Swing)

```bash
java -cp bin Excepciones.EquipoMaratonProgramacionGUI
```

La GUI reutiliza directamente `EquipoMaratonProgramacion` y `Programador`
(sin duplicar lógica):

1. Se completan los campos *Nombre del equipo*, *Universidad* y *Lenguaje de
   programación*.
2. Por cada integrante se introducen *Nombre* y *Apellidos* y se pulsa
   **Añadir programador**. El equipo se crea automáticamente al añadir el
   primer integrante.
3. Cada campo se valida con `EquipoMaratonProgramacion.validarCampo()`; si
   contiene dígitos, supera los 20 caracteres, o el equipo ya está completo
   (`existeNivel()` / `anadir()` lanzan excepción), se muestra un cuadro de
   diálogo de error con el mensaje de la excepción.
4. Al añadirse el tercer programador se muestra el resumen final del equipo
   en el área inferior de la ventana.

## Diagramas

En la carpeta `diagrams/` se incluyen el diagrama de clases y el diagrama de
casos de uso del ejercicio, junto con un documento Word
(`Diagramas_EquipoMaratonProgramacion.docx`) que los recoge con su
explicación.
