package lowered.L2;

/** DnsServersViewModel.kt (L2.f$o) */
public final class DnsServersViewModel$o {
    /** LL2/f; */
    public Object e;
    public int i;

    /** <init>(LL2/f;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.L2.DnsServersViewModel$o) self).e = arg1;
        ((api.L2.DnsServersViewModel$o) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L2.DnsServersViewModel$o) self).e;
                    o0 = api.L2.DnsServersViewModel.g(o0);
                    o0 = ((api.y.DnsFilteringManager) o0).N1();
                    i1 = ((api.L2.DnsServersViewModel$o) self).i;
                    o0 = ((api.java.util.List) o0).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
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
                    i2 = -1;
                case 6:
                    o0 = ((api.L2.DnsServersViewModel$o) self).e;
                    o0 = api.L2.DnsServersViewModel.g(o0);
                    i1 = ((api.L2.DnsServersViewModel$o) self).i;
                    ((api.y.DnsFilteringManager) o0).n8(i1);
                    o0 = api.java.lang.Integer.valueOf(i2);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L2.DnsServersViewModel$o) self).a();
        return o0;
    }
}
