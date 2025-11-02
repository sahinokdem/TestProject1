package demo;

import org.junit.Test;
import static org.junit.Assert.*;

public class SampleTest {
    @Test
    public void add_ok() {
        int sum = 2 + 3;
        assertEquals(5, sum);
    }
}