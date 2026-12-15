package lowered.H3;

/** DnsServersManager.kt (H3.d$l) */
public final class DnsServersManager$l {
    /** LH3/d; */
    public Object e;
    public int i;
    public String j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>(LH3/d;ILjava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.H3.DnsServersManager$l) self).e = arg1;
        ((api.H3.DnsServersManager$l) self).i = arg2;
        ((api.H3.DnsServersManager$l) self).j = arg3;
        ((api.H3.DnsServersManager$l) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LH3/d$c;)LH3/d$c; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.H3.DnsServersManager$c) arg1).b();
                    i1 = ((api.H3.DnsServersManager$l) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.I3.DnsServer.class);
                    i3 = ((api.I3.DnsServer) o3).getId();
                    if (i3 != i1) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsServer.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.H3.DnsServersManager$l) self).j;
                    o1 = ((api.H3.DnsServersManager$l) self).k;
                    ((api.I3.DnsServer) o2).setName(o0);
                    ((api.I3.DnsServer) o2).setUpstreams(o1);
                case 7:
                    o0 = ((api.H3.DnsServersManager$l) self).e;
                    o1 = api.H3.DnsServersManager$l$a.$allocate();
                    i2 = ((api.H3.DnsServersManager$l) self).i;
                    o3 = ((api.H3.DnsServersManager$l) self).j;
                    o4 = ((api.H3.DnsServersManager$l) self).k;
                    ((api.H3.DnsServersManager$l$a) o1).$init(i2, o3, o4);
                    api.H3.DnsServersManager.d(o0, o1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.H3.DnsServersManager$c.class);
        arg1 = ((api.H3.DnsServersManager$l) self).a(arg1);
        return arg1;
    }
}
