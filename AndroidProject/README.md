# Android Multiscreen & Multilanguage Project

## 📋 Descripción del Proyecto

Proyecto Android que demuestra:
1. **Soporte de 4 idiomas** (Español, Inglés, Francés, Alemán)
2. **Imagen de fondo Nine-Patch** redimensionable que preserva el Android robot
3. **Soporte para múltiples pantallas** (tamaños y orientaciones)

---

## 🌍 1. Soporte de Idiomas

### Idiomas soportados:
| Idioma | Código | Carpeta de recursos |
|--------|--------|---------------------|
| Español (default) | `es` | `res/values/strings.xml` |
| Inglés | `en` | `res/values-en/strings.xml` |
| Francés | `fr` | `res/values-fr/strings.xml` |
| Alemán | `de` | `res/values-de/strings.xml` |

### Implementación:
- El cambio de idioma se realiza en tiempo de ejecución mediante `Configuration.setLocale()`
- Un `Spinner` permite al usuario seleccionar el idioma directamente en la UI
- Todos los textos usan referencias `@string/` para ser totalmente localizables

---

## 🖼️ 2. Imagen de Fondo Nine-Patch

### ¿Qué es un Nine-Patch?
Un archivo `.9.png` es una imagen PNG especial con 1 píxel de borde negro que define:
- **Borde superior (fila 0):** Región horizontal que se puede estirar
- **Borde izquierdo (columna 0):** Región vertical que se puede estirar  
- **Borde derecho (columna N):** Área horizontal de contenido (fill area)
- **Borde inferior (fila N):** Área vertical de contenido (fill area)

### Configuración del Nine-Patch para esta imagen:
```
┌──────────────────────────────────┐
│ ████████████████████████████████ │ ← Fila 0: toda la anchura estirable
│ █                                │
│ █  SKY AREA (estirable)          │
│ █                                │
│                                  │
│   ANDROID ROBOT + CLOUDS         │ ← 25% inferior: FIJO (no estira)
└──────────────────────────────────┘
```

- **El cielo (75% superior):** Se estira tanto vertical como horizontalmente
- **El Android robot + nubes (25% inferior):** Permanece intacto sin distorsión

### Archivo: `res/drawable-nodpi/background.9.png`
Se coloca en `drawable-nodpi` para que Android NO escale la imagen según la densidad,
evitando así que los píxeles del borde nine-patch sean interpolados o redimensionados.

---

## 📱 3. Soporte de Múltiples Pantallas

### Estrategia de layouts:
| Carpeta | Configuración |
|---------|---------------|
| `res/layout/` | Layout vertical (portrait) — default |
| `res/layout-land/` | Layout horizontal (landscape) — columnas lado a lado |

### Dimensiones adaptativas:
| Carpeta | Dispositivo objetivo |
|---------|---------------------|
| `values/dimens.xml` | Teléfonos normales (default) |
| `values-small/dimens.xml` | Teléfonos pequeños |
| `values-large/dimens.xml` | Teléfonos grandes / tablets pequeñas |
| `values-sw600dp/dimens.xml` | Tablets 7" (mínimo 600dp de ancho) |
| `values-sw720dp/dimens.xml` | Tablets 10" (mínimo 720dp de ancho) |

### Densidades de pantalla soportadas:
- `mdpi` (160 dpi) — baseline
- `hdpi` (240 dpi)
- `xhdpi` (320 dpi)
- `xxhdpi` (480 dpi)
- `xxxhdpi` (640 dpi)

### Técnicas utilizadas:
- **ConstraintLayout:** Para posicionamiento relativo flexible
- **`wrap_content` / `match_parent`:** Adaptación automática al espacio disponible
- **`0dp` con constraints:** Distribución proporcional del espacio
- **`sp` para texto:** Respeta la configuración de accesibilidad del usuario
- **`dp` para espaciados:** Consistente en todas las densidades

---

## 🏗️ Estructura del Proyecto

```
app/src/main/
├── AndroidManifest.xml          # Configuración app + pantallas compatibles
├── java/com/example/androidproject/
│   └── MainActivity.java        # Lógica principal: idiomas + info de pantalla
└── res/
    ├── drawable-nodpi/
    │   └── background.9.png     # Nine-patch (fondo redimensionable)
    ├── layout/
    │   └── activity_main.xml    # Layout portrait (ConstraintLayout)
    ├── layout-land/
    │   └── activity_main.xml    # Layout landscape (columnas)
    ├── mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/
    │   └── ic_launcher*.png     # Iconos por densidad
    ├── values/                  # Español (default)
    │   ├── strings.xml
    │   ├── dimens.xml
    │   ├── colors.xml
    │   └── styles.xml
    ├── values-en/strings.xml    # English
    ├── values-fr/strings.xml    # Français
    ├── values-de/strings.xml    # Deutsch
    ├── values-small/dimens.xml  # Pantallas pequeñas
    ├── values-large/dimens.xml  # Pantallas grandes
    ├── values-sw600dp/dimens.xml# Tablets 7"
    └── values-sw720dp/dimens.xml# Tablets 10"
```

---

## 🚀 Cómo abrir en Android Studio

1. Abrir **Android Studio**
2. Seleccionar **"Open an Existing Project"**
3. Navegar a la carpeta `AndroidProject/`
4. Esperar que Gradle sincronice
5. Ejecutar en emulador o dispositivo físico

---

## 💡 Puntos Clave de Implementación

### MainActivity.java — Cambio de idioma en tiempo real
```java
private void changeLanguage(String languageCode) {
    Locale newLocale = new Locale(languageCode);
    Locale.setDefault(newLocale);
    Configuration config = new Configuration(getResources().getConfiguration());
    config.setLocale(newLocale);
    getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    // Actualizar todos los TextView con los nuevos strings
    tvWelcome.setText(R.string.welcome_message);
    tvDescription.setText(R.string.app_description);
}
```

### AndroidManifest.xml — Rotación sin reinicio
```xml
android:configChanges="orientation|screenSize|keyboardHidden"
```

### Nine-Patch — Colocación correcta
```xml
android:background="@drawable/background"
<!-- Android automáticamente usa background.9.png al detectar el .9. -->
```
