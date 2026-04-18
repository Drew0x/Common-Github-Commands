[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/8DeOf8E8)
# Github-Ready
This assignment asks you to familiarize yourself with Git and Git Hub through the instructions below.

# Task 1: Check if Git is installed on your system.

1. Open the Terminal(MacOS) or Command Prompt/PowerShell(Windows)

2. Run the Following Command

`git --version`

3. Check the Output

If Git is installed, you’ll see something like:

`git version 2.34.1`

If Git is not installed, you’ll see an error like:

`git: command not found`

# Task 2: Install Git 

If Git is installed in Task 1, you can skip this task. 

Git installation for Windows: Download from [Git for Windows](https://git-scm.com/downloads/win) and then follow the instructions to install git.

Git installation for MacOS: Git is usually pre-installed. If not, you can install it via package managers: on your terminal, type `brew install git` and press enter. 


# Task 3: Set Up Git

Run these commands in your terminal or Command Prompt/PowerShell to configure Git with your details:

`git config --global user.name "Your Name"`

`git config --global user.email "your-email@example.com"`

You can check configuration by running this command.

`git config --list`

# Task 4: Clone a Repository

To copy an existing repository from GitHub to your local environment, follow these steps.

  # 4.1. Open the Terminal or Command Prompt and choose a location to clone
    Open the Terminal or Command Prompt/PowerShell
    
    Navigate to the folder where you want to save the repository:
  
    `cd path/to/your/directory`
    For example, to go to the "Documents" folder:
   
    `cd ~/Documents`

  
  # 4.2 Copy the Repository URL
    
    Go to the GitHub repository page.
    
    Click on the Code button.
    
    Copy the HTTPS or SSH URL (recommended if you have SSH set up).
  
    Example URLs:
    
    `HTTPS: https://github.com/username/repository.git`
  
  # 4.3 Clone the Repository
    Use the git clone command followed by the repository URL:
  
    `git clone https://github.com/username/repository.git`
    
    (if using SSH):
    
    `git clone git@github.com:username/repository.git`
  
  # 4.4. Navigate into the Cloned Repository
  
    Once cloning is complete, move into the repository folder:
    
    `cd repository-name`
  
  # 4.5 Verify Cloning
  
    Run the following command to check the remote repository:
    
    `git remote -v`
    
    This should display the GitHub URL linked to your local repository.
  
# Task 5: Adding file to the cloned repository. 

Copy the Java source code file that you did in your "Environment Ready" assignment to the cloned repository directory. 


# Task 6: Check Git Status

To see the status of your repository, run `git status` on your Terminal or Command Prompt/PowerShell

# Task 7: Add Files to the Staging Area

On your Terminal or Command Prompt/PowerShell use `git add` to track files:

Add all files:

`git add .`

Add specific files:

`git add filename`

# Task 8: Commit Your Changes

Commit the staged changes with a message by running this command on your Terminal or Command Prompt/PowerShell

`git commit -m "Your commit message"`

# Task 9: Push Changes to GitHub

Push the committed changes to the GitHub repository by running this command on your Terminal or Command Prompt/PowerShell

`git push -u origin main`

# Task 10: Check your change on Github

Go to your GitHub repository of this assignment, refresh the page, then take a screenshot of your GitHub page and submit it to Canvas. 

# Below are some optional activities you can try to advance your Git and GitHub skills

# Create a Repository on GitHub

Go to GitHub.

Click on New Repository.

Set a name for your repository and click Create Repository.


# Link Local Repository to GitHub

Copy the GitHub repository URL (SSH or HTTPS) and run:

`git remote add origin <repository-url>`

Verify the remote:

`git remote -v`

# Pull Changes from GitHub

To fetch and merge updates from the remote repository:

`git pull origin main`


# Branching and Merging

Create a new branch:

`git branch branch-name`

Switch to the new branch:

`git checkout branch-name`

Merge the branch into the main branch:

`git checkout main`
`git merge branch-name`

# Common Git Commands

View commit history:

`git log` 

Discard changes in a file:

`git checkout -- filename`

Remove files:

`git rm filename`

# Good luck and have fun!!! 






