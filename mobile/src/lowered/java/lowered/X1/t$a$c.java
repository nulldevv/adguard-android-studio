package lowered.X1;

/** X1.t$a$c */
public final class t$a$c {
    /** LX1/t$a$c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.t$a$c.$allocate();
        ((api.X1.t$a$c) o0).$init();
        api.X1.t$a$c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.X1.t$a) self).$init(o0);
        return;
    }

    /** a(Lo2/D0;Ljava/lang/String;LX1/t$b;)Z */
    public static int a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "row";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = "query";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    arg1 = ((api.o2.D0) arg1).b();
                    arg1 = ((api.o2.y0) arg1).j();
                    iA3 = (arg1 instanceof api.o2.F0$f ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.F0$f.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return iA3;
                case 5:
                    o0 = ((api.o2.F0$f) arg1).e();
                    i1 = 1;
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = api.N8.o.N(o0, arg2, i1);
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = ((api.o2.F0$f) arg1).f();
                    iA1 = api.N8.o.N(arg1, arg2, i1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA3 = i1;
                case 10:
                    return iA3;
            }
        }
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
                    iA1 = (arg1 instanceof api.X1.t$a$c ? 1 : 0);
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
        i0 = -1103585558;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Name";
        return o0;
    }
}
