# Creating a new MySQL user
1. Login as root from MySQL command line (or command prompt if MySQL is in path):  
(Enter password when prompted)  
You should then see the `mysql>` prompt.
```cmd
mysql -u root -p
```
2. Create a database:  
```spring.datasource.url=jdbc:mysql://localhost:3306/<database>```   
create database (and verify existence):  
```sql
CREATE DATABASE IF NOT EXISTS <database>;
SHOW DATABASES; 
```   
3. Select the database"
```sql
USE <database>;
```

## Create a dedicated user for Spring
1. Create user:
```sql
CREATE USER '<spring_user>'@'localhost'
IDENTIFIED BY '<your_password>';
```
2. Grant (and verify) permissions on the database:
```sql
GRANT ALL PRIVILEGES ON <database>.*
TO '<spring_user>'@'localhost';
SHOW GRANTS FOR '<spring_user>'@'localhost';
```
## Test the MySQL user independently
1. Exit root session:
```EXIT;```
2. Login to your account:   
```
mysql -u <spring_user> -p -h localhost -P 3306 <database>
```
3. Look for databases:  
(you should see the database in which case you can create test tables to check privileges)
```sql
SELECT DATABASE();
```




