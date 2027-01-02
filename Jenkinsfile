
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
                echo 'Checking out source code from GitHub...'

                git branch: 'main',
                    url: 'https://github.com/shubhamcoder01ME/devops-cicd-pipeline.git'
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building application and running tests...'

                sh 'mvn clean test package'
            }
        }

        stage('SonarQube Cloud Analysis') {
            steps {
                script {
                    def scannerHome = tool 'SonarScanner'

                    withCredentials([
                        string(
                            credentialsId: 'sonarcloud-token',
                            variable: 'SONAR_TOKEN'
                        )
                    ]) {
                        withSonarQubeEnv('SonarQube-Cloud') {
                            withEnv([
                                "SONAR_SCANNER=${scannerHome}/bin/sonar-scanner"
                            ]) {
                                sh '''
                                    set +x

                                    "$SONAR_SCANNER" \
                                    -Dsonar.projectKey="$SONAR_PROJECT_KEY" \
                                    -Dsonar.organization="$SONAR_ORGANIZATION" \
                                    -Dsonar.host.url=https://sonarcloud.io \
                                    -Dsonar.sources=src/main/java \
                                    -Dsonar.java.binaries=target/classes \
                                    -Dsonar.sourceEncoding=UTF-8 \
                                    -Dsonar.exclusions=**/*.js,**/*.css,**/*.html,**/*.jsp \
                                    -Dsonar.token="$SONAR_TOKEN"
                                '''
                            }
                        }
                    }
                }
            }
        }

        stage('Upload WAR to S3') {
            steps {
                echo 'Uploading WAR artifact to AWS S3...'

                sh '''
                    set -e

                    aws s3 cp target/devops-app.war \
                    s3://$S3_BUCKET/Gym-Management/devops-app.war
                '''
            }
        }

        stage('Deploy to Tomcat') {
            steps {
                echo 'Deploying application to Tomcat...'

                sh '''
                    set -e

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
                echo 'Verifying deployed application...'

                sh '''
                    curl -f \
                    --retry 12 \
                    --retry-delay 5 \
                    --retry-connrefused \
                    http://$TOMCAT_HOST:8080/gym/
                '''
            }
        }
    }

    post {
        success {
            archiveArtifacts(
                artifacts: 'target/*.war',
                fingerprint: true
            )

            echo 'SUCCESS: CI/CD Pipeline completed!'
        }

        failure {
            echo 'FAILURE: Check the failed stage in Jenkins Console Output.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
