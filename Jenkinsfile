pipeline {
    agent {
        label 'windows-tomcat'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Deploy') {
            steps {
                bat '''
                    if not exist "target\\student-login-0.0.1-SNAPSHOT.war" (
                        echo WAR file not found!
                        exit /b 1
                    )

                    copy /Y "target\\student-login-0.0.1-SNAPSHOT.war" "C:\\Program Files\\Apache Software Foundation\\Tomcat 10.1_Tomcat101\\webapps\\student-login-0.0.1-SNAPSHOT.war"

                    if errorlevel 1 exit /b 1
                '''
            }
        }
    }

    post {
        success {
            echo 'Student Login deployment successful!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}