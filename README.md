# Calculadora Costo + Porcentaje

Una aplicación Android moderna y fácil de usar para calcular precios finales basados en un precio base, un costo adicional personalizable y un porcentaje configurable.

## 📱 Descripción

**Calculadora Costo + Porcentaje** es una herramienta diseñada para facilitar el cálculo de precios finales en negocios, ventas o cualquier situación donde necesites:
- Agregar un costo adicional a un precio base
- Aplicar un porcentaje sobre el costo total
- Visualizar todos los valores de forma clara y organizada

## ✨ Características

### Funcionalidades Principales
- ✅ **Precio Base Editable**: Ingresa el precio inicial del producto o servicio
- ✅ **Costo Adicional Personalizable**: Agrega costos extras (por defecto $20,000)
- ✅ **Porcentaje Configurable**: Aplica el porcentaje que necesites (IVA, ganancia, descuento, etc.)
- ✅ **Formato de Moneda en Tiempo Real**: Los valores se formatean automáticamente con símbolo $ y separadores de miles
- ✅ **Resultados Detallados**: Visualiza cada paso del cálculo

### Interfaz de Usuario
- 🎨 **Diseño Material Design**: Interfaz moderna y profesional
- 📊 **Cards Organizadas**: Información clara y bien estructurada
- 🔢 **Texto Negro**: Números fáciles de leer
- 💰 **Formato de Pesos**: Visualización automática en formato $X,XXX
- 📱 **Responsive**: Se adapta a diferentes tamaños de pantalla

## 🔧 Requisitos Técnicos

- **Versión Mínima de Android**: Android 12 (API 31)
- **Versión Target**: Android 15 (API 36)
- **Lenguaje**: Kotlin
- **IDE Recomendado**: Android Studio Otter 2025.2.1 o superior

## 📐 Cómo Funciona

### Fórmula de Cálculo

```
Costo Total = Precio Base + Costo Adicional
Precio Final = Costo Total × (1 + Porcentaje/100)
```

### Ejemplo Práctico

**Entrada:**
- Precio Base: $50,000
- Costo Adicional: $20,000
- Porcentaje: 15%

**Proceso:**
1. Costo Total = $50,000 + $20,000 = $70,000
2. Precio Final = $70,000 × (1 + 15/100) = $70,000 × 1.15 = $80,500

**Resultado:**
- Precio Base: $50,000
- Costo Adicional: $20,000
- Costo Total: $70,000
- Porcentaje Aplicado: 15%
- **Precio Final: $80,500**

## 🚀 Instalación

### Desde el Código Fuente

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/tu-usuario/Calculadora_JJ.git
   cd Calculadora_JJ
   ```

2. **Abrir en Android Studio**
   - Abre Android Studio
   - Selecciona "Open an Existing Project"
   - Navega hasta la carpeta del proyecto

3. **Sincronizar Gradle**
   - Android Studio sincronizará automáticamente las dependencias
   - Espera a que termine el proceso

4. **Ejecutar la Aplicación**
   - Conecta un dispositivo Android 12+ o inicia un emulador
   - Haz clic en el botón "Run" (▶️)

### Compilar APK

```bash
./gradlew assembleRelease
```

El APK se generará en: `app/build/outputs/apk/release/`

## 📖 Uso de la Aplicación

### Paso 1: Ingresar Precio Base
- Toca el campo "Precio Base"
- Ingresa el valor (se formateará automáticamente como $X,XXX)

### Paso 2: Configurar Costo Adicional
- El valor por defecto es $20,000
- Puedes modificarlo según tus necesidades

### Paso 3: Aplicar Porcentaje (Opcional)
- Ingresa el porcentaje que deseas aplicar
- Puede ser IVA, margen de ganancia, descuento, etc.
- Si no ingresas nada, se considera 0%

### Paso 4: Calcular
- Presiona el botón "CALCULAR"
- Visualiza todos los resultados en la sección inferior

### Paso 5: Limpiar (Opcional)
- Presiona "LIMPIAR" para resetear todos los campos
- El costo adicional volverá a $20,000

## 🎯 Casos de Uso

### 1. Comercio Minorista
Calcula el precio de venta agregando costos de envío y margen de ganancia.

### 2. Servicios Profesionales
Suma costos adicionales (materiales, transporte) y aplica IVA.

### 3. E-commerce
Agrega costos de procesamiento y calcula el precio final con comisiones.

### 4. Restaurantes
Suma costos de preparación y aplica porcentaje de ganancia.

## 🛠️ Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación principal
- **Android SDK 36**: Framework de desarrollo
- **Material Design Components**: Componentes de UI
- **ConstraintLayout**: Sistema de layouts
- **TextWatcher**: Formato en tiempo real
- **NumberFormat**: Formateo de moneda

## 📂 Estructura del Proyecto

```
Calculadora_JJ/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/sigmotoa/calculadora_jj/
│   │   │   │   └── MainActivity.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml
│   │   │   │   └── values/
│   │   │   │       ├── strings.xml
│   │   │   │       ├── colors.xml
│   │   │   │       └── themes.xml
│   │   │   └── AndroidManifest.xml
│   │   └── build.gradle.kts
│   └── build.gradle.kts
├── gradle/
├── gradlew
├── gradlew.bat
└── README.md
```

## 🎨 Capturas de Pantalla

*(Aquí puedes agregar capturas de pantalla de tu aplicación)*

## 🔄 Historial de Versiones

### Versión 1.0 (Actual)
- ✅ Implementación inicial
- ✅ Cálculo de precio base + costo adicional + porcentaje
- ✅ Formato de moneda en tiempo real
- ✅ Interfaz Material Design
- ✅ Validaciones de entrada
- ✅ Compatibilidad con Android 12+

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Si deseas mejorar la aplicación:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/NuevaCaracteristica`)
3. Commit tus cambios (`git commit -m 'Agregar nueva característica'`)
4. Push a la rama (`git push origin feature/NuevaCaracteristica`)
5. Abre un Pull Request

## 📝 Licencia

Este proyecto está bajo la Licencia MIT. Consulta el archivo `LICENSE` para más detalles.

## 👨‍💻 Autor

**Sigmotoa**
- Proyecto: Calculadora_JJ
- Versión: 1.0

## 📧 Contacto

Si tienes preguntas, sugerencias o encuentras algún problema, no dudes en contactar.

## 🙏 Agradecimientos

- Material Design por los componentes de UI
- La comunidad de Android por las mejores prácticas
- Todos los que contribuyan al proyecto

---

**¡Gracias por usar Calculadora Costo + Porcentaje!** 🎉

*Desarrollado con ❤️ para facilitar tus cálculos de precios*
