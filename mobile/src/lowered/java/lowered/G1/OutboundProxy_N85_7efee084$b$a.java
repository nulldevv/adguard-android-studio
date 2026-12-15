package lowered.G1;

/** OutboundProxy_N85_7efee084.kt (G1.q$b$a) */
public final class OutboundProxy_N85_7efee084$b$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.G1.OutboundProxy_N85_7efee084$b$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.G1.OutboundProxy_N85_7efee084$b$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LG1/q$b; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "proxyHost";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o3 = o1;
                    block = 3; continue;
                case 2:
                    o3 = o0;
                case 3:
                    o0 = "proxyPort";
                    o0 = ((api.c4.DeserializedJsonView) view).b(o0);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i4 = i0;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    o0 = "proxyMode";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    o0 = api.G1.OutboundProxyMode_N85_7efee084.valueOf(o0);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o5 = o0;
                    block = 11; continue;
                case 10:
                    o0 = api.G1.OutboundProxyMode_N85_7efee084.DIRECT;
                    block = 9; continue;
                case 11:
                    o0 = "username";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 != null) { block = 13; continue; }
                case 12:
                    o6 = o1;
                    block = 14; continue;
                case 13:
                    o6 = o0;
                case 14:
                    o0 = "password";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    o7 = o1;
                    block = 17; continue;
                case 16:
                    o7 = o0;
                case 17:
                    o0 = "filterDnsRequests";
                    o0 = ((api.c4.DeserializedJsonView) view).g(o0);
                    if (o0 == null) { block = 20; continue; }
                case 18:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 19:
                    i8 = i0;
                    block = 21; continue;
                case 20:
                    i0 = 1;
                    block = 19; continue;
                case 21:
                    o0 = "trustAnyCertificate";
                    o0 = ((api.c4.DeserializedJsonView) view).g(o0);
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i9 = i0;
                    block = 24; continue;
                case 23:
                    i9 = i2;
                case 24:
                    o0 = "udpThroughSocks5Enabled";
                    view = ((api.c4.DeserializedJsonView) view).g(o0);
                    if (view == null) { block = 26; continue; }
                case 25:
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    i10 = iA1;
                    block = 27; continue;
                case 26:
                    i10 = i2;
                case 27:
                    view = api.G1.OutboundProxy_N85_7efee084$b.$allocate();
                    o2 = view;
                    ((api.G1.OutboundProxy_N85_7efee084$b) o2).$init(o3, i4, o5, o6, o7, i8, i9, i10);
                    return view;
            }
        }
    }
}
