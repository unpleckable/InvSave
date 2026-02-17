# InventorySaver Plugin

[![Build Plugin](https://github.com/YOUR_USERNAME/InventorySaver/actions/workflows/build.yml/badge.svg)](https://github.com/YOUR_USERNAME/InventorySaver/actions/workflows/build.yml)

A Minecraft Paper plugin that allows players to save and load their inventories.

## Features

- Save your current inventory with a custom name
- Load previously saved inventories
- List all your saved inventories
- Delete saved inventories you no longer need
- Inventories persist across server restarts

## Commands

- `/invsave <n>` - Save your current inventory with the name "name"
- `/invload <n>` - Load a saved inventory by name
- `/invlist` - List all your saved inventories
- `/invdelete <n>` - Delete a saved inventory by name

## Permissions

- `inventorysaver.save` - Allows saving inventories (default: true)
- `inventorysaver.load` - Allows loading inventories (default: true)
- `inventorysaver.list` - Allows listing saved inventories (default: true)
- `inventorysaver.delete` - Allows deleting saved inventories (default: true)
- `inventorysaver.*` - Grants all permissions (default: op)

## Installation

1. Build the plugin using Maven:
   ```bash
   mvn clean package
   ```

2. Copy the generated JAR file from `target/InventorySaver-1.0.0.jar` to your server's `plugins` folder

3. Restart your server or use `/reload confirm`

## Usage Examples

### Save your current inventory
```
/invsave pvp
```
This saves your current inventory with the name "pvp"

### Load a saved inventory
```
/invload pvp
```
This loads the inventory named "pvp"

### List all saved inventories
```
/invlist
```
Shows all inventories you've saved

### Delete a saved inventory
```
/invdelete pvp
```
Removes the inventory named "pvp" from your saved inventories

## Data Storage

Inventories are stored in `plugins/InventorySaver/inventories/` as YAML files, with one file per player (named by their UUID).

## Requirements

- Paper/Spigot 1.20+
- Java 17+

## Building from Source

### Locally
```bash
mvn clean package
```

The compiled JAR will be in the `target` directory.

### On GitHub
This project is configured to automatically build on GitHub Actions:

1. **Automatic builds**: Every push to main/master branch triggers a build
2. **Download artifacts**: Go to the "Actions" tab and download the JAR from any successful build
3. **Releases**: Push a tag like `v1.0.0` to automatically create a GitHub release with the JAR attached

## Setting up on GitHub

1. Create a new repository on GitHub
2. Initialize git in this directory and push:
   ```bash
   cd InventorySaver
   git init
   git add .
   git commit -m "Initial commit"
   git branch -M main
   git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
   git push -u origin main
   ```
3. GitHub Actions will automatically build the plugin on every push
4. To create a release:
   ```bash
   git tag v1.0.0
   git push origin v1.0.0
   ```

The built JAR will be available in the GitHub Actions artifacts or in the Releases section.
