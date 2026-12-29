# syntax=docker/dockerfile:1

# ---------- Stage 1: build ----------
# Usa uma imagem com JDK completo para compilar o projeto Kotlin/Gradle.
FROM eclipse-temurin:21-jdk AS build
WORKDIR /workspace

# Copia primeiro apenas os arquivos do wrapper/build do Gradle, para aproveitar
# o cache de camadas do Docker quando só o código-fonte muda.
COPY gradlew gradlew.bat ./
COPY gradle gradle
COPY build.gradle.kts settings.gradle.kts ./
RUN chmod +x gradlew

# Agora copia o código-fonte e gera o jar executável (bootJar), pulando os testes
# para acelerar o build da imagem.
COPY src src
RUN ./gradlew --no-daemon clean bootJar -x test

# ---------- Stage 2: runtime ----------
# Imagem final, menor, só com o jar já compilado (sem o Gradle/código-fonte).
FROM eclipse-temurin:21-jdk AS runtime
WORKDIR /app

# Traz apenas o jar gerado no stage de build.
COPY --from=build /workspace/build/libs/*.jar app.jar

# Porta da aplicação (Spring Boot).
EXPOSE 8080
# Porta do agente de debug remoto (JDWP), usada pelo IntelliJ para anexar o debugger.
EXPOSE 5005

# Inicia a aplicação com o agente JDWP habilitado:
#   server=y        -> a JVM atua como servidor de debug, aceitando conexões
#   suspend=n        -> a aplicação inicia normalmente, sem esperar o debugger conectar
#   address=*:5005   -> escuta em todas as interfaces na porta 5005
ENTRYPOINT ["java", \
  "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=*:5005", \
  "-jar", "app.jar"]
