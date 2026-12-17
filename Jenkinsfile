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
                    powershell '''
                        $pair = "$($env:TOMCAT_USER):$($env:TOMCAT_PASS)"
                        $bytes = [System.Text.Encoding]::ASCII.GetBytes($pair)
                        $encoded = [Convert]::ToBase64String($bytes)

                        $headers = @{
                            Authorization = "Basic $encoded"
                        }

                        $war = "target/student-login-0.0.1-SNAPSHOT.war"

                        $uri = "http://localhost:2028/manager/text/deploy?path=/student-login-0.0.1-SNAPSHOT&update=true"

                        $response = Invoke-WebRequest `
                            -Uri $uri `
                            -Method Put `
                            -InFile $war `
                            -Headers $headers

                        Write-Host $response.Content

                        if ($response.Content -notmatch "^OK") {
                            throw "Tomcat deployment failed"
                        }
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'BUILD AND DEPLOYMENT SUCCESSFUL!'
        }

        failure {
            echo 'BUILD OR DEPLOYMENT FAILED!'
        }
    }
}