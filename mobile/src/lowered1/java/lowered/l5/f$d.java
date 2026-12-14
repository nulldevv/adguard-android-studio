package lowered.l5;

/** l5.f$d */
public final class f$d {
    /** Ll5/f$d; */
    public static Object a;
    public static boolean b;
    /** Ll5/a; */
    public static Object c;
    public static boolean d;
    public static boolean e;
    /** Ll5/g; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.l5.f$d.$allocate();
        ((api.l5.f$d) o0).$init();
        api.l5.f$d.a = o0;
        i0 = 1;
        api.l5.f$d.b = i0;
        o1 = api.l5.a.Default;
        api.l5.f$d.c = o1;
        api.l5.f$d.d = i0;
        o0 = api.l5.g.On;
        api.l5.f$d.f = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ll5/g; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l5.f$d.f;
        return o0;
    }

    /** b()Ll5/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l5.f$d.c;
        return o0;
    }

    /** c()Ll5/f; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l5.f$a.a(self);
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l5.f$d.e;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l5.f$d.d;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (arg1 instanceof api.l5.f$d ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1061405647;
        return i0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l5.f$d.b;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "OnAnimated";
        return o0;
    }
}
