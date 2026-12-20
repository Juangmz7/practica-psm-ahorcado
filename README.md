# Practica PSM: juego del ahorcado

Practica individual de CMEPPS (Universidad de Huelva, curso 2026/2027).

El objetivo es elaborar un plan de medicion siguiendo PSM (ISO/IEC 15939) y aplicarlo
al desarrollo en dos incrementos de un juego del ahorcado en Java por consola,
registrando tiempos y defectos con Process Dashboard (PSP0.1) y manteniendo la
trazabilidad del trabajo en este repositorio.

## Incrementos

- **v1.0**: partida contra el sistema, que elige una palabra de un conjunto predefinido.
  Maximo de seis fallos.
- **v1.1**: modo de dos jugadores al mejor de cinco partidas, con alternancia de roles,
  control de letras repetidas y pruebas de regresion de la v1.0.

## Entregas

| Entrega | Fecha limite | Contenido |
|---------|--------------|-----------|
| E1 | 06/12/2026 | Plan de medicion PSM |
| E2 | 15/12/2026 | Release v1.0, datos de Process Dashboard e informe intermedio |
| E3 | 20/12/2026 | Release v1.1 y archivo estructurado de medidas de ambos incrementos |
| E4 | 11/01/2027 | Informe individual final |

Cada entrega tiene su milestone y las historias de usuario estan dadas de alta como issues.

El plan de medicion (E1) esta en [docs/E1_plan_medicion/plan_medicion.pdf](docs/E1_plan_medicion/plan_medicion.pdf).
El fuente LaTeX esta en la misma carpeta y se compila con `pdflatex plan_medicion.tex` (dos pasadas para el indice).

## Compilar y ejecutar (v1.1)

Requiere JDK 17. Desde la carpeta raíz del repositorio:

```
javac -encoding UTF-8 -d out src/main/java/es/uhu/ahorcado/*.java
java -cp out es.uhu.ahorcado.Main
```

Al arrancar se elige el modo: `1` contra el sistema o `2` dos jugadores al mejor de cinco partidas (los roles se alternan y quien propone escribe la palabra sin que la vea el adversario). Repetir una letra ya probada no gasta intento.

Las pruebas unitarias (JUnit 5) se ejecutan con Maven, `mvn test`, o desde IntelliJ IDEA.

## Estructura

```
docs/               plan de medicion e informes
process-dashboard/  copias de seguridad y exportaciones de Process Dashboard
metricas/           informes de LOC, clases, metodos y complejidad por version
src/                codigo fuente (a partir del incremento 1)
```

## Autor

Juan Gomez Moreno
