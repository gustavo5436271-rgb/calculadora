FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
COPY Calculadora.java CalculadoraTest.java .
RUN javac Calculadora.java CalculadoraTest.java
CMD ["java", "CalculadoraTest"]