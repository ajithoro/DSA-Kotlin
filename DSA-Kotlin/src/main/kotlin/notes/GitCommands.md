## Removing Untracked Files in Git
| COMMAND	         | DESCRIPTION                                                |
|------------------|------------------------------------------------------------|
| `git clean -n`	  | Perform a dry run to see which files will be removed.      |
| `git clean -f`	  | Forcefully remove untracked files.                         |
| `git clean -fd`	 | Remove untracked files and directories.                    |
| `git clean -fx`	 | Remove untracked files, including those in .gitignore.     |
| `git clean -i`	  | Enter interactive mode to select specific files to delete. |

## Basic Commands

| COMMAND	                 | DESCRIPTION                                   |
|--------------------------|-----------------------------------------------|
| `git init`               | Initializes a new Git repository.             |
| `git clone <url>`	       | Copies an existing repository from a URL.     |
| `git add <file>`	        | Stages changes to a specific file.            |
| `git add .`	             | Stages all changes in the current directory.  |
| `git commit -m "<msg>"`	 | Commits staged changes with a message.        |
| `git status`	            | Displays the status of the working directory. |
| `git log`	               | Shows the commit history.                     |

## Branching and Merging

| COMMAND	                      | DESCRIPTION                                                       |
|-------------------------------|-------------------------------------------------------------------|
| `git branch <branch_name>`	   | Creates a new branch.                                             |
| `git checkout <branch_name>`	 | Switches to a specified branch.                                   |
| `git merge <branch_name>`	    | Merges changes from the specified branch into the current branch. |

## Remote Repository Commands

| COMMAND	                       | DESCRIPTION                                            |
|--------------------------------|--------------------------------------------------------|
| `git remote add <name> <url>`	 | Links a local repository to a remote repository.       |
| `git push <remote> <branch>`	  | Pushes local changes to the remote repository.         |
| `git pull <remote> <branch>`	  | Fetches and merges changes from the remote repository. |

## Inspection and Comparison

| COMMAND	            | DESCRIPTION                                                      |
|---------------------|------------------------------------------------------------------|
| `git diff`	         | Shows changes between the working directory and the last commit. |
| `git blame <file>`	 | Displays who changed each line in a file.                        |
