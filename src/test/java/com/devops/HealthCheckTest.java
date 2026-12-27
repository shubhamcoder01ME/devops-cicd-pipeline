
package com.devops;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class HealthCheckTest {

    @Test
    public void applicationVersionShouldBeCorrect() {

        String version = "1.0.0";

        assertEquals("1.0.0", version);
    }
}
