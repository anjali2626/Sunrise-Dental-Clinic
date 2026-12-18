# Build and run the existing plain-Java/JDBC backend.
# Eclipse is used for local development; Docker provides a reproducible cloud runtime.
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app
COPY src ./src
COPY lib ./lib

RUN mkdir -p out \
    && find src -name "*.java" ! -name "*Test.java" -print0 \
       | xargs -0 javac --release 21 -cp "lib/mysql-connector-j-26.7.0.jar" -d out

FROM eclipse-temurin:21-jre

WORKDIR /app
COPY --from=build /app/out ./out
COPY --from=build /app/lib ./lib

ENV PORT=10000
EXPOSE 10000

CMD ["java", "-cp", "out:lib/mysql-connector-j-26.7.0.jar", "com.sunrisedental.server.DentalClinicServer"]
