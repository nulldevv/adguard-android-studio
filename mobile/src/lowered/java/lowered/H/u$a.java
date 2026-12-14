package lowered.H;

/** H.u$a */
public final class u$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.H.u$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.H.u$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LH/u; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.z1.l.$allocate();
                    i8 = 63;
                    i9 = 0;
                    o9 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = o0;
                    ((api.z1.l) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
                    o0 = ((api.z1.l) o0).b(arg1);
                    o1 = "uid";
                    arg1 = ((api.c4.a) arg1).b(o1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                case 2:
                    i2 = iA1;
                    block = 4; continue;
                case 3:
                    iA1 = -1;
                    block = 2; continue;
                case 4:
                    arg1 = api.H.u.$allocate();
                    o3 = ((api.z1.l) o0).h();
                    o4 = ((api.z1.l) o0).c();
                    o5 = ((api.z1.l) o0).d();
                    o6 = ((api.z1.l) o0).e();
                    o7 = ((api.z1.l) o0).f();
                    o8 = ((api.z1.l) o0).g();
                    o1 = arg1;
                    ((api.H.u) o1).$init(i2, o3, o4, o5, o6, o7, o8);
                    return arg1;
            }
        }
    }
}
