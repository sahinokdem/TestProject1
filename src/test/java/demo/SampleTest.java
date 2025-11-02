package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SampleTest {
    @Test
    void add_ok() {
        int sum = 2 + 3;
        assertEquals(5, sum);
    }
}
