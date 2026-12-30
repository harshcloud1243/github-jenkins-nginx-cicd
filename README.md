# GitHub to Jenkins Pipeline to Nginx Deployment

## Project Overview

This project demonstrates how to deploy a static HTML website on an Nginx web server using Jenkins Pipeline and GitHub.

The HTML and Groovy files are created in VS Code, pushed to GitHub, and deployed to the Nginx web server through Jenkins Pipeline.

## Architecture

```text
Developer
    |
    v
VS Code
    |
    v
GitHub Repository
    |
    v
Jenkins Pipeline
    |
    v
AWS EC2 (Nginx Server)
    |
    v
Web Browser
```

## Technologies Used

- AWS EC2
- Ubuntu Linux
- Visual Studio Code
- Git
- GitHub
- Jenkins
- Jenkins Pipeline Plugin
- Groovy
- Nginx
- HTML

## Project Structure

```text
nginx-deployment/
│
├── index.html
├── myscript.groovy
└── README.md
```

## Step 1: Create HTML File

Created `index.html` in VS Code.

```html
<!DOCTYPE html>
<html>
<head>
    <title>My DevOps Project</title>
</head>
<body>

    <h1>Hello Harsh!</h1>

    <h2>Welcome to My Website</h2>

    <p>Successfully Deployed Using Jenkins Pipeline.</p>

</body>
</html>
```

## Step 2: Create Jenkins Pipeline Script

Created `myscript.groovy` to automate the deployment process.

```groovy
pipeline {

    agent any

    stages {

        stage('Git Clone') {
            steps {
                echo 'Cloning GitHub Repository'
                checkout scm
            }
        }

        stage('Deploy to Nginx') {
            steps {
                echo 'Deploying Website'

                sh '''
                cp index.html /var/www/html/index.html
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                sh 'test -f /var/www/html/index.html'
                echo 'Deployment Successful!'
            }
        }
    }
}
```

## Step 3: Push Project to GitHub

Created a GitHub repository named:

`nginx-deployment`

Executed the following Git commands in VS Code Terminal:

```bash
git init
git add .
git commit -m "Nginx deployment project"
git branch -M main
git remote add origin YOUR_GITHUB_REPOSITORY_URL
git push -u origin main
```

## Step 4: Install and Configure Nginx on AWS EC2

Connected to the Ubuntu EC2 instance.

Updated the package list:

```bash
sudo apt update
```

Installed Nginx:

```bash
sudo apt install nginx -y
```

Started Nginx:

```bash
sudo systemctl start nginx
```

Enabled Nginx:

```bash
sudo systemctl enable nginx
```

Checked Nginx status:

```bash
sudo systemctl status nginx
```

## Step 5: Configure Deployment Permissions

Added Jenkins user to the www-data group:

```bash
sudo usermod -aG www-data jenkins
```

Configured Nginx web directory permissions:

```bash
sudo chown -R root:www-data /var/www/html
sudo chmod -R 775 /var/www/html
```

Restarted Jenkins:

```bash
sudo systemctl restart jenkins
```

## Step 6: Configure AWS Security Group

Configured the following inbound rules:

| Type | Port |
|---|---|
| SSH | 22 |
| HTTP | 80 |
| Custom TCP (Jenkins) | 8080 |

## Step 7: Install Jenkins Plugins

Opened Jenkins Dashboard.

Navigated to:

Manage Jenkins → Plugins

Checked/installed the following plugins:

- Pipeline
- Git
- Git Client

## Step 8: Create Jenkins Pipeline Job

Created a new Jenkins Job:

`Nginx-Deployment`

Selected:

`Pipeline`

Configured Pipeline settings:

| Configuration | Value |
|---|---|
| Definition | Pipeline script from SCM |
| SCM | Git |
| Repository URL | GitHub Repository URL |
| Branch | */main |
| Script Path | myscript.groovy |

Saved the configuration.

## Step 9: Execute Jenkins Pipeline

Opened the Jenkins Pipeline Job.

Clicked:

`Build Now`

Checked the Console Output.

The pipeline executed the following stages:

1. Git Clone
2. Deploy to Nginx
3. Verify Deployment

All stages completed successfully.

## Step 10: Verify Website in Browser

Opened the EC2 Public IP in the browser:

```text
http://YOUR_EC2_PUBLIC_IP
```

Successfully displayed the deployed HTML website.

### Expected Output

```text
Hello Harsh!

Welcome to My Website

Successfully Deployed Using Jenkins Pipeline.
```

## Step 11: Test Website Update

Updated the HTML heading in VS Code:

```html
<h1>Hello Harsh - DevOps Engineer!</h1>
```

Pushed the updated code to GitHub:

```bash
git add .
git commit -m "Updated website"
git push
```

Opened Jenkins and clicked Build Now again.

After a successful build, refreshed the browser and verified the updated website.

## Project Result

Successfully deployed a static HTML website on an Nginx web server using Jenkins Pipeline and GitHub.

### What I Learned

- Git and GitHub repository management.
- Jenkins Pipeline configuration.
- Groovy Pipeline scripting.
- Nginx web server installation and configuration.
- AWS EC2 server management.
- CI/CD deployment workflow.
- Deploying HTML websites using Jenkins.

## Conclusion

This project helped me understand the practical implementation of a CI/CD deployment workflow using GitHub, Jenkins Pipeline, AWS EC2, and Nginx.

The website was successfully deployed and verified in the browser.

**Project Status: Successfully Completed**
