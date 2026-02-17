# GitHub Setup Guide

Follow these steps to set up this plugin as a GitHub project with automatic builds.

## Prerequisites
- Git installed on your computer
- A GitHub account

## Step 1: Create a GitHub Repository

1. Go to https://github.com/new
2. Enter a repository name (e.g., "InventorySaver")
3. Choose public or private
4. **DO NOT** initialize with README, .gitignore, or license (we already have these)
5. Click "Create repository"

## Step 2: Push Your Code to GitHub

Open a terminal in the `InventorySaver` folder and run:

```bash
# Initialize git repository
git init

# Add all files
git add .

# Create first commit
git commit -m "Initial commit - InventorySaver plugin"

# Set main as the default branch
git branch -M main

# Add your GitHub repository as remote (replace YOUR_USERNAME and YOUR_REPO)
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git

# Push to GitHub
git push -u origin main
```

## Step 3: Verify GitHub Actions is Working

1. Go to your repository on GitHub
2. Click the "Actions" tab
3. You should see a workflow run starting automatically
4. Wait for it to complete (green checkmark)
5. Click on the workflow run, then click on "InventorySaver" under Artifacts to download the built JAR

## Step 4: Create a Release (Optional)

To create an official release with the JAR attached:

```bash
# Create and push a version tag
git tag v1.0.0
git push origin v1.0.0
```

The release workflow will automatically:
- Build the plugin
- Create a GitHub release
- Attach the JAR file to the release

## Future Updates

Whenever you make changes:

```bash
git add .
git commit -m "Description of your changes"
git push
```

GitHub Actions will automatically build the new version!

## Downloading Built Plugins

### From Actions (any commit):
1. Go to Actions tab
2. Click on any successful workflow run
3. Download the artifact

### From Releases (tagged versions only):
1. Go to Releases section
2. Download the JAR from any release

## Troubleshooting

**Build fails?**
- Check the Actions tab for error messages
- Ensure `pom.xml` is valid
- Make sure Java 17 is specified in the workflow

**Can't push?**
- Make sure you have write access to the repository
- Check if you need to authenticate with a personal access token instead of password

**No artifacts showing?**
- Wait for the build to complete (green checkmark)
- Check if the build failed
- Artifacts are stored for 90 days by default
