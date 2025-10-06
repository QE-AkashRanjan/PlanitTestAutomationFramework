pipeline {
  agent any

  stages {
    stage('Checkout') {
      steps {
        git 'https://github.com/QE-AkashRanjan/PlanitTestAutomationFramework.git'
      }
    }

    stage('Build') {
      steps {
        sh 'mvn clean compile'
      }
    }

    stage('Test') {
      steps {
        sh 'mvn test'
      }
    }

    stage('Report') {
      steps {
        publishHTML([
          reportDir: './reports',
          reportFiles: 'cucumber-html-report.html',
          reportName: 'Cucumber Report',
          keepAll: true,
          alwaysLinkToLastBuild: true,
          allowMissing: true
        ])
      }
    }
  }

  post {
    always {
      archiveArtifacts artifacts: '**/screenshots/*.png', allowEmptyArchive: true
    }
  }
}