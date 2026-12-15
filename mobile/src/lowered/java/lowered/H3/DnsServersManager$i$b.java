package lowered.H3;

/** DnsServersManager.kt (H3.d$i$b) */
public final class DnsServersManager$i$b {
    /** LH3/d; */
    public Object e;
    public int i;

    /** <init>(LH3/d;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.H3.DnsServersManager$i$b) self).e = arg1;
        ((api.H3.DnsServersManager$i$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.H3.DnsServersManager$i$b) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.H3.DnsServersManager$i$b) self).e;
                    o0 = api.H3.DnsServersManager.c(o0);
                    i1 = ((api.H3.DnsServersManager$i$b) self).i;
                    o0 = ((api.java.util.List) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    i4 = -1;
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I3.DnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    if (i3 != i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i2 = i4;
                case 6:
                    if (i2 == i4) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg1).remove(i2);
                case 8:
                    return;
            }
        }
    }
}
