
package com.example.calculator2;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

public class AppTest extends TestCase {

    public AppTest(String testName) {
        super(testName);
    }

    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    public void testAddition() {
        App app = new App();
        assertEquals(30, app.add(20, 10));
    }

    public void testSubtraction() {
        App app = new App();
        assertEquals(10, app.sub(20, 10));
    }
}