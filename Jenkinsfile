pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }

    parameters {
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run Chrome without a window')
        choice(name: 'SUITE', choices: ['smoke.xml', 'testng.xml'], description: 'Which suite to run')
    }

    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { bat 'mvn -B clean test-compile' }
        }
        stage('Test') {
            steps { bat "mvn -B test -Dsuite.file=${params.SUITE} -Dheadless=${params.HEADLESS}" }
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