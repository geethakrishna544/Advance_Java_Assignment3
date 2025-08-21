# Assignment 3 - E-commerce Product Management (Console, Java 11, Hibernate 5)

**How to build & run**

```bash
mvn clean package
java -jar target/ecom-console-1.0.0-jar-with-dependencies.jar
```

**Default admin:** `admin` / `admin123`

**Features**
- Hibernate 5 + H2 (file db at `./data/ecom_console_db`)
- Login (HQL validation)
- Product CRUD
- File system image storage (config in `src/main/resources/app.properties`)
- Limits: 1 MB per image, 10 MB total (configurable)
- No raw SQL, only HQL via DAO layer
- Console validations & exceptions

**Config**
- `uploads.dir`: where images are copied (default `uploads` next to the jar)
- `max.single.bytes`: per image limit
- `max.total.bytes`: total limit for all product images

**Notes**
- Demo stores plaintext passwords for simplicity, replace with hashing in real usage.
```
