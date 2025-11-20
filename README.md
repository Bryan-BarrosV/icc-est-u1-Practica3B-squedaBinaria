# Práctica 3: Gestión de Personas con Búsqueda Binaria

**Asignatura:** Estructura de Datos  
**Carrera:** Computación  
**Estudiante:** Bryan Barros  
**Fecha:** 19/11/2025  

---

## Objetivo
Aplicar y reforzar conceptos de **ordenamiento y búsqueda** sobre objetos `Person` en Java, organizando el proyecto bajo el patrón **Modelo-Vista-Controlador (MVC)** para mantener una estructura clara y funcional.

---

## Funcionalidades
El programa permite manejar una lista de personas (nombre y edad) y ofrece:

### 1. Modelo (`models.Person`)
- Representa a cada persona con:  
  - `name` → Nombre  
  - `age` → Edad  

### 2. Ordenamiento (`controllers.SortingMethods`)
- **Burbuja** por nombre (`sortByNameWithBubble`)  
- **Selección descendente** por nombre (`sortByNameWithSelectionDes`)  
- **Inserción** por edad (`sortByAgeWithInsertion`)  
- **Inserción** por nombre (`sortByNameWithInsertion`)  

### 3. Búsqueda (`controllers.SearchMethods`)
- Búsqueda binaria por edad (`binarySearchByAge`)  
- Búsqueda binaria por nombre (`binarySearchByName`)  
- Verificación de orden antes de buscar y ordenamiento automático si es necesario  
- Visualización de cada paso de la búsqueda (valores bajo, alto, centro, dirección de búsqueda)  

---

### 4. Salida Esperada
### Menu
![Menu](src/assets/Menu.png)

---

## Ingresar Personas
![Ingresar](src/assets/Ingresar.png)

---

## Listar Personas
![Listar](src/assets/Listar.png)
---

## Ordenar Personas
### Bubble Mejorado (Nombre)
![Bubble](src/assets/Bubble.png)

---

### Seleccion Descendente (Nombre)
![Seleccion](src/assets/SeleccionDes.png)

---
### Inserccion (Edad)
![InsertionEdad](src/assets/Insertionedad.png)

---

### Inserccion (Nombre)
![InsertionNombre](src/assets/InsertionNombre.png)

---

## Buscar Personas
### Buscar por Edad
![Edad](src/assets/BusquedaEdad.png)

---
### Buscar por Nombre
![Nombre](src/assets/BusquedaNombre.png)

---
## Estructura del Proyecto

| Componente | Paquete     | Función Principal |
|------------|------------|-----------------|
| Model      | `models`    | Representa los datos (`Person`) |
| View       | `views`     | Gestiona la interacción con el usuario |
| Controller | `controllers` | Coordina lógica, ordenamiento y búsqueda |

---

## Funcionalidades Clave
- Entrada de datos validada y segura  
- Ordenamiento eficiente por nombre o edad  
- Búsqueda binaria rápida y confiable  
- Menú interactivo y fácil de usar  
- Manejo de errores y validación de opciones del usuario
