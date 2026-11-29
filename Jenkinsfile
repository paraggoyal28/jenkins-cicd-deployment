pipeline {
    agent any
    tools {
        jdk 'jdk-21'
        maven 'maven-3'
    }

    environment {
        DEPLOY_DIR='/opt/apps/jenkins-cicd-demo'
        JAR_NAME='jenkins-cicd-demo-1.0.0-SNAPSHOT.jar'
    }

    stages {
        stage('Build & Test (CI)') {
            steps {
                sh '''
                    echo "PATH=$PATH"
                    which mvn || true
                    mvn -version
                    mvn clean package
                '''
            }
        }
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test (CI)') {
            steps {
                // Runs, validates, compile, test-compile, test, and package
                sh 'mvn clean package'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: "target/${JAR_HOME}", fingerprint: true
            }
        }
        stage('Auto-Deploy (CD)') {
            when {
                branch 'main'
            }
            steps {
                sh """
                    mkdir -p ${DEPLOY_DIR}
                    cp target/${JAR_HOME} ${DEPLOY_DIR}/app.jar

                    # Stop previous instance if running
                    if [ -f ${DEPLOY_DIR}/app.pid ]; then
                        OLD_PID=\$(cat ${DEPLOY_DIR}/app.pid)
                        kill \$OLD_PID 2>/dev/null || true
                        sleep 2
                    fi

                    # Start new version in background and record PID
                    nohup java -jar ${DEPLOY_DIR}/app.jar > ${DEPLOY_DIR}/app.log 2>&1 &
                    echo \$1 > ${DEPLOY_DIR}/app.pid
                """
            }
        }
    }
    post {
        success {
            echo "Pipeline succeeded: build, tested, and deployed ${JAR_NAME}"
        }
        failure {
            echo "Pipeline failed: check console output and test reports."
        }
    }
}