pipeline {
  agent any
  options { timestamps() }

  stages {
    stage('Test on Selenium Grid (Chrome)') {
      steps {
        script {
          // Run Maven inside a Docker container on the same network as your Grid
          docker.image('maven:3.9.8-eclipse-temurin-17').inside('--network jenkins-net') {
            sh 'mvn -B -DGRID_URL=http://selenium-hub:4444/wd/hub test'
          }
        }
      }
    }
  }

  post {
    always {
      junit 'target/surefire-reports/*.xml'
    }
  }
}

