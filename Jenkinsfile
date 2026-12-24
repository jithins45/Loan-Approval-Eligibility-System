// Student 4 - Jenkins, SonarQube and DevOps pipeline
// Note: 'JDK17', 'Maven' and 'SonarQube' must match the names configured
// in your Jenkins Global Tool Configuration / SonarQube server settings.
// Change these names if your Jenkins uses different names.
// Runs Maven with sh on Linux and bat on Windows.
def runMaven(String args) {
    if (isUnix()) {
        sh "mvn ${args}"
    } else {
        bat "mvn ${args}"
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
                    // Pass the SonarQube token explicitly from Jenkins credentials
                    // (Secret text, ID: sonar-token) so the scanner is authorised
                    // even if the SonarQube server config has no token selected.
                    withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                        script {
                            if (isUnix()) {
                                sh 'mvn -B sonar:sonar -Dsonar.projectKey=loan-approval-eligibility-system -Dsonar.projectName="Loan Approval Eligibility System" -Dsonar.token=$SONAR_TOKEN'
                            } else {
                                bat 'mvn -B sonar:sonar -Dsonar.projectKey=loan-approval-eligibility-system -Dsonar.projectName="Loan Approval Eligibility System" -Dsonar.token=%SONAR_TOKEN%'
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
