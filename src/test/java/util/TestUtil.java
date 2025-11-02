package util;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public final class TestUtil {
	
    private TestUtil() { }

    public static void expectThrows(Class<? extends Throwable> type, Runnable r) {
        try {
            r.run();
            fail("Expected " + type.getSimpleName());
        } catch (Throwable t) {
            assertTrue("Thrown: " + t, type.isInstance(t));
        }
    }


    public static <T extends Throwable> T expectThrowsAndReturn(Class<T> type, Runnable r) {
        try {
            r.run();
            fail("Expected " + type.getSimpleName());
            return null; // unreachable
        } catch (Throwable t) {
            assertTrue("Thrown: " + t, type.isInstance(t));
            @SuppressWarnings("unchecked")
            T cast = (T) t;
            return cast;
        }
    }
}
