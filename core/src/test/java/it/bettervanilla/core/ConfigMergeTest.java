package it.bettervanilla.core;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConfigMergeTest {
    private static JsonObject json(String text) {
        return JsonParser.parseString(text).getAsJsonObject();
    }

    @Test
    void defaultsFillMissingKeys() {
        JsonObject defaults = json("{\"elevatorRange\":128,\"beaconEnabled\":true}");
        JsonObject merged = ConfigMerge.merge(defaults, json("{}"), new ArrayList<>());
        assertEquals(128, merged.get("elevatorRange").getAsInt());
        assertTrue(merged.get("beaconEnabled").getAsBoolean());
    }

    @Test
    void storedValuesOverrideDefaultsWhenTypesMatch() {
        JsonObject defaults = json("{\"elevatorRange\":128,\"treecut\":\"fell\"}");
        JsonObject merged = ConfigMerge.merge(defaults, json("{\"elevatorRange\":64,\"treecut\":\"chop\"}"), new ArrayList<>());
        assertEquals(64, merged.get("elevatorRange").getAsInt());
        assertEquals("chop", merged.get("treecut").getAsString());
    }

    @Test
    void wrongTypeIsRejectedAndDefaultKept() {
        JsonObject defaults = json("{\"beaconEnabled\":true}");
        List<String> rejected = new ArrayList<>();
        JsonObject merged = ConfigMerge.merge(defaults, json("{\"beaconEnabled\":\"yes\"}"), rejected);
        assertTrue(merged.get("beaconEnabled").getAsBoolean());
        assertEquals(List.of("beaconEnabled"), rejected);
    }

    @Test
    void unknownKeysAreKeptForUninstalledModules() {
        JsonObject defaults = json("{\"elevatorRange\":128}");
        JsonObject merged = ConfigMerge.merge(defaults, json("{\"cauldronEnabled\":false}"), new ArrayList<>());
        assertFalse(merged.get("cauldronEnabled").getAsBoolean());
    }

    @Test
    void version110ConfigFileLoadsWithoutLosingKeys() {
        JsonObject defaults = json("{\"elevatorRange\":128,\"elevatorCooldownTicks\":8,\"beaconEnabled\":true,"
                + "\"beaconRequiredLevel\":4,\"cauldronEnabled\":true,\"treecut\":\"fell\",\"treeMaxLogs\":256}");
        String v110 = "{\"elevatorRange\":128,\"elevatorCooldownTicks\":8,\"particleRadius\":15,\"beaconEnabled\":true,"
                + "\"beaconRequiredLevel\":4,\"beaconCooldownTicks\":20,\"beaconRange\":50,\"saturationAmplifier\":4,"
                + "\"cauldronEnabled\":true,\"treecut\":\"chop\",\"treeMaxLogs\":256,\"treeMaxLeaves\":512}";
        JsonObject merged = ConfigMerge.merge(defaults, json(v110), new ArrayList<>());
        assertEquals("chop", merged.get("treecut").getAsString());
        assertEquals(15, merged.get("particleRadius").getAsInt());
    }
}
