pipeline {
    agent any

    stages {
        stage('1. Checkout') {
            steps {
                echo 'Da tai ma nguon tu GitHub thanh cong!'
            }
        }
        stage('2. Compile') {
            steps {
                echo 'Dang bien dich ma nguon Java...'
                bat 'if not exist build mkdir build'
                bat 'javac -d build App.java Apptest.java'
            }
        }
        stage('3. Unit Test') {
            steps {
                echo 'Dang chay kiem thu tu dong...'
                bat 'java -cp build Apptest'
            }
        }
        stage('4. Package (.jar)') {
            steps {
                echo 'Dang dong goi thanh file thuc thi app.jar...'
                bat 'jar cfe app.jar App -C build .'
            }
        }
        stage('5. Run App') {
            steps {
                echo 'Chay thu file app.jar vua dong goi:'
                bat 'java -jar app.jar'
            }
        }
    }

    post {
        success {
            echo 'PIPELINE THANH CONG! Luu tru file app.jar len Jenkins...'
            archiveArtifacts artifacts: 'app.jar', fingerprint: true
        }
        failure {
            echo 'PIPELINE THAT BAI! Da chan dong goi de bao ve he thong.'
        }
    }
}