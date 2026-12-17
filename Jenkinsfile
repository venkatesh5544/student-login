pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting source code from GitHub'
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building Student Login application'
                bat 'mvn clean verify'
            }
        }

        stage('Archive WAR') {
            steps {
                archiveArtifacts artifacts: 'target/*.war',
                                 fingerprint: true
            }
        }

        stage('Deploy to Tomcat 2028') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'tomcat102-credentials',
                    usernameVariable: 'TOMCAT_USER',
                    passwordVariable: 'TOMCAT_PASS'
                )]) {
                    bat '''
                        curl.exe -f -u "%TOMCAT_USER%:%TOMCAT_PASS%" ^
                        -T target/student-login-0.0.1-SNAPSHOT.war ^
                        "http://localhost:2028/manager/text/deploy?path=/student-login-0.0.1-SNAPSHOT&update=true"
                    '''
                }
            }
        }

        stage('Health Check') {
            steps {
                echo 'Checking Student Login application health'
                bat '''
                    curl.exe -f -L --silent --show-error ^
                    --retry 10 --retry-delay 3 --retry-connrefused ^
                    "http://localhost:2028/student-login-0.0.1-SNAPSHOT/login" ^
                    -o NUL
                '''
                echo 'HEALTH CHECK PASSED!'
            }
        }
    }

    post {
        success {
            echo 'BUILD, DEPLOYMENT AND HEALTH CHECK SUCCESSFUL!'
        }

        failure {
            echo 'BUILD OR DEPLOYMENT FAILED!'
        }
    }
}