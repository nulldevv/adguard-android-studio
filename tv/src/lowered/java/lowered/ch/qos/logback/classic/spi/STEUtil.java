package lowered.ch.qos.logback.classic.spi;

/** ch.qos.logback.classic.spi.STEUtil */
public final class STEUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findNumberOfCommonFrames([Ljava/lang/StackTraceElement;[Lch/qos/logback/classic/spi/StackTraceElementProxy;)I */
    public static int findNumberOfCommonFrames(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 + -1;
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i2 + -1;
                case 3:
                    if (i1 < 0) { block = 7; continue; }
                case 4:
                    if (i2 < 0) { block = 7; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i1];
                    o4 = ((Object[]) arg2)[i2];
                    o4 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o4).ste;
                    i3 = ((api.java.lang.StackTraceElement) o3).$equals(o4);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i0 = i0 + 1;
                    i1 = i1 + -1;
                    i2 = i2 + -1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }
}
