# Jeopardy POO II - Multijugador HTTP público

Proyecto Java 21 sin base de datos. El servidor mantiene las salas y el estado de cada partida en memoria RAM. La interfaz web se sirve desde el mismo servidor y sincroniza el juego con peticiones HTTP periódicas.

## Ejecutar localmente

Requiere JDK 21. Puedes abrir la carpeta desde NetBeans como proyecto Maven (Archivo → Abrir proyecto).

Windows (PowerShell o CMD), desde la carpeta del proyecto:

```bat
javac -encoding UTF-8 -d out src\main\java\jeopardy\Main.java
java -cp out jeopardy.Main
```

Abrir `http://localhost:8080`. En NetBeans también puedes ejecutar `jeopardy.Main` como clase principal.

## Publicar en Render

1. Sube esta carpeta a un repositorio GitHub.
2. En Render selecciona **New + → Web Service** y conecta el repositorio.
3. Selecciona **Docker** como Runtime (Render detectará Dockerfile).
4. Crea el servicio y espera el despliegue.
5. Abre la URL `https://....onrender.com` que Render asigna.
6. El primer jugador crea la partida y comparte el código de 6 dígitos. El segundo abre la misma URL desde otro dispositivo/red, introduce su nombre y el código, y pulsa **Unirme a partida**.

## Importante

- No necesitas abrir puertos del router ni configurar una red pública doméstica: Render publica el servidor en Internet.
- Las partidas se guardan solo en memoria. Si Render reinicia o duerme el servicio, las salas y partidas se pierden.
- El plan gratuito puede tener suspensión por inactividad, límites de uso y cambios de disponibilidad/precio.
- El servidor está preparado para dos jugadores por sala. Los datos de sesión se mantienen en memoria; no hay cuentas ni persistencia.
