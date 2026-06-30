# mini-jira

Spring Boot tabanlı, mikroservis mimarisiyle yazılmış basit bir görev/iş takip (Jira benzeri) uygulaması.

## Mimari

| Modül | Port | Açıklama |
|-------|------|----------|
| `eureka-server` | 8761 | Service discovery (Netflix Eureka) |
| `api-gateway` | 8080 | Spring Cloud Gateway — istekleri servislere yönlendirir |
| `user-service` | 8081 | Kullanıcı ve oylama (vote) yönetimi |
| `task-service` | 8082 | Görev (task) yönetimi |

- Servisler birbirini **OpenFeign** ile çağırır.
- Veritabanı: **PostgreSQL** (Supabase ile test edilmiştir).
- Gateway route'ları: `/api/users/**` → user-service, `/api/tasks/**` → task-service.

## Gereksinimler

- Java 17+
- Maven (her modülde `mvnw` wrapper mevcut)
- Erişilebilir bir PostgreSQL veritabanı

## Konfigürasyon (önemli)

Veritabanı bilgileri koda gömülü **değildir**; ortam değişkenlerinden okunur.
`user-service` ve `task-service` çalıştırılmadan önce aşağıdaki değişkenler set edilmelidir:

| Değişken | Açıklama |
|----------|----------|
| `DB_URL` | JDBC bağlantı adresi, örn. `jdbc:postgresql://localhost:5432/postgres?sslmode=require` |
| `DB_USERNAME` | Veritabanı kullanıcı adı |
| `DB_PASSWORD` | Veritabanı şifresi |

> Not: Her iki servis kendi veritabanını kullanır. Farklı veritabanları kullanacaksanız, her servisi kendi env değerleriyle başlatın.

### Örnek (PowerShell)

```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5432/postgres?sslmode=require"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "your-password"
```

### Örnek (bash)

```bash
export DB_URL="jdbc:postgresql://localhost:5432/postgres?sslmode=require"
export DB_USERNAME="postgres"
export DB_PASSWORD="your-password"
```

## Çalıştırma

Servisleri şu sırayla başlatın (her biri ayrı terminalde):

```bash
# 1) Service discovery
cd eureka-server && ./mvnw spring-boot:run

# 2) Gateway
cd api-gateway && ./mvnw spring-boot:run

# 3) Kullanıcı servisi (env değişkenleri set edilmiş olmalı)
cd user-service && ./mvnw spring-boot:run

# 4) Görev servisi (env değişkenleri set edilmiş olmalı)
cd task-service && ./mvnw spring-boot:run
```

Başlatma sonrası:

- Eureka paneli: http://localhost:8761
- API isteklerini gateway üzerinden yapın: http://localhost:8080/api/users/... , http://localhost:8080/api/tasks/...