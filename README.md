# Bakverkstan - Bageri Webbshop API

En skalbar RESTful webbapplikation byggd med Spring Boot och driftsatt på AWS.

## Live Demo

- **API:** http://bageri-alb-2133158528.eu-north-1.elb.amazonaws.com/api/products
- **Swagger UI:** http://bageri-alb-2133158528.eu-north-1.elb.amazonaws.com/swagger-ui/index.html

## Teknologier

- **Backend:** Spring Boot 4.0.5 (Java 21)
- **Databas:** PostgreSQL (Amazon RDS)
- **ORM:** Spring Data JPA / Hibernate
- **Dokumentation:** SpringDoc OpenAPI (Swagger)
- **Byggverktyg:** Maven

## AWS-infrastruktur

| Tjänst | Användning |
|--------|-----------|
| Amazon EC2 | Kör Spring Boot-applikationen |
| Amazon RDS | Hanterad PostgreSQL-databas |
| Elastic Load Balancer | Fördelar trafik mellan instanser |
| Auto Scaling Group | Automatisk skalning (min: 1, max: 4) |

## API Endpoints

### Produkter
| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| GET | /api/products | Hämta alla produkter |
| GET | /api/products/{id} | Hämta en produkt |
| POST | /api/products | Skapa ny produkt |
| DELETE | /api/products/{id} | Ta bort en produkt |

### Beställningar
| Metod | Endpoint | Beskrivning |
|-------|----------|-------------|
| GET | /api/orders | Hämta alla beställningar |
| GET | /api/orders/{id} | Hämta en beställning |
| GET | /api/orders/customer/{email} | Beställningar per kund |
| POST | /api/orders | Skapa ny beställning |
| PATCH | /api/orders/{id}/status | Uppdatera status |

## Kör lokalt

### Förutsättningar
- Java 21
- Docker

### Starta databasen
```bash
docker compose up -d
```

### Sätt miljövariabler
```bash
export DB_HOST=localhost
export DB_PORT=58138
export DB_NAME=bageri
export DB_USER=root
export DB_PASSWORD=password
```

### Starta applikationen
```bash
./mvnw spring-boot:run
```

### Öppna Swagger
```
http://localhost:8080/swagger-ui/index.html
```

## Projektstruktur

```
src/main/java/com/bakverkstan/bageri/
├── controller/
│   ├── ProductController.java
│   └── OrderController.java
├── service/
│   ├── ProductService.java
│   └── OrderService.java
├── repository/
│   ├── ProductRepository.java
│   └── OrderRepository.java
├── model/
│   ├── Product.java
│   └── Order.java
└── BageriApplication.java
```

## Säkerhet

- Miljövariabler används för all känslig konfiguration
- Separata Security Groups för EC2, RDS och Load Balancer
- Databasen är aldrig direkt åtkomlig från internet
