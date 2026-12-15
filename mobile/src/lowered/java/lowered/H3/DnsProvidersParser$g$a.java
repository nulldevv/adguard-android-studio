package lowered.H3;

/** DnsProvidersParser.kt (H3.a$g$a) */
public final class DnsProvidersParser$g$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.H3.DnsProvidersParser$g$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H3.DnsProvidersParser$g$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LH3/a$g; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = api.H3.DnsProvidersParser$g.$allocate();
                    o1 = "id";
                    o1 = ((api.c4.DeserializedJsonView) view).b(o1);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i3 = i1;
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    o1 = "providerId";
                    o1 = ((api.c4.DeserializedJsonView) view).b(o1);
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i4 = i1;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    o1 = "name";
                    o1 = ((api.c4.DeserializedJsonView) view).p(o1);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o1 = "";
                case 8:
                    o5 = o1;
                    o1 = "type";
                    o1 = ((api.c4.DeserializedJsonView) view).p(o1);
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = "dns";
                case 10:
                    o6 = o1;
                    o1 = "upstreams";
                    o2 = api.H3.DnsProvidersParser$g$a$a.e;
                    o1 = ((api.c4.DeserializedJsonView) view).m(o1, o2);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = api.f7.q.m();
                case 12:
                    o7 = o1;
                    o1 = "features";
                    o2 = api.H3.DnsProvidersParser$g$a$b.e;
                    view = ((api.c4.DeserializedJsonView) view).m(o1, o2);
                    if (view != null) { block = 14; continue; }
                case 13:
                    view = api.f7.q.m();
                case 14:
                    o1 = o0;
                    i2 = i3;
                    i3 = i4;
                    o4 = o5;
                    o5 = o6;
                    o6 = o7;
                    o7 = view;
                    ((api.H3.DnsProvidersParser$g) o1).$init(i2, i3, o4, o5, o6, o7);
                    return o0;
            }
        }
    }
}
