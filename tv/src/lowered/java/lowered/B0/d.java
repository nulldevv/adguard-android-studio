package lowered.B0;

/** B0.d */
public final class d {
    /** LB0/c; */
    public Object a;

    /** <init>(LB0/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.B0.d) self).a = arg1;
        return;
    }

    /** a(Lz2/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "conflict";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = (arg1 instanceof api.z2.c$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.B0.d) self).dismiss();
                    return;
                case 2:
                    i0 = (arg1 instanceof api.z2.c$b ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.z2.c$b.class);
                    arg1 = ((api.z2.c$b) arg1).b();
                    i0 = (arg1 instanceof api.z2.j$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.j.q1;
                    block = 7; continue;
                case 5:
                    i0 = (arg1 instanceof api.z2.j$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    iA1 = api.e.j.p1;
                case 7:
                    o0 = ((api.B0.d) self).a;
                    o1 = api.B0.a.Protection;
                    o2 = api.B0.c$b.b;
                    o3 = api.B0.d$a.$allocate();
                    ((api.B0.d$a) o3).$init(iA1);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.P3.f$a.c(o0, o1, o2, o3, o4, i5, o6);
                    return;
                case 8:
                    iA1 = (arg1 instanceof api.z2.j$a ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.B0.d) self).dismiss();
                    return;
                case 10:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.B0.d) self).a;
        o1 = api.B0.c$b.b;
        ((api.P3.b) o0).k(o1);
        return;
    }
}
