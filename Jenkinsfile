pipeline {
    agent any

    tools {
        maven 'M3'
    }

    stages {
        stage('1. Lay Code') {
            steps {
                checkout scm
            }
        }
        stage('2. Chay JUnit Test') {
            steps {
                bat 'mvn clean test'
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/*.xml'
        }
    }
}