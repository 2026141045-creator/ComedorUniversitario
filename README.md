# Sistema de Control de Comedor Universitario
## Por que hice este sistema
En el comedor de mi universidad me di cuenta que cuando hay mucha gente , se hace mucho desorden , hasta aveces se acaba los cupos y hay mucha coladera de personas.
Por eso mi sistema ayuda a mantener el orden , tambien con vista a un futuro con un servicio  preferencial por las personas con discapacidad.

## Lo que aprendi
- Antes no sabia hacer pruebas con JUnit, subir mis clases a una plataforma tanto privado como publico .

Autor: Miranda Paypay Jozsel Lenin - Ingenieria de Sistemas, UNH 

Proyecto final de Tecnicas de Programacion y Estructura de Datos (Java).

## Que hace
- Registra estudiantes.
- Organiza la cola del comedor y atiende primero a los preferenciales.
- Entrega una sola racion por estudiante al dia, con raciones limitadas (100).
- Permite anular la ultima atencion.
- Lista a los estudiantes ordenados por nombre.
- Guarda todo en la base de datos de objetos NeoDatis (`datos/comedor.odb`).

## Estructuras de datos y algoritmos
| Que | Donde se usa | Costo |
|---|---|---|
| Cola (nodos enlazados) | Turnos de atencion | encolar y desencolar O(1) |
| Pila | Anular la ultima atencion | apilar y desapilar O(1) |
| Tabla hash (HashMap) | Buscar por codigo | O(1) en promedio |
| Ordenamiento burbuja | Lista por nombre | O(n^2) |

## Clases
- `Estudiante`: datos del estudiante.
- `Cola`, `Pila`: estructuras de datos.
- `Comedor`: reglas del sistema.
- `Archivo`: guarda y carga los objetos con NeoDatis.
- `Atencion`: una racion entregada.
- `Ventana`: interfaz grafica (Swing).
- `Main`: menu en consola.

## Base de datos
NeoDatis ODB guarda objetos Java directamente, sin tablas ni SQL.
La libreria esta en la carpeta `lib/`.

## Como ejecutarlo
En Eclipse: clic derecho en `Main.java` > Run As > Java Application.

## Pruebas
Clic derecho en la carpeta `test` > Run As > JUnit Test.
## Interfaz grafica
La clase Ventana (Swing) usa las mismas reglas de Comedor.
Para abrirla: clic derecho en Ventana.java > Run As > Java Application.
