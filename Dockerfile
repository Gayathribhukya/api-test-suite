FROM maven:3.9-eclipse-temurin-17

WORKDIR /app

# Copy pom first so dependencies are cached between builds
COPY pom.xml .
RUN mvn -B dependency:go-offline

COPY testng.xml .
COPY src ./src

# Run the test suite when the container starts
CMD ["mvn", "-B", "test"]
