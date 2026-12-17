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
- El proyecto compila sin errores.
- Con el servidor en marcha, la pantalla del foro se muestra correctamente en el emulador (Android 14) con la lista de mensajes (usuario, mensaje y fecha), obtenida con Retrofit desde `GET /forum`.
- La ruta `GET /forum` del servidor responde correctamente (comprobado en Swagger y en la consola del servidor).

## Problemas encontrados
- Al entregar no pude comprobar el funcionamiento: el emulador que usaba no se conectaba al servidor local. Más tarde lo probé con otro emulador y ha funcionado sin cambiar el código entregado.

## Qué queda pendiente
- Nada pendiente para este ejercicio.

## Evidencias
- Capturas en del repositorio.
