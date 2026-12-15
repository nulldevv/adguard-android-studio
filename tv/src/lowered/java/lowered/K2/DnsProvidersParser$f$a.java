package lowered.K2;

/** DnsProvidersParser.kt (K2.a$f$a) */
public final class DnsProvidersParser$f$a {
    /** LK2/a$f$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.K2.DnsProvidersParser$f$a.$allocate();
        ((api.K2.DnsProvidersParser$f$a) o0).$init();
        api.K2.DnsProvidersParser$f$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Lf3/a;)Ljava/util/Map; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "providerView";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.f3.DeserializedJsonView) arg1).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.L.h();
                    return arg1;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.K2.DnsProvidersParser$c.c;
                    o3 = ((api.f3.DeserializedJsonView) arg1).p(o2, o3);
                    o3 = bridge.Runtime.cast(o3, api.K2.DnsProvidersParser$c.class);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    o2 = api.m6.Tuples$t.a(o2, o3);
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    if (o2 == null) { block = 3; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 9:
                    arg1 = api.n6.L.s(o1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.f3.DeserializedJsonView.class);
        arg1 = ((api.K2.DnsProvidersParser$f$a) self).a(arg1);
        return arg1;
    }
}
