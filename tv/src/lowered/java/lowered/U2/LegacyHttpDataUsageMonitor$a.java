package lowered.U2;

/** LegacyHttpDataUsageMonitor.kt (U2.b$a) */
public final class LegacyHttpDataUsageMonitor$a {
    /** LU2/b; */
    public Object a;

    /** <init>(LU2/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.U2.LegacyHttpDataUsageMonitor$a) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/net/URL;J)V */
    public static void a(Object self, Object url, long bytesTransmitted) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "url";
                    api.kotlin.jvm.internal.Intrinsics.f(url, o0);
                    o0 = ((api.U2.LegacyHttpDataUsageMonitor$a) self).a;
                    o0 = api.U2.LegacyHttpDataUsageMonitor.b(o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.T2.HttpDataUsage$c.class);
                    o2 = ((api.java.net.URL) url).$toString();
                    o3 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.T2.HttpDataUsage$c) o1).a(o2, bytesTransmitted);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
