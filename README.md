# Spring Boot In-Memory Authentication API

Project ini menggunakan Java 17 dan Spring Boot untuk implementasi sederhana user authentication tanpa database.

## Fitur

- Register user menggunakan `email` dan `password`
- Login user menggunakan `email` dan `password`
- Penyimpanan data akun di memori (`ConcurrentHashMap`)
- Password dienkripsi dengan BCrypt
- Validasi input email dan password
- Error handling dengan pesan yang jelas
- Swagger UI untuk mencoba API secara interaktif

## Menjalankan Project

Pastikan sudah ter-install:

- JDK 17
- Maven 3.9+

Jalankan:

```bash
mvn spring-boot:run
```

## Swagger

Setelah aplikasi jalan, buka salah satu URL berikut:

- [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) (redirect otomatis)

## API Endpoint

### 1) Register User

- Method: `POST`
- Path: `/register`
- Content-Type: `application/x-www-form-urlencoded`
- Body:
  - `email=test@example.com`
  - `password=mypassword`
- Success response:
  - `User registered successfully.`

### 2) Login User

- Method: `POST`
- Path: `/login`
- Content-Type: `application/x-www-form-urlencoded`
- Body:
  - `email=test@example.com`
  - `password=mypassword`
- Success response:
  - `Login successful.`
