pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
               git branch: 'main', url: 'https://github.com/kiruthika-2506/payroll-system1.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean install'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t payroll-app .'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker run -d -p 9090:8080 payroll-app'
            }
        }
    }
}