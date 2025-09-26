# Builder Pattern in Java – Report Example

---

This project demonstrates the **Builder Pattern** in Java. 
Represents a report with metadata and export options (JSON/CSV) using the Jackson library.
Builder Pattern is a creational design pattern for constructing complex objects step by step by chaining.
---
## Useful links: 

- [Jackson CSV Serialization and Deserialization from the Ground Up](https://sigpwned.com/2024/12/15/jackson-csv-serialization-and-deserialization-from-the-ground-up/)
- [Convert Java Objects to JSON with Jackson](https://mkyong.com/java/convert-java-objects-to-json-with-jackson/)
- [writing-csv-with-jackson](https://cowtowncoder.medium.com/writing-csv-with-jackson-204fdb3c9dac)
- [design-patterns/builder](https://refactoring.guru/design-patterns/builder)

---

## Needed dependencies for using Jackson


```xml

    <dependencies>
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>2.20.0</version>
        </dependency>
        <dependency>
            <groupId>com.fasterxml.jackson.datatype</groupId>
            <artifactId>jackson-datatype-jsr310</artifactId>
            <version>2.19.2</version>
        </dependency>
        <dependency>
            <groupId>com.fasterxml.jackson.dataformat</groupId>
            <artifactId>jackson-dataformat-csv</artifactId>
            <version>2.13.0</version>
        </dependency>
    </dependencies>

```

---