# Evaluación T2 - Pregunta 1: Pruebas Unitarias con JUnit y Mockito (TDD)

**Alumno:** Verenzuela Daboin, Alexander Josue  
**Caso práctico:** Registro de habitaciones de un hotel aplicando metodología TDD (Red -> Green -> Refactor) con JUnit 5 y Mockito.

## Casos de prueba implementados (5 casos)
1. **Campos en blanco:** Valida que ningún campo obligatorio esté vacío o nulo (`"Debe ingresar los datos requeridos"`).
2. **Número de habitación inválido:** Valida que tenga 3 dígitos y comience con `1`, `2` o `3` (`"Ingrese una habitación valida"`).
3. **Nombre de cliente inválido:** Valida que contenga al menos 4 caracteres alfabéticos (`"Recuerde que el nombre del cliente debe contener al menos cuatro caracteres"`).
4. **Fecha de reserva inválida:** Valida que la fecha de reserva sea mayor a la fecha actual (`"Debe ingresar una fecha valida"`).
5. **Registro exitoso:** Valida datos correctos y verifica la persistencia mediante mock de `ReservaRepository` (`"El registro ha sido exitoso"`).

## Ejecución
```bash
mvn test
```
