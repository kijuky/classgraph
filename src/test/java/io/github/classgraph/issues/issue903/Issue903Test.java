package io.github.classgraph.issues.issue903;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ResourceList;
import io.github.classgraph.ScanResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Issue903Test.
 */
public class Issue903Test {
    /**
     * Issue 903 test.
     */
    @Test
    public void issue903Test() {
        try (ScanResult scanResult = new ClassGraph().acceptPackages(getClass().getPackage().getName()).scan()) {
            ResourceList actual = scanResult.getAllResources();
            System.out.println(actual.getPaths()); // debug
            assertFalse(actual.filter(r -> r.getPath().endsWith("!!!foo")).isEmpty(), "not found: !!!foo");
            assertFalse(actual.filter(r -> r.getPath().endsWith("!foo")).isEmpty(), "not found: !foo");
            assertFalse(actual.filter(r -> r.getPath().endsWith("foo!")).isEmpty(), "not found: foo!");
            assertFalse(actual.filter(r -> r.getPath().endsWith("foo!!!")).isEmpty(), "not found: foo!!!");
            assertFalse(actual.filter(r -> r.getPath().endsWith("foo!!!bar")).isEmpty(), "not found: foo!!!bar");
            assertFalse(actual.filter(r -> r.getPath().endsWith("foo!bar")).isEmpty(), "not found: foo!bar");
        }
    }
}
