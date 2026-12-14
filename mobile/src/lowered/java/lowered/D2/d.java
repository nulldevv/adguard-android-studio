package lowered.D2;

/** D2.d */
public final class d {
    /** La1/a; */
    public Object a;
    /** Lt7/a; */
    public Object b;

    /** <init>(La1/a;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "isSystemDarkTheme";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D2.d) self).a = arg1;
        ((api.D2.d) self).b = arg2;
        return;
    }

    /** <init>(La1/a;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.D2.d$a.e;
                case 2:
                    ((api.D2.d) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()LD2/f; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = ((api.D2.d) self).a;
        o0 = ((api.a1.a) o0).e();
        o1 = api.D2.f.$allocate();
        o2 = ((api.D2.d) self).a;
        i2 = ((api.a1.a) o2).J3();
        o3 = ((api.D2.d) self).b;
        i2 = api.D2.e.c(o0, i2, o3);
        o3 = ((api.D2.d) self).b;
        o0 = api.D2.e.a(o0, o3);
        ((api.D2.f) o1).$init(i2, o0);
        return o1;
    }
}
