# Student 4 - Jenkins, SonarQube and DevOps Pipeline

## My contribution

- Created the `Jenkinsfile` pipeline: Checkout, Build, Test, SonarQube Analysis, Quality Gate and Package.
- Created `sonar-project.properties` for SonarQube project configuration, test reports and JaCoCo coverage.
- Added an optional multi-stage `Dockerfile` and `.dockerignore`.

## Pipeline flow

```text
GitHub -> Jenkins Checkout -> Maven Build -> JUnit Test ->
SonarQube Analysis -> Quality Gate -> Package JAR
```

## Important Jenkins settings

The names `JDK17`, `Maven` and `SonarQube` in the `Jenkinsfile` must match the
names configured in Jenkins. Change them in the Jenkinsfile if your Jenkins
uses different tool/server names.

## Files uploaded by me

- `Jenkinsfile`
- `sonar-project.properties`
- `Dockerfile`
- `.dockerignore`
- `docs/student-4-jenkins-sonarqube.md`

GitHub: @niharrk2006  Name: ______________________  Roll No.: ______________________
