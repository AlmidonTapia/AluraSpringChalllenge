# Configuración específica para MariaDB

## Comandos SQL para configurar MariaDB

### 1. Crear la base de datos
```sql
CREATE DATABASE IF NOT EXISTS foro_hub 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;
```

### 2. Crear usuario específico (opcional, recomendado para producción)
```sql
CREATE USER 'foro_user'@'localhost' IDENTIFIED BY 'foro_password';
GRANT ALL PRIVILEGES ON foro_hub.* TO 'foro_user'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Verificar que MariaDB esté ejecutándose
```bash
# Windows
net start mariadb

# Linux/Mac
sudo systemctl start mariadb
# o
brew services start mariadb
```

## Diferencias con MySQL

- **Driver**: Usamos `org.mariadb.jdbc.Driver`
- **URL**: `jdbc:mariadb://localhost:3306/foro_hub`
- **Dialecto**: `org.hibernate.dialect.MariaDBDialect`

## Configuración alternativa de application.properties

Si tienes credenciales diferentes, puedes usar:

```properties
# Para usuario personalizado
spring.datasource.username=foro_user
spring.datasource.password=foro_password

# Para puerto diferente
spring.datasource.url=jdbc:mariadb://localhost:3307/foro_hub?createDatabaseIfNotExist=true&serverTimezone=UTC
```

## Verificación de conexión

Para verificar que la conexión funciona, puedes ejecutar:

```sql
SELECT VERSION();
```

Debería mostrar algo como: `10.x.x-MariaDB`
