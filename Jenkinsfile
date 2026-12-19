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

        stage('Deploy to AWS EC2') {
            steps {
                sshagent(credentials: ['ec2-tomcat-ssh']) {
                    bat '''
                        scp -o StrictHostKeyChecking=no target\\student-login-0.0.1-SNAPSHOT.war ec2-user@3.107.79.108:/home/ec2-user/deploy/

                        ssh -o StrictHostKeyChecking=no ec2-user@3.107.79.108 "sudo cp /home/ec2-user/deploy/student-login-0.0.1-SNAPSHOT.war /var/lib/tomcat10/webapps/"

                        ssh -o StrictHostKeyChecking=no ec2-user@3.107.79.108 "sudo systemctl restart tomcat10"
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Student Login deployed successfully to AWS EC2 Tomcat!'
        }

        failure {
            echo 'AWS EC2 deployment failed!'
        }
    }
}