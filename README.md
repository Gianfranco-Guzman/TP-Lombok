# TP - Lombok y DTO

## Descripción
Proyecto simple en Java que muestra el uso de:
- Lombok para generar getters, setters y constructores.
- DTO clásico implementado manualmente.
- Records de Java para crear DTOs inmutables.

## Tecnologías
- Java 17
- Gradle
- Lombok 1.18.32

## Casos prácticos

### Caso 1: Persona con Lombok
Se crea la clase `Persona` con `@Getter`, `@Setter`, `@AllArgsConstructor` y `@NoArgsConstructor`.  
Se instancian objetos con constructor lleno y vacío, y se muestran por consola.

### Caso 2: Usuario con @Data y @Builder
Se crea la clase `Usuario` usando `@Data` y `@Builder`.  
Se instancian objetos con el patrón Builder y se imprimen por consola.

### Caso 3: Producto y ProductoDTO (DTO clásico)
Se implementan `Producto` y `ProductoDTO` con constructores y getters/setters manuales.  
Se crean varios DTO, se cargan en una lista y se muestran por consola.

### Caso 4: Producto y ProductoRecord (Record)
Se crea la clase `Producto2` (POJO clásico) y el record `ProductoRecord`.  
Se instancian records a partir de los objetos `Producto2`, se agregan a una lista y se imprimen por consola.

## Conclusiones
- Lombok permite reducir código repetitivo (getters, setters y constructores).
- El patrón Builder mejora la legibilidad y flexibilidad al crear objetos con muchos atributos.
- Los DTO clásicos permiten transportar datos entre capas sin exponer las entidades completas.
- Los records de Java simplifican la creación de objetos inmutables y son muy útiles como DTO modernos.
