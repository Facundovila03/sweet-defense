# 🎶 OPPs i did it again 🎶

**Universidad:** Universidad de Buenos Aires

**Facultad:** Facultad de Ingeniería (FIUBA)

**Carrera:** Ingeniería en Informática

**Materia:** Paradigmas de la Programación

**Docente/Corrector:** Diego Essaya

**Integrantes:**
- Facundo Vila: 113308
- Maria Carolina Pizzul: 113244

---

## 🍬 Sweet Defense 🍬

---

### Descripción

Sweet Defense es un juego de Tower Defense desarrollado en Java con JavaFX. El jugador debe defender sus dulces bases de oleadas de hormigas colocando torretas estratégicamente en los slots disponibles del mapa. El juego cuenta con 3 niveles de dificultad creciente, 4 tipos de torretas y 3 tipos de enemigos.

---

### Instrucciones de ejecución

1. Clonar el repositorio.
2. Abrir el proyecto en **IntelliJ IDEA**.
3. Asegurarse de tener configurado **Java** y **Maven**.
4. Ejecutar la configuración **`javafx:run`** desde el botón Run de IntelliJ.


Si no tenemos la configuración, podemos correr directamente desde la terminal:
1. Debemos tener instalado Maven:
```
MacOs: brew install maven
Linux: sudo apt install maven
```
2. Corremos el comando `mvn javafx:run`

#### Objetivo
Evitar que las hormigas lleguen a tu base. Si la base pierde toda su vida, se pierde el nivel.

#### Controles
- **Clic en una tarjeta de torreta** (barra inferior / shop) → selecciona el tipo de torreta a colocar.
- **Clic en un slot del mapa** (manchas de miel) → instala la torreta seleccionada en ese slot (si se tiene suficiente dinero).

#### Dinámica
- Al iniciar cada nivel se tiene una cantidad fija de dinero.
- Las torretas se compran gastando dinero; si no alcanza, no se pueden instalar.
- Al matar una hormiga se reciben monedas y puntos, la cantidad de estos es según el tipo de hormiga.
- Si una hormiga llega a la base, le hace daño.
- El nivel se gana cuando todos los enemigos son eliminados y la base aún tiene vida.
- El nivel se pierde si la base es destruida.
- Al ganar los 3 niveles, se gana el juego y se vuelve al menú para salir o jugar de nuevo.

#### Tipos de enemigos

| Enemigo         | Daño | Recompensa | Velocidad |
|-----------------|------|------------|-----------|
| Fácil (marrón)  | 1    | 10 monedas | Lenta     |
| Medio (negro)   | 2    | 20 monedas | Media     |
| Difícil (rojo)  | 3    | 30 monedas | Rápida    |

#### Tipos de torretas

| Torreta  | Costo | Daño   | Alcance |
|----------|-------|--------|---------|
| Simple   | $50   | 1      | 100     |
| Rápida   | $75   | 1      | 100     |
| Fuerte   | $100  | 2      | 100     |
| Distante | $125  | 1      | 200     |

---

### Formato del XML de los niveles

Los niveles se definen en archivos `LevelN.xml` ubicados en `src/main/resources/`. El formato es validado contra el esquema `level.xsd` al momento de carga.

#### Estructura

```xml
<level id="1" money="100">
    <path>
        <waypoint x="0" y="50"/>
        <waypoint x="280" y="50"/>
        <!-- ... -->
    </path>
    <enemies>
        <enemy type="EASY" delay="2"/>
        <enemy type="MEDIUM" delay="2"/>
        <enemy type="HARD" delay="2"/>
        <!-- ... -->
    </enemies>
    <slots>
        <slot x="200" y="140"/>
        <slot x="400" y="250"/>
        <!-- ... -->
    </slots>
</level>
```

#### Atributos

**`<level>`**
- `id` — número del nivel (entero positivo).
- `money` — dinero inicial del jugador (entero positivo).

**`<waypoint>`**
- `x`, `y` — coordenadas del punto en el mapa. La ruta va del primero al último waypoint; el último es donde se ubica la base del jugador.

**`<enemy>`**
- `type` — tipo de enemigo: `EASY`, `MEDIUM` o `HARD`
- `delay` — tiempo de espera en segundos antes de que aparezca este enemigo (relativo al anterior).

**`<slot>`**
- `x`, `y` — coordenadas del centro del slot, es donde se pueden instalar torretas.

---

### Créditos y Atribuciones

Este proyecto utiliza los siguientes recursos con derechos de autor:

*   https://pixabay.com/sound-effects/film-special-effects-nice-sound-effect-95595/
*   https://pixabay.com/sound-effects/film-special-effects-marimba-lose-250960/
*   https://pixabay.com/sound-effects/musical-marimba-win-b-2-209675/
*   https://freesound.org/people/Kronek9/sounds/662982/

---

### Videos Complementarios:

- Facundo Vila:
  - youtube: https://youtu.be/i2G92Ls9Mf8
  - drive: 

- Maria Carolina Pizzul:
  - youtube: https://youtu.be/vt7Bmd7z4Uo
  - drive: https://drive.google.com/file/d/1XXhUmG1godmfZA1lr9ywH8dQJquSXaID/view?usp=sharing
