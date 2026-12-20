# Omnesight Java & Kotlin SDK

Official Java and Kotlin SDK for [Omnesight](https://omnesight.com) — Enterprise Operational Intelligence & Autonomous Reconciliation.

[![License: Apache-2.0](https://img.shields.io/badge/License-Apache--2.0-blue.svg)](LICENSE)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-orange.svg)](https://openjdk.org)

## Installation

### Maven

Add this dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>com.omnesight</groupId>
    <artifactId>omnesight-sdk</artifactId>
    <version>1.2.0</version>
</dependency>
```

### Gradle (Kotlin DSL)

Add to `build.gradle.kts`:

```kotlin
implementation("com.omnesight:omnesight-sdk:1.2.0")
```

---

## Quickstart

### Java Example

```java
import com.omnesight.Omnesight;
import com.omnesight.models.Models.*;
import java.util.Map;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Initialize client (or use Omnesight.createSandbox() for offline testing)
        Omnesight client = Omnesight.create("your-api-key");

        // Run scientific engine (Hackmalim)
        EngineRequest req = new EngineRequest("forecast", "arima-v2", Map.of("series", List.of(1, 2, 3)), null);
        EngineResult result = client.hackmalim.runEngine(req);
        System.out.println("Engine result: " + result.status());

        // Scan discrepancies (Cross-Ledger Reconciliation)
        ReconciliationRequest reconReq = new ReconciliationRequest("sap-gl", "t24-core", null, null);
        List<Discrepancy> discrepancies = client.reconciliation.scanDiscrepancies(reconReq);
        discrepancies.forEach(d -> System.out.println("Discrepancy: " + d.difference() + " " + d.currency()));
    }
}
```

### Kotlin Example

```kotlin
import com.omnesight.Omnesight
import com.omnesight.models.Models.*

fun main() {
    val client = Omnesight.create("your-api-key")

    // Submit supervised action (SAP Protocol)
    val actionReq = ActionRequest("ledger_adjustment", "Fix balance mismatch", mapOf("diff" to 150), null)
    val actionResult = client.actions.submit(actionReq)
    println("Action status: ${actionResult.status()}")
}
```

---

## Zero-Config Offline Sandbox

Test your application locally with deterministic responses — no network calls or API keys required:

```java
Omnesight client = Omnesight.createSandbox();

// Deterministic sandbox responses
EngineResult res = client.hackmalim.runEngine(new EngineRequest("forecast", "arima-v2", Map.of(), null));
System.out.println(res.engineId()); // "sandbox-engine-001"
```

---

## AI Coding Agent Skill (`SKILL.md`)

Using Claude Code, Codex, Cursor, or Antigravity? Load [`SKILL.md`](SKILL.md) into your workspace or install via:

```bash
npx skills add Omnesight/omnesight-java
```

---

## Security & Contributions

- Reporting vulnerabilities: [SECURITY.md](SECURITY.md)
- Development & PR guide: [CONTRIBUTING.md](CONTRIBUTING.md)

---

Built by [Omnesight Inc.](https://omnesight.com) — Enterprise Operational Intelligence.
