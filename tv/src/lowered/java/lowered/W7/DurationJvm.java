package lowered.W7;

/** DurationJvm.kt (W7.c) */
public final class DurationJvm {
    public static boolean durationAssertionsEnabled;
    /** [Ljava/lang/ThreadLocal; */
    public static Object[] precisionFormats;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    o1 = new api.java.lang.ThreadLocal[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o3).$init();
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    api.W7.DurationJvm.precisionFormats = o1;
                    return;
            }
        }
    }

    /** a()Z */
    public static int getDurationAssertionsEnabled() throws Throwable {
        int i0 = 0;
        i0 = api.W7.DurationJvm.durationAssertionsEnabled;
        return i0;
    }
}
