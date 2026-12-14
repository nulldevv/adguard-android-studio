package lowered.g3;

/** g3.d$d */
public final class d$d {
    public int a;
    /** Lt7/a; */
    public Object b;
    public boolean c;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.g3.d$d) o0).$init(i1, o2, i3, i4, o5);
        return;
    }

    /** <init>(ILt7/a;Z)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "getLocale";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.g3.d$d) self).a = arg1;
        ((api.g3.d$d) self).b = arg2;
        ((api.g3.d$d) self).c = arg3;
        return;
    }

    /** <init>(ILt7/a;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                case 2:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.g3.d$d$a.e;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = 1;
                case 6:
                    ((api.g3.d$d) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g3.d$d) self).c;
        return i0;
    }

    /** b()Lt7/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.d$d) self).b;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g3.d$d) self).a;
        return i0;
    }
}
