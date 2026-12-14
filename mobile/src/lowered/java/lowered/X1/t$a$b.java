package lowered.X1;

/** X1.t$a$b */
public final class t$a$b {
    /** LX1/t$a$b; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.X1.t$a$b.$allocate();
        ((api.X1.t$a$b) o0).$init();
        api.X1.t$a$b.a = o0;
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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "row";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.o2.D0) arg1).b();
                    arg1 = ((api.o2.y0) arg1).e();
                    iA2 = (arg1 instanceof api.o2.A0$b ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.A0$b.class);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    if (arg3 == null) { block = 13; continue; }
                case 4:
                    arg3 = ((api.X1.t$b) arg3).b();
                    if (arg3 == null) { block = 13; continue; }
                case 5:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) arg3).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o2 = api.N8.o.m(o2);
                    if (o2 == null) { block = 6; continue; }
                case 8:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 6; continue;
                case 9:
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA1 = ((api.o2.A0$b) arg1).a();
                    o0 = api.java.lang.Integer.valueOf(iA1);
                case 11:
                    iA1 = api.f7.q.b0(o1, o0);
                    iA3 = 1;
                    if (iA1 != iA3) { block = 13; continue; }
                case 12:
                    iA2 = iA3;
                case 13:
                    return iA2;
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
                    iA1 = (arg1 instanceof api.X1.t$a$b ? 1 : 0);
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
        i0 = 0x16a6ea79;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Ids";
        return o0;
    }
}
