# MAPD_PETRI_GRP_6
GitHub project for the Java Petri project.
## 1. General architecture of the project
_This project is currently using openjdk-8_

This project is divided in two folders : 
* documentation : a folder with the generated Javadoc that explains how methods and constructors works
* src : a folder with 3 sub-folders. main, which is the source code, tests, which are the unit tests and the integration tests, and exception, which is the handling of exception in this code.
## 2. Class diagram
The project is organized around this class diagram : 

![class diagram](images/0_class_diagram.png)

## 3. UT/IT Architecture
In this project, every methods are tested separatedly in the UnitTests.java class.
To run the unit tests, run this file.
Besides, integration tests, which are tests that check if the petrinet is working in real cases condition, can be tested by running the IntegrationTests.java class.

## 4. Static analysis with SonarQube

The two files *issues.json* and *metriques.json* are the summary of the static analysis done by SonarQube on the folder src

## 5. Run the project 
To run the project, we recommend you to use Java 1.8 (the one we used) and install the version of JUnit 5.10.2 (for the test phase).
