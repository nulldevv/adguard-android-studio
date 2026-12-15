package lowered.I1;

/** DnsServer_N90_53d8b62d.kt (I1.b$a) */
public final class DnsServer_N90_53d8b62d$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I1.DnsServer_N90_53d8b62d$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I1.DnsServer_N90_53d8b62d$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LI1/b; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "id";
                    o0 = ((api.c4.DeserializedJsonView) view).b(o0);
                    if (o0 == null) { block = 16; continue; }
                case 1:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    o0 = "providerId";
                    o0 = ((api.c4.DeserializedJsonView) view).b(o0);
                    if (o0 == null) { block = 15; continue; }
                case 2:
                    i3 = ((api.java.lang.Number) o0).intValue();
                    o0 = "name";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "";
                case 4:
                    o4 = o0;
                    o0 = "type";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "Regular";
                case 6:
                    o1 = api.I1.DnsServerType_N90_53d8b62d.Companion;
                    o5 = ((api.I1.DnsServerType_N90_53d8b62d$a) o1).a(o0);
                    o0 = "upstreams";
                    o1 = api.I1.DnsServer_N90_53d8b62d$a$a.e;
                    o0 = ((api.c4.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o6 = o0;
                    block = 10; continue;
                case 9:
                    o0 = api.f7.q.m();
                    block = 8; continue;
                case 10:
                    o0 = "parallelResolve";
                    view = ((api.c4.DeserializedJsonView) view).g(o0);
                    if (view == null) { block = 13; continue; }
                case 11:
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                case 12:
                    i7 = iA1;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    view = null;
                    block = 12; continue;
                case 14:
                    view = api.I1.DnsServer_N90_53d8b62d.$allocate();
                    o1 = view;
                    ((api.I1.DnsServer_N90_53d8b62d) o1).$init(i2, i3, o4, o5, o6, i7);
                    return view;
                case 15:
                    view = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Missing required field: providerId";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) view).$init(o0);
                    throw (Throwable) view;
                case 16:
                    view = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Missing required field: id";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) view).$init(o0);
                    throw (Throwable) view;
            }
        }
    }
}
