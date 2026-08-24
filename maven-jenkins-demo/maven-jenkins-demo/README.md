# Calculator — Maven + Jenkins CI Demo

A minimal but complete Java console app used to demonstrate a Maven build
wired into a Jenkins declarative pipeline.

## Project layout
```
maven-jenkins-demo/
├── pom.xml
├── Jenkinsfile
├── README.md
└── src/
    ├── main/java/com/example/calculator/
    │   ├── App.java
    │   └── Calculator.java
    └── test/java/com/example/calculator/
        └── CalculatorTest.java
```

## Build and run locally
```bash
mvn clean package
java -jar target/calculator.jar 5 + 3
# Result: 8.0
```

## Run tests only
```bash
mvn test
```
Test reports land in `target/surefire-reports/`.
Coverage report (JaCoCo) lands in `target/site/jacoco/index.html`.

## Setting up the Jenkins job

1. **Prerequisites on the Jenkins controller/agent:**
   - Install the *Pipeline*, *Git*, *JUnit*, and *JDK/Maven auto-installer*
     plugins (most Jenkins installs already have these).
   - Under **Manage Jenkins → Tools**, add:
     - a **JDK** installation named `JDK-17`
     - a **Maven** installation named `Maven-3.9`
     (or edit the `tools {}` block in the `Jenkinsfile` to match names you
     already use).

2. **Create the job:**
   - New Item → *Pipeline* (or *Multibranch Pipeline* if you want Jenkins to
     auto-discover branches/PRs).
   - Under **Pipeline → Definition**, choose *Pipeline script from SCM*.
   - Set **SCM** to Git, point it at your repo URL, and set **Script Path**
     to `Jenkinsfile` (already the default).

3. **Push this project to your Git repo** (GitHub, GitLab, Bitbucket, or an
   internal Git server) with the structure above at the repo root.

4. **Run the build.** The pipeline will:
   - check out the code
   - compile it (`mvn clean compile`)
   - run unit tests and publish JUnit results (`mvn test`)
   - package a runnable jar (`mvn package`)
   - archive `target/*.jar` as a Jenkins build artifact

## Optional next steps
- Add a **webhook** on your Git host so pushes trigger the Jenkins job
  automatically instead of polling.
- Add a `Deploy` stage (e.g. `docker build`/`docker push`, or `scp` the jar
  to a server) gated behind a `when { branch 'main' }` condition.
- Add `checkstyle`/`spotbugs` Maven plugins and a corresponding pipeline
  stage for static analysis.
