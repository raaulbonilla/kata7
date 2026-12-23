# Kata 7 - Ingeniería del Software 2

## Proyecto

Esta kata parte del servicio de Fibonacci de la Kata 5 y añade un workflow de GitHub Actions. El workflow se ejecuta al hacer push en `main` o en las ramas `intento-*`, compila y empaqueta el proyecto con Maven y guarda el JAR como artefacto durante 14 días.

`Main` configura e inicia cada instancia del servicio. `Webservice` proporciona las rutas de Fibonacci y de salud, y registra cada instancia en Consul. NGINX distribuye las peticiones entre las réplicas registradas.

- Java / JDK: 27
- Maven: 3.9.9
- Javalin: 7.2.4
- Gson: 2.14.0
- Consul: 2.1.0
- NGINX: 1.30.7

Desde la raíz del proyecto, compila y empaqueta la aplicación:

```bash
mvn verify
```

Arranca Consul y NGINX:

```bash
docker compose -f load-balancer/compose.yaml up -d --wait
```

Ejecuta cada comando en una terminal distinta para iniciar las cuatro réplicas:

```bash
java -jar target/kata7-1.0-SNAPSHOT.jar v1-a 0.0.0.0 fibonacci_service_v1 8081 http://127.0.0.1:8500
java -jar target/kata7-1.0-SNAPSHOT.jar v1-b 0.0.0.0 fibonacci_service_v1 8082 http://127.0.0.1:8500
java -jar target/kata7-1.0-SNAPSHOT.jar v2-a 0.0.0.0 fibonacci_service_v2 8083 http://127.0.0.1:8500
java -jar target/kata7-1.0-SNAPSHOT.jar v2-b 0.0.0.0 fibonacci_service_v2 8084 http://127.0.0.1:8500
```

NGINX escucha en el puerto `8080` y Consul en el `8500`. Las rutas `/api/v1/fibonacci/` y `/api/v2/fibonacci/` permiten consultar las dos versiones del servicio. Por ejemplo:

```text
http://127.0.0.1:8080/api/v1/fibonacci/?n=10
```

Para comprobar ambas rutas y las cabeceras que identifican el nodo y el backend, ejecuta:

```bash
bash scripts/check.sh
```

Al terminar, detén las instancias con `Ctrl+C` y cierra Consul y NGINX:

```bash
docker compose -f load-balancer/compose.yaml down
```

## Práctica y verificación

Se realizaron cuatro intentos en las ramas `intento-1`, `intento-2`, `intento-3` e `intento-4`. Los workflows de los cuatro intentos finalizaron correctamente. Tras integrar el último intento en `main`, el workflow también se ejecutó correctamente en esa rama.

La verificación local incluye la compilación y el empaquetado con `mvn verify`, además de la ejecución de las rutas de Fibonacci mediante `scripts/check.sh`.

## Git

La entrega final está en la rama `main`. El último intento se integró en `main`, y ambas ramas apuntan al commit `c6860cc`.

`intento-4` → merge en `main` → push
