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

## Methods to Uncommit in Git

| COMMAND                	   | DESCRIPTION                                          |
|----------------------------|------------------------------------------------------|
| `git reset --soft HEAD~1`	 | Undo last commit, keep changes staged.               |
| `git reset HEAD~1`	        | Undo last commit, keep changes in working directory. |
| `git reset --hard HEAD~1`	 | Undo last commit and discard all changes.            |
| `git revert HEAD`	         | Create a new commit that undoes the last commit.     |

## Steps to Make a Local Branch Match a Remote Repository

| COMMAND                	                   | DESCRIPTION                           |
|--------------------------------------------|---------------------------------------|
| `git fetch origin`	                        | Fetch the Latest Changes              |
| `git checkout <local-branch>`	             | Check Out the Local Branch            |
| `git reset --hard origin/<remote-branch>`	 | Reset the Local Branch                |
| `git clean -fd`	                           | Clean Up Untracked Files (Optional)   |
| `git push origin <local-branch> --force`	  | Push Changes to Remote (If Necessary) | 

## Overview of the Git Restore Command

The git restore command is used to revert changes in your working directory or
staging area to their last committed state. Introduced in Git version 2.23, it helps manage
changes by allowing users to selectively discard edits or unstage files.

| COMMAND                	                                | DESCRIPTION                                                                                                  |
|---------------------------------------------------------|--------------------------------------------------------------------------------------------------------------|
| `git restore <file>`	                                   | Restoring Files: This will discard any uncommitted changes in the specified file.                            |
| `git restore --staged <file>`	                          | Unstage a file: This removes the file from the staging area but keeps the changes in your working directory. |
| `git restore --source HEAD --staged --worktree <file>`	 | Restore and unstage simultaneously:                                                                          |

## Changing the Most Recent Commit

| COMMAND                	        | DESCRIPTION                                        |
|---------------------------------|----------------------------------------------------|
| `git add <file-path>`	          | Stage Changes                                      |                                        |
| `git commit --amend`            | Amend the Commit: Run:                             |
| `git commit --amend --no-edit`	 | Amend the commit with no changes in commit message |

## Rebase && cherry-pick & Stash
