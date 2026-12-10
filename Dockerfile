FROM eclipse-temurin:21-jdk
ADD target/ecommerce.jar ecommerce.jar

ENTRYPOINT ["java","-jar","/ecommerce.jar"]