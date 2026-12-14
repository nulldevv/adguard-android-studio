package lowered.w;

/** w.c$d$b */
public final class c$d$b {
    public String a;
    /** Lw/c; */
    public Object b;
    public String c;

    /** <init>(Lw/c;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.w.c$d$b) self).b = arg1;
        ((api.w.c$d$b) self).c = arg2;
        ((api.java.lang.Object) self).$init();
        arg1 = "server";
        ((api.w.c$d$b) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extra";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    o1 = "getString(...)";
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.w.c$d$b) self).b;
                    arg1 = api.w.c.U1(arg1);
                    i0 = api.e.j.n;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    return arg1;
                case 2:
                    o0 = ((api.w.c$d$b) self).b;
                    o2 = api.w.b$b$a.$allocate();
                    o3 = ((api.w.c$d$b) self).c;
                    ((api.w.b$b$a) o2).$init(o3);
                    iA1 = api.w.c.R1(o0, arg1, o2);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.e.j.k;
                    block = 5; continue;
                case 4:
                    iA1 = api.e.j.l;
                case 5:
                    o0 = ((api.w.c$d$b) self).b;
                    o0 = api.w.c.U1(o0);
                    arg1 = ((api.android.content.Context) o0).getString(iA1);
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w.c$d$b) self).a;
        return o0;
    }
}
