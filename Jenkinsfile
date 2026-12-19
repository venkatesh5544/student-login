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
                powershell '''
                    $war = Get-ChildItem "target\\*.war" | Select-Object -First 1

                    if (-not $war) {
                        throw "WAR file not found"
                    }

                    $webapps = "C:\\Program Files\\Apache Software Foundation\\Tomcat 10.1_Tomcat101\\webapps"

                    Copy-Item $war.FullName "$webapps\\student-login-0.0.1-SNAPSHOT.war" -Force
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