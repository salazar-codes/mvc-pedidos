<div align="center">

# ☕ MVC en Spring Boot: app de pedidos

**Puedes encontrar el reel en [@techingnotes](https://www.instagram.com/techingnotes)**

Proyecto de ejemplo que te ayudará a entender cómo se compone una aplicación backend con el patrón MVC en Java con Spring.

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-6DB33F?logo=springboot&logoColor=white)
![H2](https://img.shields.io/badge/BD-H2%20en%20memoria-1E90FF)
![Tests](https://img.shields.io/badge/tests-4%20pasando-brightgreen)

[Instagram](https://www.instagram.com/techingnotes) · [TikTok](https://www.tiktok.com/@techingnotes) · [Todos mis links](https://linktr.ee/techingnotes)

</div>

---

## 🚀 Pruébalo en 1 minuto

Solo necesitas **Java 21**. No instalas Maven ni ninguna base de datos: el proyecto trae
Maven Wrapper y usa **H2 en memoria**, que se crea sola al arrancar.

```bash
git clone https://github.com/TU_USUARIO/mvc-pedidos.git
cd mvc-pedidos
./mvnw spring-boot:run        # en Windows: mvnw.cmd spring-boot:run
```

Cuando veas `Started PedidosApplication`, ya está en **http://localhost:8080**.

### Haz tu primera petición

```bash
# Ver los pedidos (ya vienen 3 de ejemplo)
curl localhost:8080/pedidos

# Crear uno con 12 unidades: se aplica 10% de descuento
curl -X POST localhost:8080/pedidos -H "Content-Type: application/json" \
  -d '{"producto":"cafe","cantidad":12,"precioUnitario":2.50}'
# → {"id":4,"producto":"cafe","cantidad":12,"total":27.00}
```

¿Usas IntelliJ o VS Code? Abre [`pedidos.http`](pedidos.http) y dale clic a cada petición.
¿Prefieres Postman? Copia las mismas URLs.

### Mira la base de datos

Entra a **http://localhost:8080/h2-console** con estos datos:

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:pedidos` |
| User | `sa` |
| Password | *(vacío)* |

Y corre `SELECT * FROM PEDIDO;` para ver lo que guardaste.

## 📡 Endpoints

| Método | Endpoint | Qué hace | Body | Respuesta |
|---|---|---|---|---|
| `GET` | `/pedidos` | Lista todos los pedidos | — | `200 OK` + lista en JSON |
| `POST` | `/pedidos` | Crea un pedido y calcula el total (10% de descuento desde 12 unidades) | `{"producto":"cafe","cantidad":12,"precioUnitario":2.50}` | `201 Created` + pedido en JSON |
| `POST` | `/pedidos` | Pedido inválido (cantidad 0, producto vacío o precio negativo) | `{"producto":"cafe","cantidad":0,"precioUnitario":2.50}` | `400 Bad Request` |
| `GET` | `/h2-console` | Consola web de la base de datos H2 | — | Página de login de H2 |

### 📮 Colección de Postman

En la raíz del repo está [`mvc-pedidos.postman_collection.json`](mvc-pedidos.postman_collection.json) con todas las peticiones listas.

1. En Postman: **Import** → arrastra el archivo.
2. Levanta la app con `./mvnw spring-boot:run`.
3. Dale **Send** a cada petición. Cada una trae un test que revisa el código de respuesta.

La colección usa la variable `baseUrl` (`http://localhost:8080`). Si cambias el puerto, cámbiala ahí.

---

## 🧠 ¿Qué es MVC?

Un **patrón de arquitectura** que separa tu app en tres responsabilidades:

| Parte | Qué hace | En este proyecto |
|---|---|---|
| **M · Modelo** | Datos y reglas del negocio | `model/Pedido`, `service/PedidoService`, `repository/PedidoRepository` |
| **V · Vista** | Lo que recibe el usuario | `dto/PedidoResponse` (en una API REST, la vista es el JSON) |
| **C · Controlador** | Recibe la petición y delega | `controller/PedidoController` |

> 🍽 Como un restaurante: el **mesero** (C) toma tu pedido, la **cocina** (M) lo prepara con su receta y a ti te llega el **plato** (V).

## 🔁 El flujo de una petición

```
Cliente (curl / Postman / navegador)
   │  POST /pedidos
   ▼
PedidoController   C  → recibe, valida el formato y delega
   ▼
PedidoService      M  → aplica la regla: 12 o más unidades = 10% de descuento
   ▼
PedidoRepository   M  → guarda en H2
   ▼
PedidoResponse     V  → vuelve al cliente como JSON
```

## ✅ El controller flaco

```java
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public PedidoResponse crear(@Valid @RequestBody PedidoRequest req) {
    return pedidoService.crear(req);
}
```

**Recibe, delega y responde.** Nada de reglas del negocio aquí.

> ⚠️ **Trampa de entrevista:** si tu controller llama a cinco services y decide el orden
> ("primero cobro, luego reservo, si falla devuelvo"), eso ya es lógica del negocio.
> Muévelo a un service del caso de uso y que el controller llame solo a ese.

## 🎯 Si te repreguntan en la entrevista

- **¿Patrón de diseño o de arquitectura?** De arquitectura. Factory o Singleton son de diseño.
- **¿Quién recibe primero la petición?** El `DispatcherServlet` de Spring, que decide qué controller la atiende.
- **¿`@Controller` o `@RestController`?** `@RestController` = `@Controller` + `@ResponseBody`: responde JSON en vez de una página.
- **¿Cuál es el contra de MVC?** Mira `model/Pedido.java`: es una `@Entity` de JPA. Tu negocio queda pegado
  a la base de datos y al framework, y en apps grandes eso cuesta cambiarlo y testearlo.

## 📁 Estructura

```
src/main/java/com/techingnotes/pedidos
├── controller/PedidoController.java   C
├── service/PedidoService.java         M (reglas)
├── repository/PedidoRepository.java   M (datos)
├── model/Pedido.java                  M (@Entity)
└── dto/
    ├── PedidoRequest.java             lo que manda el cliente
    └── PedidoResponse.java            V (el JSON de respuesta)
src/main/resources
├── application.properties             configuración de H2
└── data.sql                           3 pedidos de ejemplo
```

## 🧪 Tests

```bash
./mvnw test
```

- `PedidoServiceTest`: la regla del descuento, sin levantar Spring.
- `PedidoControllerTest`: el flujo completo, del cliente a la BD y de vuelta al JSON.

---

<div align="center">

### 🔜 Próximo: esta misma app en **arquitectura hexagonal**

Sígueme para no perdértelo y ver el antes y después.

**[@techingnotes](https://www.instagram.com/techingnotes)** · **[TikTok](https://www.tiktok.com/@techingnotes)** · **[Instagram](https://www.instagram.com/techingnotes/)** · **[Todos mis links](https://linktr.ee/techingnotes)**

Si te sirvió, deja una ⭐ en el repo.

</div>
