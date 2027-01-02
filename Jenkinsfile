
pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3.8.4'
    }

    environment {
        S3_BUCKET = 'gym-management-artifacts-unique'
        TOMCAT_HOST = '172.31.34.40'
        SONAR_PROJECT_KEY = 'shubhamcoder01ME_devops-cicd-pipeline'
        SONAR_ORGANIZATION = 'shubhamcoder01me'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/shubhamcoder01ME/devops-cicd-pipeline.git'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean test package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Cloud') {
                    sh '''
                        sonar-scanner \
                        -Dsonar.projectKey=$SONAR_PROJECT_KEY \
                        -Dsonar.organization=$SONAR_ORGANIZATION \
                        -Dsonar.host.url=https://sonarcloud.io \
                        -Dsonar.sources=src \
                        -Dsonar.java.binaries=target/classes \
                        -Dsonar.sourceEncoding=UTF-8
                    '''
                }
            }
        }

        stage('Upload WAR to S3') {
            steps {
                sh '''
                    aws s3 cp target/devops-app.war \
                    s3://$S3_BUCKET/Gym-Management/devops-app.war
                '''
            }
        }

        stage('Deploy to Tomcat') {
            steps {
                sh '''
                    scp -i /var/lib/jenkins/.ssh/tomcat_deploy \
                    -o StrictHostKeyChecking=accept-new \
                    target/devops-app.war \
                    deploy@$TOMCAT_HOST:/home/deploy/

                    ssh -i /var/lib/jenkins/.ssh/tomcat_deploy \
                    -o StrictHostKeyChecking=accept-new \
                    deploy@$TOMCAT_HOST \
                    'mv /home/deploy/devops-app.war /opt/tomcat/webapps/gym.war'
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                sh '''
                    sleep 15
                    curl -f http://$TOMCAT_HOST:8080/gym/
                '''
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.war',
                             fingerprint: true
            echo 'CI/CD Pipeline completed successfully!'
        }

        failure {
            echo 'CI/CD Pipeline failed. Check the stage logs.'
        }
    }
}
