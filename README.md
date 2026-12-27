# Spring Boot OpenTelemetry demo

Spring Boot 4 app that sends traces, metrics and logs over OTLP to [`grafana/otel-lgtm`](https://github.com/grafana/docker-otel-lgtm) (Grafana, Tempo, Loki, Prometheus).

![Trace of GET /api/main/slow in Grafana Tempo](docs/trace.png)

## Run with Docker

Needs Docker only. The JDK and Maven run inside the build.

```sh
docker compose --profile app up -d --build
```

| URL | What |
| --- | --- |
| http://localhost:8080/api/main | App |
| http://localhost:3000 | Grafana |
| localhost:4317, localhost:4318 | OTLP gRPC, OTLP HTTP |

Stop it:

```sh
docker compose --profile app down
```

## Run the app on the host

Needs JDK 17 and Docker.

```sh
./mvnw spring-boot:run
```

Spring Boot's Docker Compose support starts `grafana-lgtm` for you. The `app` service stays off because it is behind the `app` profile.

## See a trace

1. Send a request. `client.http` holds the same three requests.

   ```sh
   curl http://localhost:8080/api/main
   curl http://localhost:8080/api/main/greet/shafin
   curl http://localhost:8080/api/main/slow   # takes 500 ms
   ```

2. Open Grafana at http://localhost:3000, then **Explore** and the **Tempo** data source.
3. Search for service name `ot` and open a trace. **Related logs** shows that request's log lines from Loki.
