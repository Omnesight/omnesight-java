package com.omnesight;

import com.omnesight.models.Models.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class OmnesightTest {
    private Omnesight client;

    @BeforeEach
    public void setUp() {
        client = Omnesight.createSandbox();
    }

    @Test
    public void testSandboxModeActive() {
        assertTrue(client.isSandbox());
    }

    @Test
    public void testHackmalimRunEngine() {
        EngineRequest req = new EngineRequest("forecast", "arima-v2", Map.of("series", List.of(1, 2, 3)), null);
        EngineResult res = client.hackmalim.runEngine(req);

        assertNotNull(res);
        assertEquals("sandbox-engine-001", res.engineId());
        assertEquals("completed", res.status());
    }

    @Test
    public void testHackmalimListEngines() {
        List<EngineListItem> engines = client.hackmalim.listEngines();
        assertNotNull(engines);
        assertEquals(2, engines.size());
    }

    @Test
    public void testSandalfonQuery() {
        SandalfonQuery q = new SandalfonQuery("risk", Map.of("amount", 50000), null);
        SandalfonResult res = client.sandalfon.query(q);

        assertNotNull(res);
        assertEquals("approve", res.decision());
        assertEquals(0.92, res.confidence());
    }

    @Test
    public void testTelemetryIngest() {
        TelemetryEvent evt = new TelemetryEvent("temperature", "sensor-01", null, Map.of("val", 72.5), null);
        TelemetryIngestResponse res = client.telemetry.ingestStream(List.of(evt));

        assertNotNull(res);
        assertEquals(1, res.accepted());
        assertEquals(0, res.rejected());
    }

    @Test
    public void testReconciliationScan() {
        ReconciliationRequest req = new ReconciliationRequest("sap", "t24", null, null);
        List<Discrepancy> disc = client.reconciliation.scanDiscrepancies(req);

        assertNotNull(disc);
        assertEquals(1, disc.size());
        assertEquals(150.0, disc.get(0).difference());
        assertEquals("XOF", disc.get(0).currency());
    }

    @Test
    public void testActionsSubmit() {
        ActionRequest req = new ActionRequest("reconcile", "auto-correct", Map.of("diff", 150), null);
        ActionResult res = client.actions.submit(req);

        assertNotNull(res);
        assertEquals("sandbox-action-001", res.actionId());
        assertEquals("approved", res.status());
    }
}
