## Removing Untracked Files in Git

| COMMAND	         | DESCRIPTION                                                |
|------------------|------------------------------------------------------------|
| `git clean -n`	  | Perform a dry run to see which files will be removed.      |
| `git clean -f`	  | Forcefully remove untracked files.                         |
| `git clean -fd`	 | Remove untracked files and directories.                    |
| `git clean -fx`	 | Remove untracked files, including those in .gitignore.     |
| `git clean -i`	  | Enter interactive mode to select specific files to delete. |

## Basic Commands

| COMMAND                 | DESCRIPTION                                                                                     |
|-------------------------|-------------------------------------------------------------------------------------------------|
| `git init`              | Initializes a new Git repository.                                                               |
| `git clone <url>`       | Copies an existing repository from a URL.                                                       |
| `git add <file>`        | Stages changes to a specific file.                                                              |
| `git add .`             | Stages all changes in the current directory.                                                    |
| `git commit -m "<msg>"` | Commits staged changes with a message.                                                          |
| `git status`            | Displays the state of the working directory and staging area, including which files are staged. |
| `git log`               | Shows the commit history.                                                                       |
| `git blame <file>`      | Displays who changed each line in a file.                                                       |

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

## Difference

| COMMAND                         | DESCRIPTION                                                                               |
|---------------------------------|-------------------------------------------------------------------------------------------|
| `git diff`                      | Shows changes between the working directory and the last commit.                          |
| `git diff --cached`             | Shows the differences between the staged changes and the last commit (HEAD).              |
| `git diff --staged`             | Synonymous with --cached, it displays the same information.                               |
| `git diff --name-only --cached` | Lists only the names of the files that have been staged.                                  |
| `git diff HEAD`                 | Shows all changes made since the last commit, including both staged and unstaged changes. |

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

## Stash
| COMMAND                         | DESCRIPTION                                                                      |
|---------------------------------|----------------------------------------------------------------------------------|
| `git stash`                     | Stashes your changes and reverts the working directory to match the last commit. |
| `git stash push -m "message"`   | Stashes changes with a descriptive message for easier identification later.      |
| `git stash list`                | Lists all stashed changes, showing their names and messages.                     |
| `git stash apply`               | Reapplies the most recent stash without removing it from the stash list.         |
| `git stash pop`                 | Reapplies the most recent stash and removes it from the stash list.              |
| `git stash branch <branchname>` | Creates a new branch from the stashed changes.                                   |

- When you run git stash, it saves both staged and unstaged changes. However, untracked files are not stashed by default. To include untracked files, use:
  `git stash -u` or `git stash push -u`
- You can view the details of a specific stash with:
  `git stash show` (for a summary)
  `git stash show -p` (for a detailed diff)
- To remove a specific stash, use:
  `git stash drop stash@{n}` (where n is the stash index)

## Rebase && cherry-pick
