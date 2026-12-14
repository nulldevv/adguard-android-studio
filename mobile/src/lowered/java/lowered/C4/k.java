package lowered.C4;

/** C4.k */
public final class k {
    /** LD4/p; */
    public Object v;

    /** <init>(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Lm3/e;Ly4/e;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        o0 = "activity";
        o2 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "name";
        o5 = arg2;
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "themeStrategy";
        o9 = arg3;
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "bus";
        o3 = arg4;
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "dialogLaunchGuard";
        o4 = arg5;
        api.kotlin.jvm.internal.p.g(o4, o0);
        o0 = api.I4.n.class;
        o6 = api.kotlin.jvm.internal.H.b(o0);
        o7 = api.I4.m.$allocate();
        ((api.I4.m) o7).$init();
        o8 = api.y4.g.SingleChoice;
        o1 = self;
        o10 = arg6;
        ((api.C4.a) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10);
        return;
    }

    /** A(Lkotlin/jvm/functions/Function1;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.D4.q.$allocate();
        ((api.D4.q) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.D4.q) o0).b();
        ((api.C4.k) self).v = arg1;
        return;
    }

    /** i()LC4/j; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C4.k) self).z();
        return o0;
    }

    /** z()LC4/m; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null;
        int i2 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = ((api.C4.k) self).v;
                    if (o11 == null) { block = 2; continue; }
                case 1:
                    o12 = api.C4.m.$allocate();
                    o1 = ((api.C4.a) self).t();
                    ((api.C4.a) self).r();
                    o3 = ((api.C4.a) self).q();
                    o4 = ((api.C4.a) self).p();
                    o5 = ((api.C4.a) self).s();
                    o6 = ((api.C4.a) self).v();
                    o0 = ((api.C4.a) self).o();
                    o0 = ((api.C5.b) o0).a();
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.C4.e.class);
                    i8 = ((api.C4.a) self).u();
                    i9 = ((api.C4.a) self).n();
                    i10 = ((api.C4.a) self).l();
                    i2 = 0;
                    o2 = null;
                    o0 = o12;
                    ((api.C4.m) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, i9, i10, o11);
                    return o12;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Adapter is not configured";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
