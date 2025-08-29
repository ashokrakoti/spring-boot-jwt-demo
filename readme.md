All set! Grab the full runnable project here:

📦 [Download jwt-auth-springboot-full.zip](sandbox:/mnt/data/jwt-auth-springboot-full.zip)

### What’s inside

* Spring Boot **2.7.9**, Java **11**
* H2 in-memory DB (+ `/h2-console`)
* Manual JWT auth with **jjwt 0.11.5**
* Custom filter + security config
* User registration & login
* Role-based auth (`ROLE_READ`, `ROLE_WRITE`)
* Sample data:

    * Users: `admin/password` (read+write), `reader/password` (read only)
    * One sample `Record`

### Run it

```bash
unzip jwt-auth-springboot-full.zip
cd jwt-auth-springboot-full
./mvnw spring-boot:run   # or: mvn spring-boot:run
```

### Test quickly

1. Login → get token

```bash
curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password"}'
```

2. Use token

```bash
TOKEN=eyJ...  # paste token from step 1
curl -H "Authorization: Bearer $TOKEN" http://localhost:8080/api/records
```

3. Try write with `admin` and see `403` with `reader`.

Want me to add a README.md and Postman collection to the zip too?
