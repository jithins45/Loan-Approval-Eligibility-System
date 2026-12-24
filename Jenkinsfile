// Student 4 - Jenkins, SonarQube and DevOps pipeline
// Note: 'JDK 25', 'Maven-3.10' and 'SonarQube-Local' must match the names configured
// in your Jenkins Global Tool Configuration / SonarQube server settings.
// Change these names if your Jenkins uses different names.
// Runs Maven with sh on Linux and bat on Windows.
def runMaven(String args) {
    if (isUnix()) {
        sh "mvn ${args}"
    } else {
        bat "call mvn ${args}"
    }
}

pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                script { runMaven('-B clean compile') }
            }
        }

        stage('Test') {
            steps {
                script { runMaven('-B test') }
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    script {
                        // sonar-maven-plugin 5.x defaults to SonarQube Cloud unless
                        // sonar.host.url is explicitly provided, and reads sonar.*
                        // project metadata from pom.xml.
                        if (isUnix()) {
                            sh '''
                                set -- -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar
                                if [ -n "$SONAR_HOST_URL" ]; then
                                    set -- "$@" "-Dsonar.host.url=$SONAR_HOST_URL"
                                fi
                                TOKEN="${SONAR_TOKEN:-$SONAR_AUTH_TOKEN}"
                                if [ -n "$TOKEN" ]; then
                                    set -- "$@" "-Dsonar.token=$TOKEN"
                                fi
                                mvn "$@"
                            '''
                        } else {
                            bat '''
                                @echo off
                                setlocal
                                set "HOST_ARG="
                                set "TOKEN_ARG="
                                if defined SONAR_HOST_URL set HOST_ARG="-Dsonar.host.url=%SONAR_HOST_URL%"
                                set "TOKEN=%SONAR_TOKEN%"
                                if not defined SONAR_TOKEN set "TOKEN=%SONAR_AUTH_TOKEN%"
                                if defined TOKEN set TOKEN_ARG="-Dsonar.token=%TOKEN%"
                                call mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar %HOST_ARG% %TOKEN_ARG%
                            '''
                        }
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                script { runMaven('-B package -DskipTests') }
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully.'
        }
        failure {
            echo 'Pipeline failed. Check the failed stage log.'
        }
    }
}
