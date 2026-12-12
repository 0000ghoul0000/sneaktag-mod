# SneakTag Server-Mod (Minecraft 26.3 - Fabric)

Diese Mod laeuft rein serverseitig (`"environment": "server"`), benoetigt keine Fabric API und kein Spieler muss etwas herunterladen.

## Kompilieren zur fertigen .jar Datei
1. Stelle sicher, dass Java (JDK 21 oder 25) sowie Gradle installiert sind (oder kopiere den Gradle Wrapper aus dem offiziellen Fabric Example Mod).
2. Fuehre im Projektordner im Terminal aus:
   gradle build
3. Die fertige Mod liegt danach unter:
   build/libs/sneaktag-server-1.0.0.jar
4. Schiebe diese .jar Datei einfach in den `mods/` Ordner deines Servers und starte ihn neu.
