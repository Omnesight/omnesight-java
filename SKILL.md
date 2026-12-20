---
name: omnesight-java
description: Integrate and verify the Omnesight Java and Kotlin SDK (`com.omnesight:omnesight-sdk`, Java 17+) for Hackmalim scientific engines, cross-ledger reconciliation, SCADA telemetry, and Supervised Action Protocol (SAP) submissions. Use when writing Maven/Gradle JVM integrations or offline sandbox tests (`Omnesight.createSandbox()`).
---

# Omnesight Java & Kotlin SDK Integration Guide

Use this skill whenever integrating `com.omnesight:omnesight-sdk` into a Java 17+ or Kotlin project.

## 1. Installation (Maven / Gradle)

**Maven (`pom.xml`):**
```xml
<dependency>
    <groupId>com.omnesight</groupId>
    <artifactId>omnesight-sdk</artifactId>
    <version>1.2.0</version>
</dependency>
```

**Gradle Kotlin DSL (`build.gradle.kts`):**
```kotlin
implementation("com.omnesight:omnesight-sdk:1.2.0")
```

Requires **Java 17+**. Default gateway URL is `https://mlops-api.omnesight.com`.

## 2. Offline Sandbox & Builder Configuration

Use `Omnesight.createSandbox()` for deterministic offline tests with no API key or network access, or `Omnesight.builder()` for custom sovereign VPC endpoints:

```java
import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;
import java.util.List;
import java.util.Map;

// Offline deterministic sandbox
Omnesight sandbox = Omnesight.createSandbox();
EngineResult sim = sandbox.hackmalim.runEngine(
    new EngineRequest("forecast", "arima-v2", Map.of("series", List.of(1, 2, 3)), null)
);

// Production / Sovereign VPC endpoint
Omnesight client = Omnesight.builder()
    .apiKey(System.getenv("OMNESIGHT_API_KEY"))
    .baseURL("https://omnesight.internal.company.com")
    .build();
```

## 3. Core Resource Calls (Java & Kotlin)

```java
// Cross-ledger ERP / core banking reconciliation
List<Discrepancy> discrepancies = client.reconciliation.scanDiscrepancies(
    new ReconciliationRequest("sap-gl", "t24-core", null, null)
);

// Submit action under Supervised Action Protocol (SAP)
ActionResult actionResult = client.actions.submit(
    new ActionRequest("ledger_adjustment", "Fix balance mismatch", Map.of("diff", 150), null)
);
```

## 4. Pitfalls to Avoid

- **Java version:** Ensure `sourceCompatibility` / `targetCompatibility` is **17+** (uses `java.net.http.HttpClient` and Java records such as `result.status()`, `d.difference()`, `d.currency()`, `res.engineId()`).
- **Method names:** Access resources as public final fields (`client.hackmalim`, `client.sandalfon`, `client.telemetry`, `client.reconciliation`, `client.actions`) and check `com.omnesight.models.Models` for exact record constructor signatures.
- **Error handling:** Wrap calls to catch `OmnesightException` (`com.omnesight.errors.OmnesightException`) and avoid blindly retrying `422` policy/schema violations.
