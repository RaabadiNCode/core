# core

Repository: [core](https://github.com/RaabadiNCode/core)

Small Java API response contracts. No Spring, HTTP, JPA, messaging or commerce-domain runtime dependencies.

## Build

Require Java 21. The Maven wrapper is included.

```powershell
.\mvnw.cmd verify
```

Uses the public Spring Boot build parent directly and can build without the internal `parent` repository. The commerce parent manages the version consumed by commerce services; it does not control this library release.

For a custom artifact registry, set `MAVEN_REPOSITORY_URL`; add `MAVEN_USERNAME` and `MAVEN_TOKEN` only if authentication is required. Render ignored settings and use them:

```powershell
python build/settings.py
.\mvnw.cmd -s .mvn/settings.local.xml verify
```

Registry credentials are never stored in tracked files. Publication has not been performed; commerce service standalone builds require the internal parent/core artifacts to be published first. In the combined workspace, `platform/pom.xml` offers an optional integration reactor and platform Compose bootstraps local artifacts automatically. Neither is a release-build requirement.

## Delivery

`ci.yml` runs tests/builds on pull requests and main pushes. The manual `publish.yml` deploys the Maven artifact to the configured registry only when triggered in a configured GitHub repository. Repository variables/secrets use the environment names above. No workflow has been executed remotely by this change.

Versions are explicit and independent. Current `SNAPSHOT` versions are development versions. Publish fixed dependency/parent versions and update consumer references before tagging production releases. Licensing and public publication remain user decisions.
