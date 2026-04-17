FROM maven:3.9.4-eclipse-temurin-21-alpine

# Set the working directory in the container to /app where the application code will be copied. This is the directory where all subsequent commands will be executed.
WORKDIR /app

# First copy the Maven wrapper and pom.xml to leverage Docker layer caching for dependencies
COPY .mvn/ .mvn

# The mvnw script is needed to run the Maven wrapper, and pom.xml is needed to resolve dependencies
COPY mvnw pom.xml ./

# Pre-resolve dependencies (pull everything)
RUN ./mvnw -B dependency:resolve-plugins dependency:resolve

# This will download all dependencies and plugins, so that subsequent builds will be faster if the source code changes but the dependencies do not.
RUN ./mvnw dependency:go-offline

# Now copy the rest of the source code, which is less likely to change as frequently as dependencies and plugins. This way, if you change your source code, you won't have to re-download all dependencies.
COPY src ./src

# Finally, run the application using the Maven wrapper. This will compile the code and start the Spring Boot application.
CMD ["./mvnw", "spring-boot:run"]
