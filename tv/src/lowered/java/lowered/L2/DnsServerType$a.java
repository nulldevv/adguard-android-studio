package lowered.L2;

/** DnsServerType.kt (L2.c$a) */
public final class DnsServerType$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.L2.DnsServerType$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LL2/c; */
    public static Object a(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.f(value, o0);
                    o0 = api.L2.DnsServerType.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.L2.DnsServerType.class);
                    o3 = api.L2.DnsServerType.access$getValue$p(o3);
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, value);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.L2.DnsServerType.class);
                    if (o1 != null) { block = 11; continue; }
                case 6:
                    o0 = api.L2.DnsServerType.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.L2.DnsServerType.class);
                    o3 = ((api.java.lang.Enum) o3).name();
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, value);
                    if (i3 == 0) { block = 7; continue; }
                case 9:
                    o2 = o1;
                case 10:
                    o1 = o2;
                    o1 = bridge.Runtime.cast(o1, api.L2.DnsServerType.class);
                case 11:
                    return o1;
            }
        }
    }
}
