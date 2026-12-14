package lowered.G0;

/** G0.d */
public final class d {
    /** LG0/c; */
    public Object a;

    /** <init>(LG0/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G0.d) self).a = arg1;
        return;
    }

    /** a(Lw3/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "conflict";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.w3.c$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.G0.d) self).dismiss();
                    return;
                case 2:
                    i0 = (arg1 instanceof api.w3.c$b ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.w3.c$b.class);
                    arg1 = ((api.w3.c$b) arg1).b();
                    i0 = (arg1 instanceof api.w3.j$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.l.dt;
                    block = 7; continue;
                case 5:
                    i0 = (arg1 instanceof api.w3.j$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    iA1 = api.e.l.ct;
                case 7:
                    o0 = ((api.G0.d) self).a;
                    o1 = api.G0.a.Protection;
                    o2 = api.G0.c$b.b;
                    o3 = api.G0.d$a.$allocate();
                    ((api.G0.d$a) o3).$init(iA1);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.S4.f$a.c(o0, o1, o2, o3, o4, i5, o6);
                    return;
                case 8:
                    iA1 = (arg1 instanceof api.w3.j$a ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.G0.d) self).dismiss();
                    return;
                case 10:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G0.d) self).a;
        o1 = api.G0.c$b.b;
        ((api.S4.b) o0).k(o1);
        return;
    }
}
