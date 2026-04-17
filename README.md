# Ahorro Personal (Android)

Aplicación Android para dividir tu nómina usando la regla **50/30/20**:

- **50% Gastos fijos** (naranja)
- **30% Variables** (verde)
- **20% Ahorro** (azul)

## Cómo ejecutar

1. Abre este proyecto en **Android Studio**.
2. Espera a que sincronice Gradle.
3. Conecta tu móvil Android (modo desarrollador + depuración USB) o usa un emulador.
4. Ejecuta la app.

## Generar ejecutable APK

Desde Android Studio:

- `Build > Build Bundle(s) / APK(s) > Build APK(s)`

O por terminal (si tienes Android SDK configurado):

```bash
./gradlew assembleDebug
```

APK de salida esperada:

`app/build/outputs/apk/debug/app-debug.apk`
