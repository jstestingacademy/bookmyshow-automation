pipeline {
    agent any
    stages {
        stage('Build') {
            steps {
                sh 'mvn clean test'
            }
        }
        stage('Publish Report') {
            steps {
                publishHTML(target: [
                    reportDir: 'reports',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'Automation Report'
                ])
            }
        }
    }
}
