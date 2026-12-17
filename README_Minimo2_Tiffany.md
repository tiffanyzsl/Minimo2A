# Segundo mínimo DSA - Android (Tiffany)

Ejercicio: EJ6 - Foro de la comunidad

## Qué está implementado
- Nueva actividad `ForumActivity` que muestra los mensajes del foro de la comunidad en una lista (usuario, mensaje y fecha).
- Botón "Foro" en el menú (`MenuActivity` y `activity_menu.xml`) que abre la pantalla.
- Petición al servidor con Retrofit: interfaz `ApiService` (`GET forum`) y clase `Forum` con los campos `message`, `user` y `date`.
- Dependencias añadidas en `app/build.gradle.kts`: `retrofit` y `converter-gson` (versión 3.0.0).
- Pantalla declarada en `AndroidManifest.xml` y diseño en `activity_forum.xml`.
- URL base del servidor local: `http://10.0.2.2:8080/dsaApp/`
- Para probar con el servidor local, cambié las URLs de registro y login de `MainActivity` a `http://10.0.2.2:8080/dsaApp/auth/...`.

## Qué funciona
- El proyecto compila sin errores y el código de la pantalla está completo.
- La ruta `GET /forum` del servidor responde correctamente (comprobado en Swagger).

## Problemas encontrados
- Al iniciar sesión desde la app salía un error de conexión con el puerto 8080 del servidor local, y no pude ejecutar la aplicación para probar el foro.

## Qué queda pendiente
- Probar la pantalla del foro en el emulador
