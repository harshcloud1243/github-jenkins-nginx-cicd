pipeline {

    agent any

    stages {

        stage('Git Clone') {
            steps {
                echo 'Cloning GitHub Repository'
                checkout scm
            }
        }

        stage('Deploy to Nginx') {
            steps {
                echo 'Deploying Website'

                sh '''
                cp index.html /var/www/html/index.html
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                sh 'test -f /var/www/html/index.html'
                echo 'Deployment Successful!'
            }
        }
    }
}