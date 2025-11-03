#!/bin/bash

# Project root
PROJECT_NAME="OnlineStudentManagementSystem"
BASE_DIR="./$PROJECT_NAME/src/main/java/com/studentmanagement"

echo "Creating project structure for $PROJECT_NAME..."

# Create main folders
mkdir -p $BASE_DIR/{config,entity,dao,service,controller}
mkdir -p "./$PROJECT_NAME/src/main/resources"
mkdir -p "./$PROJECT_NAME/src/test/java/com/studentmanagement"
mkdir -p "./$PROJECT_NAME/lib"

# Create placeholder files
touch $BASE_DIR/config/AppConfig.java
touch $BASE_DIR/entity/Student.java
touch $BASE_DIR/dao/StudentDAO.java
touch $BASE_DIR/dao/StudentDAOImpl.java
touch $BASE_DIR/service/StudentService.java
touch $BASE_DIR/service/StudentServiceImpl.java
touch $BASE_DIR/controller/StudentController.java
touch "./$PROJECT_NAME/src/main/java/com/studentmanagement/MainApp.java"
touch "./$PROJECT_NAME/src/main/resources/hibernate.cfg.xml"

# Optional files
touch "./$PROJECT_NAME/pom.xml"
touch "./$PROJECT_NAME/README.md"
touch "./$PROJECT_NAME/.gitignore"

echo "✅ Project structure created successfully!"
tree $PROJECT_NAME
