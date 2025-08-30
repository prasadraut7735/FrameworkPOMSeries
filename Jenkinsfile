pipeline {
    agent any

    stages {
        stage("Build") {
            steps {
                echo "Build the project"
            }
        }
        stage("Run Unit Test") {
            steps {
                echo "Run UTs"
            }
        }
        stage("Run Integration Test") {
            steps {
                echo "Run ITs"
            }
        }
        stage("Deploy to Dev") {
            steps {
                echo "Deploy to Dev"
            }
        }
        stage("Run Sanity Test Cases on Stage") {
            steps {
                echo "Run sanity test cases on Stage"
            }
        }
        stage("Deploy to UAT") {
            steps {
                echo "Deploy to UAT"
            }
        }
        stage("Run Sanity Test Cases on UAT") {
            steps {
                echo "Run sanity test cases on UAT"
            }
        }
        stage("Deploy to Prod") {
            steps {
                echo "Deploy to Prod"
            }
        }
    }
}