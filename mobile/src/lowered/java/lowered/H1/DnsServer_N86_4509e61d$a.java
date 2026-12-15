package lowered.H1;

/** DnsServer_N86_4509e61d.kt (H1.h$a) */
public final class DnsServer_N86_4509e61d$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.H1.DnsServer_N86_4509e61d$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H1.DnsServer_N86_4509e61d$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LH1/h; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "id";
                    o0 = ((api.c4.DeserializedJsonView) view).b(o0);
                    i1 = -2147483648;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i3 = i0;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    o0 = "providerId";
                    o0 = ((api.c4.DeserializedJsonView) view).b(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Integer) o0).intValue();
                case 5:
                    i4 = i1;
                    o0 = "name";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "";
                case 7:
                    o5 = o0;
                    o0 = "type";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o1 = api.H1.DnsServerType_N86_4509e61d.Companion;
                    o0 = ((api.H1.DnsServerType_N86_4509e61d$a) o1).a(o0);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o6 = o0;
                    block = 12; continue;
                case 11:
                    o0 = api.H1.DnsServerType_N86_4509e61d.Regular;
                    block = 10; continue;
                case 12:
                    o0 = "upstreams";
                    o1 = api.H1.DnsServer_N86_4509e61d$a$a.e;
                    o0 = ((api.c4.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o7 = o0;
                    block = 16; continue;
                case 15:
                    o0 = api.f7.q.m();
                    block = 14; continue;
                case 16:
                    o0 = "parallelResolve";
                    view = ((api.c4.DeserializedJsonView) view).g(o0);
                    if (view == null) { block = 19; continue; }
                case 17:
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                case 18:
                    i8 = iA1;
                    block = 20; continue;
                case 19:
                    iA1 = 0;
                    view = null;
                    block = 18; continue;
                case 20:
                    view = api.H1.DnsServer_N86_4509e61d.$allocate();
                    o2 = view;
                    ((api.H1.DnsServer_N86_4509e61d) o2).$init(i3, i4, o5, o6, o7, i8);
                    return view;
            }
        }
    }
}
