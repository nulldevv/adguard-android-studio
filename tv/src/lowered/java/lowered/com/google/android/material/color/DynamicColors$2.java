package lowered.com.google.android.material.color;

/** DynamicColors.java (com.google.android.material.color.DynamicColors$2) */
public final class DynamicColors$2 {
    /** Ljava/lang/Long; */
    public Object version;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isSupported()Z */
    public static int isSupported(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.color.DynamicColors$2) self).version;
                    i1 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    try {
                        o0 = api.android.os.Build.class;
                        o2 = "getLong";
                        o3 = api.java.lang.String.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o2, o3);
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                        o2 = "ro.build.version.oneui";
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        i3 = 0;
                        o3 = null;
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o3, o2);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Long.class);
                        ((api.java.lang.Long) o0).longValue();
                        ((api.com.google.android.material.color.DynamicColors$2) self).version = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    l2 = -1L;
                    o0 = api.java.lang.Long.valueOf(l2);
                    ((api.com.google.android.material.color.DynamicColors$2) self).version = o0;
                case 4:
                    o0 = ((api.com.google.android.material.color.DynamicColors$2) self).version;
                    l2 = ((api.java.lang.Long) o0).longValue();
                    l4 = 40100L;
                    i0 = Long.compare(l2, l4);
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    return i1;
            }
        }
    }
}
