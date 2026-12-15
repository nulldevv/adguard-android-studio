package lowered.G1;

/** DnsServerType_N85_7efee084.kt (G1.g$a) */
public final class DnsServerType_N85_7efee084$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.G1.DnsServerType_N85_7efee084$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LG1/g; */
    public static Object a(Object self, Object text) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G1.DnsServerType_N85_7efee084.getEntries();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.G1.DnsServerType_N85_7efee084.class);
                    o2 = ((api.G1.DnsServerType_N85_7efee084) o2).getValue();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, text);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.G1.DnsServerType_N85_7efee084.class);
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.G1.DnsServerType_N85_7efee084.Regular;
                case 7:
                    return o1;
            }
        }
    }
}
