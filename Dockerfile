# Use Google's official minimal Java 21 runtime image
FROM gcr.io/distroless/java21-debian13:latest

# Set the working directory inside the container
WORKDIR /app

# Copy your pre-built jar file directly from your local project target
# (Adjust 'target/*.jar' to 'build/libs/*.jar' if using Gradle)
COPY mesg-0.0.1-SNAPSHOT.jar app.jar

# Expose Cloud Run's expected port
EXPOSE 8080

# Run the jar file directly
CMD ["app.jar"]
