package lowered.q0;

/** LogDataManager.kt (q0.a$n) */
public final class LogDataManager$n {
    /** Ll4/e; */
    public Object url;
    public String key;
    /** Lq4/a; */
    public Object fsAdapter;

    /** <init>(Ll4/e;Ljava/lang/String;Lq4/a;)V */
    public static void initialize(Object self, Object url, Object key, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.g(url, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q0.LogDataManager$n) self).url = url;
        ((api.q0.LogDataManager$n) self).key = key;
        ((api.q0.LogDataManager$n) self).fsAdapter = fsAdapter;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.q0.LogDataManager$n) self).fsAdapter;
                        o1 = ((api.q0.LogDataManager$n) self).url;
                        l0 = ((api.l4.FileSystemAdapter) o0).q(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.q0.LogDataManager.e();
                    o1 = ((api.q0.LogDataManager$n) self).url;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting length of file ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).error(o1);
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q0.LogDataManager$n) self).key;
        return o0;
    }

    /** c()Ll4/e; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q0.LogDataManager$n) self).url;
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.q0.LogDataManager$n) self).fsAdapter;
        o1 = ((api.q0.LogDataManager$n) self).url;
        ((api.l4.FileSystemAdapter) o0).m(o1);
        return;
    }
}
