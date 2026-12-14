package lowered.S4;

/** S4.d */
public final class d {
    public String a;
    public int b;
    public int c;
    /** Ljava/lang/Integer; */
    public Object d;

    /** <init>(Ljava/lang/String;IILjava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "group";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S4.d) self).a = arg1;
        ((api.S4.d) self).b = arg2;
        ((api.S4.d) self).c = arg3;
        ((api.S4.d) self).d = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;IILjava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = arg2;
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA4 = 0;
                    arg4 = null;
                case 4:
                    ((api.S4.d) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S4.d) self).a;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S4.d) self).c;
        return i0;
    }

    /** c()Ljava/lang/Integer; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S4.d) self).d;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S4.d) self).b;
        return i0;
    }
}
