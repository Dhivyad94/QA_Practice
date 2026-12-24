pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }

    parameters {
        booleanParam(name: 'HEADLESS', defaultValue: true,
                     description: 'Run Chrome without a window')
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { bat 'mvn -B clean test-compile' }
        }
        stage('Test') {
            steps { bat "mvn -B test -Dheadless=${params.HEADLESS}" }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'reports/**, screenshots/**', allowEmptyArchive: true
        }
        success { echo 'Pipeline passed' }
        failure { echo 'Pipeline failed' }
    }
}