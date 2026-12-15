package lowered.q0;

/** LogDataManager.kt (q0.a$l) */
public final class LogDataManager$l {
    /** Ljava/util/List; */
    public Object files;
    public String key;
    /** Lq4/a; */
    public Object fsAdapter;

    /** <init>(Ljava/util/List;Ljava/lang/String;Lq4/a;)V */
    public static void initialize(Object self, Object files, Object key, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "files";
        api.kotlin.jvm.internal.Intrinsics.g(files, o0);
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q0.LogDataManager$l) self).files = files;
        ((api.q0.LogDataManager$l) self).key = key;
        ((api.q0.LogDataManager$l) self).fsAdapter = fsAdapter;
        return;
    }

    /** a()J */
    public static long a(Object self) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q0.LogDataManager$l) self).files;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    l1 = 0L;
                    l3 = l1;
                case 1:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.l4.Url.class);
                case 3:
                    try {
                        o6 = ((api.q0.LogDataManager$l) self).fsAdapter;
                        l5 = ((api.l4.FileSystemAdapter) o6).q(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o6 = api.q0.LogDataManager.e();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "The error occurred while getting length of file ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.Logger) o6).error(o5);
                    l5 = l1;
                case 6:
                    l3 = l3 + l5;
                    block = 1; continue;
                case 7:
                    return l3;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object getFiles(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q0.LogDataManager$l) self).files;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q0.LogDataManager$l) self).key;
        return o0;
    }
}
