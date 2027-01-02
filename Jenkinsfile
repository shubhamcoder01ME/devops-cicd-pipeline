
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

        stage('SonarQube Quality Gate') {
            steps {
                echo 'Checking SonarQube Cloud Quality Gate...'

                withCredentials([
                    string(
                        credentialsId: 'sonarcloud-token',
                        variable: 'SONAR_TOKEN'
                    )
                ]) {
                    sh '''
                        set -eu
                        set +x

                        REPORT_FILE=".scannerwork/report-task.txt"

                        if [ ! -f "$REPORT_FILE" ]; then
                            echo "ERROR: SonarQube analysis report not found."
                            exit 1
                        fi

                        TASK_URL=$(grep '^ceTaskUrl=' "$REPORT_FILE" | cut -d'=' -f2-)

                        if [ -z "$TASK_URL" ]; then
                            echo "ERROR: SonarQube task URL not found."
                            exit 1
                        fi

                        CURL_CONFIG=$(mktemp)
                        chmod 600 "$CURL_CONFIG"
                        trap 'rm -f "$CURL_CONFIG"' EXIT

                        printf 'user = "%s:"\\n' "$SONAR_TOKEN" > "$CURL_CONFIG"

                        echo "Waiting for SonarQube analysis processing..."

                        ANALYSIS_ID=""

                        for i in $(seq 1 30); do

                            RESPONSE=$(curl -fsS --config "$CURL_CONFIG" "$TASK_URL")

                            TASK_STATUS=$(echo "$RESPONSE" | python3 -c \
                                'import sys,json; print(json.load(sys.stdin)["task"]["status"])')

                            if [ "$TASK_STATUS" = "SUCCESS" ]; then
                                ANALYSIS_ID=$(echo "$RESPONSE" | python3 -c \
                                    'import sys,json; print(json.load(sys.stdin)["task"].get("analysisId", ""))')
                                break
                            fi

                            if [ "$TASK_STATUS" = "FAILED" ] || [ "$TASK_STATUS" = "CANCELED" ]; then
                                echo "ERROR: SonarQube analysis processing failed."
                                exit 1
                            fi

                            echo "Analysis still processing... attempt $i/30"
                            sleep 5
                        done

                        if [ -z "$ANALYSIS_ID" ]; then
                            echo "ERROR: SonarQube analysis timed out."
                            exit 1
                        fi

                        echo "Checking Quality Gate result..."

                        GATE_RESPONSE=$(curl -fsS --config "$CURL_CONFIG" \
                            "https://sonarcloud.io/api/qualitygates/project_status?analysisId=$ANALYSIS_ID")

                        GATE_STATUS=$(echo "$GATE_RESPONSE" | python3 -c \
                            'import sys,json; print(json.load(sys.stdin)["projectStatus"]["status"])')

                        echo "SonarQube Quality Gate: $GATE_STATUS"

                        if [ "$GATE_STATUS" != "OK" ]; then
                            echo "QUALITY GATE FAILED. Deployment stopped."
                            exit 1
                        fi

                        echo "QUALITY GATE PASSED. Continuing pipeline."
                    '''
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
