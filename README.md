Mid TERM EXAM OF WEBTECH 

Student :  NUWOKWIZERWA Jean Romeo
Student Id : 27671

Lecturer: Patrick DUSHIMIMANA

## About

This a Rest Api for managing imported goods and their taxes . It keeps Track of importer, customs Officers , inspection bays , product categories , import declarations and tax assessments.  A declaration goes through SUBMITTED , UNDER_ASSESSMENT, CLEARED OR REJECTED, and a tax assessment can only  be created for a Cleared Declaration.

@Build with 

- Java 21
- Spring Boot (Spring web, Spring Data JPA )
- PostgreSQL 
- Gradle

# How  to run 

1. Install java 21 and PostgreSQL
2. Create an emppty database:
   ```sql
   CREATE DATABSE import_product_tax_db;
   ```
3. Open `src/main/resources/applicatio.properties` and set your own PostgreSQL username and password 

``` properties
spring.datasource.url=jdbc:postgresql://localhost:5432/import_product_tax_db
spring.datasource.username=romeo
spring.datasource.password=romeo123
server.port=8082
spring.jpa.hibernate.ddl-auto=update

