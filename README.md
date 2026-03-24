🖼️ Paradigmas de Programación en Java (POO)  
📌 **Descripción General**  
Este proyecto consiste en la implementación de los principales **paradigmas de Programación Orientada a Objetos (POO)** usando figuras geométricas como **Círculo** y **Rectángulo**.  

El sistema permite:  

- Crear figuras con nombre y dimensiones.  
- Calcular el área de cada figura.  
- Mostrar información detallada de cada figura.  
- Aplicar los principios de POO: **Abstracción, Encapsulación, Herencia, Polimorfismo, Asociación, Agregación y Composición**.  

---

🎯 **Objetivos del Proyecto**  

- Aplicar conceptos de POO en Java.  
- Implementar clases, atributos y métodos según cada paradigma.  
- Organizar código de manera modular y reutilizable.  
- Comprender la relación entre clases y objetos.  

---

🧱 **Estructura del Proyecto**  

El proyecto está organizado en paquetes según el paradigma:  

1. **abstraccion**  
   Define la clase abstracta `Figura` y sus métodos.  
   - Métodos principales: `calcularArea()`, `mostrarInformacion()`.  

2. **encapsulacion**  
   Implementa **getters y setters** para proteger atributos privados.  
   - Ejemplo: `radio` en `Circulo`.  

3. **herencia**  
   Clases hijas como `Circulo` y `Rectangulo` heredan atributos y métodos de `Figura`.  

4. **polimorfismo**  
   Sobrescribe métodos para que cada figura tenga su comportamiento específico.  
   - Ejemplo: `calcularArea()` implementado de forma distinta para cada figura.  

5. **asociacion**  
   Una clase puede usar otra sin ser dueña de ella.  
   - Ejemplo: `Circulo` puede existir independientemente de `Figura`.  

6. **agregacion**  
   Una clase contiene referencias a otras, pero no las crea ni destruye.  
   - Ejemplo: lista de figuras agregadas a un contenedor externo.  

7. **composicion**  
   Una clase crea y posee objetos dentro de sí misma.  
   - Ejemplo: `Casa` crea sus propias figuras (`Pared` y `Ventana`).  

---

⚙️ **Funcionalidades Clave**  

✅ **Creación de Figuras**  
- Se pueden crear figuras con constructor con parámetros (`nombre`, `radio`, `base`, `altura`).  

✅ **Cálculo de Áreas**  
- Cada figura calcula su área según su tipo.  
- Ejemplo para círculo: `Math.PI * radio^2`  

✅ **Mostrar Información**  
- Método `mostrarInformacion()` muestra detalles de cada figura: nombre, dimensiones y área.  

✅ **Composición de Objetos**  
- La clase `Casa` crea internamente sus figuras, mostrando cómo funciona la composición.  

---

🧠 **Conceptos de Programación Aplicados**  

- Abstracción: clases abstractas y métodos abstractos.  
- Encapsulación: atributos privados + getters/setters.  
- Herencia: reutilización de código en clases hijas.  
- Polimorfismo: sobrescritura de métodos.  
- Asociación y Agregación: relación entre clases.  
- Composición: creación y posesión de objetos dentro de otra clase.  
- Uso de listas dinámicas (`ArrayList`) para manejar múltiples figuras.  

---

▶️ **Ejecución del Programa**  

Compilar las clases:  
```bash
javac com/sena_paradigmas_poo/**/*.java

Ejecutar la clase principal (Casa):

java com.sena_paradigmas_poo.composicion.Casa

💡 Ejemplo de Salida

Partes de la casa:
Nombre: Pared
Base: 10
Altura: 5
Área: 50.0
------------------
Nombre: Ventana
Radio: 2
Área: 12.566370614359172
------------------

🚀 Posibles Mejoras

Agregar más figuras geométricas (Triángulo, Hexágono, etc.)
Implementar interacción con el usuario para crear figuras dinámicamente
Crear una interfaz gráfica (GUI) para visualizar figuras y áreas
Guardar y cargar figuras desde archivos o base de datos

👨‍💻 Autor

Proyecto desarrollado como práctica de Programación Orientada a Objetos en Java.
Jonathan Andres Jimenez Aguilera - 3311976

📚 Conclusión

Este proyecto permite comprender cómo aplicar los paradigmas de POO en un caso práctico con figuras geométricas, fomentando buenas prácticas de programación, organización de código y reutilización de clases.