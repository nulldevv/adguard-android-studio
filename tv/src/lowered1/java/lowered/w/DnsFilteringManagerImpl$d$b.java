package lowered.w;

/** DnsFilteringManagerImpl.kt (w.c$d$b) */
public final class DnsFilteringManagerImpl$d$b {
    public String extraKey;
    /** Lw/c; */
    public Object b;
    public String c;

    /** <init>(Lw/c;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.w.DnsFilteringManagerImpl$d$b) self).b = arg1;
        ((api.w.DnsFilteringManagerImpl$d$b) self).c = arg2;
        ((api.java.lang.Object) self).$init();
        arg1 = "server";
        ((api.w.DnsFilteringManagerImpl$d$b) self).extraKey = arg1;
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object extra) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extra";
                    api.kotlin.jvm.internal.Intrinsics.f(extra, o0);
                    i0 = ((api.java.lang.CharSequence) extra).length();
                    o1 = "getString(...)";
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    extra = ((api.w.DnsFilteringManagerImpl$d$b) self).b;
                    extra = api.w.c.U1(extra);
                    i0 = api.e.j.n;
                    extra = ((api.android.content.Context) extra).getString(i0);
                    api.kotlin.jvm.internal.Intrinsics.e(extra, o1);
                    return extra;
                case 2:
                    o0 = ((api.w.DnsFilteringManagerImpl$d$b) self).b;
                    o2 = api.w.DnsFilteringManager$b$a.$allocate();
                    o3 = ((api.w.DnsFilteringManagerImpl$d$b) self).c;
                    ((api.w.DnsFilteringManager$b$a) o2).$init(o3);
                    iA1 = api.w.c.R1(o0, extra, o2);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.j.k;
                    block = 5; continue;
                case 4:
                    iA1 = api.e.j.l;
                case 5:
                    o0 = ((api.w.DnsFilteringManagerImpl$d$b) self).b;
                    o0 = api.w.c.U1(o0);
                    extra = ((api.android.content.Context) o0).getString(iA1);
                    api.kotlin.jvm.internal.Intrinsics.e(extra, o1);
                    return extra;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object getExtraKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.DnsFilteringManagerImpl$d$b) self).extraKey;
        return o0;
    }
}
