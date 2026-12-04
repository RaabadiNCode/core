# core

Repository: [core](https://github.com/RaabadiNCode/core)

Small Java API response contracts. No Spring, HTTP, JPA, messaging or commerce-domain runtime dependencies.

## Build

Require Java 21. The Maven wrapper is included.

```powershell
.\mvnw.cmd verify
```

Uses the public Spring Boot build parent directly and can build without the internal `parent` repository. The commerce parent manages the version consumed by commerce services; it does not control this library release.

## Local development

Install this artifact into your local Maven cache before building its consumers:

```powershell
.\mvnw.cmd install
```

The combined workspace can also verify all repositories from `platform` with `.\mvnw.cmd verify`. Platform Compose installs parent/core inside its local build image automatically.

## Current scope

CI/CD, artifact/image publication and deployment automation are deferred until deployment/release work is requested. Run relevant Maven checks manually. The source repository is public; no license has been selected and no Maven artifact publication is claimed.
