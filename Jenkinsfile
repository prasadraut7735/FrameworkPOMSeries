pipeline{
	agent any
	
	stages{
		stage("build"){
			steps{
				echo("build the project")
			}
		}
		stage("Run unit test"){
			steps{
				echo("run UTs")
			}
		}
		stage("Run integration test"){
			step{
				echo("run ITs")
			}
		}
		stage("Deploy to dev"){
			step{
				echo("deploy to dev")
			}
		}
		stage("Run sanity test cases on stage"){
			step{
				echo("run sanity test cases on stage")
			}
		}
		stage("Deploy to UAT"){
			step{
				echo("deploy to UAT")
			}
		}
		stage("Run sanity test cases on UAT"){
			step{
				echo("run sanity test cases on UAT")
			}
		}
		stage("Deploy to Prod"){
			step{
				echo("deploy to Prod")
			}
		}		
	}
}