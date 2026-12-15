package lowered.H3;

/** DnsServersManager.kt (H3.d$l$a) */
public final class DnsServersManager$l$a {
    public int e;
    public String i;
    /** Ljava/util/List; */
    public Object j;

    /** <init>(ILjava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.H3.DnsServersManager$l$a) self).e = arg1;
        ((api.H3.DnsServersManager$l$a) self).i = arg2;
        ((api.H3.DnsServersManager$l$a) self).j = arg3;
        arg1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.H3.DnsServersManager$l$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.H3.DnsServersManager$l$a) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.I3.DnsServer.class);
                    i2 = ((api.I3.DnsServer) o2).getId();
                    if (i2 != i0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsServer.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.H3.DnsServersManager$l$a) self).i;
                    o0 = ((api.H3.DnsServersManager$l$a) self).j;
                    ((api.I3.DnsServer) o1).setName(arg1);
                    ((api.I3.DnsServer) o1).setUpstreams(o0);
                case 7:
                    return;
            }
        }
    }
}
