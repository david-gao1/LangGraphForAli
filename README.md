# LangGraphForAli (Spring AI Alibaba Graph Demo)

This project is a **Java 21 + Maven** runnable demo for **Spring AI Alibaba Graph** (Graph Core), created as a foundation for a future **ChatBI workflow**.

## Project Structure

This is a multi-module Maven project:

- **langgraph-for-ali-core**: Contains core graph configuration and node implementations
  - `DemoGraphConfiguration`: Graph configuration bean
  - `HelloNode`: Example node implementation

- **langgraph-for-ali-runner**: Contains the Spring Boot application and runner
  - `LangGraphForAliApplication`: Main Spring Boot application
  - `DemoGraphRunner`: CommandLineRunner that executes the demo graph

## Run

From the root directory:

```bash
mvn -q -DskipTests spring-boot:run -pl langgraph-for-ali-runner
```

Or navigate to the runner module:

```bash
cd langgraph-for-ali-runner
mvn -q -DskipTests spring-boot:run
```

You should see logs that print a simple Graph (START -> hello -> END) and its execution result.

## Reference

- Spring AI Alibaba Graph workflow guide: [`https://java2ai.com/docs/frameworks/graph-core/quick-start`](https://java2ai.com/docs/frameworks/graph-core/quick-start)



