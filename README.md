# 🖼️ Paradigmas de Programación en Java (POO)

📌 **Descripción General**  
Este proyecto implementa los principales **paradigmas de Programación Orientada a Objetos (POO)** usando figuras geométricas como **Círculo** y **Rectángulo**.  

El sistema permite:  
- Crear figuras con nombre y dimensiones.  
- Calcular el área de cada figura.  
- Mostrar información detallada de cada figura.  
- Aplicar los principios de POO: **Abstracción, Encapsulación, Herencia, Polimorfismo, Asociación, Agregación y Composición**.

---

🎯 **Objetivos del Proyecto**  
- Aplicar conceptos de POO en Java de forma práctica.  
- Implementar clases, atributos y métodos siguiendo cada paradigma.  
- Organizar código de manera modular, limpia y reutilizable.  
- Comprender la relación y comunicación entre clases y objetos.  

---

🧱 **Estructura del Proyecto**  

El proyecto está organizado en paquetes según el paradigma:

- **📐 Abstracción:** Define la clase abstracta `Figura` y sus métodos `calcularArea()` y `mostrarInformacion()`.  
- **🔒 Encapsulación:** Implementa atributos privados con getters y setters (ejemplo: `radio` en `Circulo`).  
- **🌿 Herencia:** Clases hijas como `Circulo` y `Rectangulo` heredan atributos y métodos de `Figura`.  
- **🔄 Polimorfismo:** Sobrescribe métodos para que cada figura tenga su comportamiento propio (ejemplo: `calcularArea()`).  
- **🤝 Asociación:** Una clase puede usar otra sin poseerla (ejemplo: `Circulo` independiente de `Figura`).  
- **➕ Agregación:** Una clase contiene referencias a otras sin crearlas ni destruirlas (ejemplo: lista de figuras).  
- **🏠 Composición:** Una clase crea y posee objetos internamente (ejemplo: `Casa` crea `Pared` y `Ventana`).  

---

⚙️ **Funcionalidades Clave**  

✅ **Creación de Figuras:** Se pueden crear figuras usando constructores con parámetros (`nombre`, `radio`, `base`, `altura`).  
✅ **Cálculo de Áreas:** Cada figura calcula su área según su tipo (ejemplo círculo: `Math.PI * radio^2`).  
✅ **Mostrar Información:** El método `mostrarInformacion()` despliega nombre, dimensiones y área de cada figura.  
✅ **Composición de Objetos:** La clase `Casa` crea internamente sus figuras, mostrando la composición de objetos.  

---

🧠 **Conceptos de Programación Aplicados**  

- **Abstracción:** Clases y métodos abstractos.  
- **Encapsulación:** Atributos privados con getters y setters.  
- **Herencia:** Reutilización de código en clases hijas.  
- **Polimorfismo:** Sobrescritura de métodos según tipo de figura.  
- **Asociación y Agregación:** Relaciones entre clases sin duplicar propiedad.  
- **Composición:** Creación y posesión de objetos dentro de otra clase.  
- **ArrayList:** Manejo de múltiples figuras dinámicamente.  

---

▶️ **Ejecución del Programa**  

Compilar las clases:  
```bash
javac com/sena_paradigmas_poo/**/*.java

Ejecutar la clase principal Casa:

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

Agregar más figuras geométricas (Triángulo, Hexágono, etc.).
Permitir interacción con el usuario para crear figuras dinámicamente.
Implementar interfaz gráfica (GUI) para visualizar figuras y áreas.
Guardar y cargar figuras desde archivos o bases de datos.

👨‍💻 Autor
Proyecto desarrollado como práctica de POO en Java por Jonathan Andres Jimenez Aguilera - 3311976

📚 Conclusión
Este proyecto permite comprender cómo aplicar los paradigmas de POO de manera práctica con figuras geométricas, fomentando buenas prácticas de programación, organización de código y reutilización de clases.