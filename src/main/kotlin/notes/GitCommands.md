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

| COMMAND                             | DESCRIPTION                                                                                                                      |
|-------------------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| `git diff`                          | Shows changes between the working directory and the last commit.                                                                 |
| `git diff --cached`                 | Shows the differences between the staged changes and the last commit (HEAD).                                                     |
| `git diff --staged`                 | Synonymous with --cached, it displays the same information.                                                                      |
| `git diff --name-only --cached`     | Lists only the names of the files that have been staged.                                                                         |
| `git diff HEAD`                     | Shows all changes made since the last commit, including both staged and unstaged changes.                                        |
| `git diff HEAD^ HEAD`               | This command compares the most recent commit (HEAD) with its parent (HEAD^), showing what has changed between these two commits. |
| `git show`                          | This command displays the changes introduced in the last commit along with the commit message and other metadata.                |
| `git diff HEAD^ HEAD -- <filename>` | Replace <filename> with the name of the file you want to check.                                                                  |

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

## Squash
### How to Squash Commits
Using Interactive Rebase

Start Interactive Rebase: Use the command to initiate the rebase for the last few commits you want to squash.
```
git rebase -i HEAD~<number_of_commits>
```
Replace <number_of_commits> with the number of commits you want to combine.
Edit the Commit List: 
In the editor that opens, change the word pick to squash (or s) for the commits you want to combine, except for the first one.
Save and Exit: 
Save the changes and exit the editor. Git will then prompt you to enter a new commit message for the squashed commit.

### Using Merge with Squash

Checkout to the Target Branch: Switch to the branch you want to merge into.
```
git checkout <target_branch>
```
Perform the Squash Merge: Use the following command to squash the commits from the feature branch into a single commit.
```
git merge --squash <feature_branch>
```
Commit the Changes: Finally, commit the changes with a suitable message.
```
git commit -m "Squashed commit from <feature_branch>"
```

## Rebase
**Overview of Git Rebase**

Git rebase is a command used to integrate changes from one branch into another by moving or combining a sequence of commits to a new base commit. This process helps maintain a clean, linear project history.

**Key Features of Git Rebase**

Linear History: 

Rebasing creates a straight line of commits, making it easier to navigate the project history.


Conflict Resolution: 

When conflicts arise, you can resolve them at the commit level during the rebase process.
Rewrites History: Rebasing creates new commits, which can make it appear as if you started your branch from a different commit.

Types of Git Rebase

**Standard Rebase**

Moves or combines commits from one branch onto another base commit.
Typically used to update a feature branch with changes from the main branch.

**Interactive Rebase**

Allows you to edit, reorder, or squash commits before merging.
Useful for tidying up commit history before pushing changes.
### How to Use Git Rebase
Fetch the latest changes from the target branch:

```git fetch origin main```

Check out your branch:

```git checkout my-branch```

Rebase your branch onto the target branch:

```git rebase origin/main```

Resolve any conflicts that arise during the rebase process.
Continue the rebase after resolving conflicts:

```git rebase --continue```

Force push your changes to the remote repository:

```git push origin my-branch --force-with-lease```

## Branch
### Overview of the Git Branch Command
The `git branch` command is essential for managing branches in Git, allowing users to create, list, rename, and delete branches. Branches are crucial for developing features or fixing bugs without affecting the main codebase.
- 
| COMMAND                           | DESCRIPTION                                                     |
|-----------------------------------|-----------------------------------------------------------------|
| `git branch <branch-name>`        | To create a new branch, use:                                    |
| `git checkout -b <branch-name>`   | To create and switch to a new branch in one command, use:       |
| `git branch`                      | To see all local branches, run:                                 |
| `git branch -r`                   | To view remote branches, use:                                   |
| `git branch -a`                   | To see both local and remote branches, run:                     |
| `git branch -m <new-branch-name>` | To rename the current branch, use:                              |
| `git branch -d <branch-name>`     | To delete a local branch, use:                                  |
| `git branch -D <branch-name>`     | To force delete a branch, even if it has unmerged changes, use: |

### Best Practices
- Name branches descriptively to reflect their purpose (e.g., feature-login, bugfix-header).
- Keep branches short-lived; merge them back into the main branch as soon as the work is complete to maintain a clean project history.

## Cherry-pick
### Overview of Git Cherry-Pick
The git cherry-pick command allows you to apply specific commits from one branch to another without merging the entire branch. This is useful for selectively integrating changes, such as bug fixes or features, into your current working branch.

| COMMAND                                                  | DESCRIPTION                                                                                                                                              |
|----------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|
| `git cherry-pick <commit-hash>`                          | To cherry-pick a single commit, use the following command: `<commit-hash>`: The unique identifier (SHA-1 hash) of the commit you want to apply.          |
| `git cherry-pick <commit-hash-1> <commit-hash-2>`        | You can also cherry-pick multiple commits by specifying their hashes:                                                                                    |
| `git cherry-pick <start-commit-hash>..<end-commit-hash>` | Alternatively, to cherry-pick a range of commits, use:                                                                                                   |
| `git cherry-pick -m <parent-number> <merge-commit-hash>` | To cherry-pick a merge commit, you need to specify the parent commit you want to use as the mainline:                                                    |
| `git cherry-pick --continue`                             | If conflicts arise during the cherry-pick process, Git will notify you. You can resolve conflicts manually, stage the resolved files, and continue with: |
| `git cherry-pick --abort`                                | To abort the cherry-pick, use:                                                                                                                           |

### Best Practices
- Use cherry-pick sparingly, as it can create duplicate commits and complicate project history.
- Prefer traditional merges or rebases when possible, reserving cherry-pick for specific scenarios like backporting bug fixes or applying hotfixes.

## Patches
