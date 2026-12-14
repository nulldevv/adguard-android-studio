package lowered.e7;

/** e7.f$f */
public final class f$f {
    /** Le7/f; */
    public Object e;

    /** <init>(Le7/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.e7.f$f) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(LJ7/g;)Le7/g; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    arg1 = api.e7.g.$allocate();
                    o0 = ((api.e7.f$f) self).e;
                    o2 = api.e7.f.I0(o0);
                    o3 = ((api.e7.f$f) self).e;
                    o4 = ((api.e7.f) o3).M0();
                    o0 = ((api.e7.f$f) self).e;
                    o0 = api.e7.f.H0(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    i5 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = ((api.e7.f$f) self).e;
                    o6 = api.e7.f.J0(o0);
                    o1 = arg1;
                    ((api.e7.g) o1).$init(o2, o3, o4, i5, o6);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J7.g.class);
        arg1 = ((api.e7.f$f) self).a(arg1);
        return arg1;
    }
}
