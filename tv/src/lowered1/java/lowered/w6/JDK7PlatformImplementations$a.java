package lowered.w6;

/** JDK7PlatformImplementations.kt (w6.a$a) */
public final class JDK7PlatformImplementations$a {
    /** Lw6/a$a; */
    public static Object a;
    /** Ljava/lang/Integer; */
    public static Object sdkVersion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.w6.JDK7PlatformImplementations$a.$allocate();
                    ((api.w6.JDK7PlatformImplementations$a) o0).$init();
                    api.w6.JDK7PlatformImplementations$a.a = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "android.os.Build$VERSION";
                        o1 = api.java.lang.Class.forName(o1);
                        o2 = "SDK_INT";
                        o1 = ((api.java.lang.Class) o1).getField(o2);
                        o1 = ((api.java.lang.reflect.Field) o1).get(o0);
                        i2 = (o1 instanceof api.java.lang.Integer ? 1 : 0);
                        if (i2 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o0;
                case 5:
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    i2 = ((api.java.lang.Number) o1).intValue();
                    if (i2 <= 0) { block = 8; continue; }
                case 7:
                    o0 = o1;
                case 8:
                    api.w6.JDK7PlatformImplementations$a.sdkVersion = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }
}
