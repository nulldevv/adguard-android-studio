package lowered.l0;

/** LogDataManager.kt (l0.a$i) */
public final class LogDataManager$i {
    /** Lo3/c; */
    public Object url;
    public String key;
    /** Lt3/a; */
    public Object fsAdapter;

    /** <init>(Lo3/c;Ljava/lang/String;Lt3/a;)V */
    public static void initialize(Object self, Object url, Object key, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.Intrinsics.f(url, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l0.LogDataManager$i) self).url = url;
        ((api.l0.LogDataManager$i) self).key = key;
        ((api.l0.LogDataManager$i) self).fsAdapter = fsAdapter;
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
                        o0 = ((api.l0.LogDataManager$i) self).fsAdapter;
                        o1 = ((api.l0.LogDataManager$i) self).url;
                        l0 = ((api.o3.FileSystemAdapter) o0).k(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.l0.LogDataManager.a();
                    o1 = ((api.l0.LogDataManager$i) self).url;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting length of file ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).error(o1);
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l0.LogDataManager$i) self).key;
        return o0;
    }

    /** c()Lo3/c; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l0.LogDataManager$i) self).url;
        return o0;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l0.LogDataManager$i) self).fsAdapter;
        o1 = ((api.l0.LogDataManager$i) self).url;
        ((api.o3.FileSystemAdapter) o0).m(o1);
        return;
    }
}
