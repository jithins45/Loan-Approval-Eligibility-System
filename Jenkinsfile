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
                    // Explicitly bind the SonarQube token from Jenkins credentials
                    // (Secret text, ID: sonar-token). withSonarQubeEnv alone only
                    // injects a token if one is selected in the server config,
                    // which caused the 'not authorized' analysis failure.
                    withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                        script {
                            if (isUnix()) {
                                sh '''
                                    HOST_ARG=""
                                    if [ -n "$SONAR_HOST_URL" ]; then
                                        HOST_ARG="-Dsonar.host.url=$SONAR_HOST_URL"
                                    fi
                                    mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar $HOST_ARG "-Dsonar.token=$SONAR_TOKEN"
                                '''
                            } else {
                                bat '''
                                    @echo off
                                    setlocal
                                    set "HOST_ARG="
                                    if defined SONAR_HOST_URL set HOST_ARG="-Dsonar.host.url=%SONAR_HOST_URL%"
                                    call mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar %HOST_ARG% "-Dsonar.token=%SONAR_TOKEN%"
                                '''
                            }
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
