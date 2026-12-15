package lowered.w7;

/** constantValues.kt (w7.g) */
public abstract class g {
    /** Ljava/lang/Object; */
    public Object a;

    /** a(LR6/H;)LI7/G; */
    public abstract Object a(Object arg1);

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.w7.g) self).a = arg1;
        return;
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.g) self).a;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self == arg1) { block = 9; continue; }
                case 1:
                    o0 = ((api.w7.g) self).b();
                    i1 = (arg1 instanceof api.w7.g ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.g.class);
                    block = 4; continue;
                case 3:
                    arg1 = o2;
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.w7.g) arg1).b();
                case 6:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    block = 10; continue;
                case 9:
                    iA1 = 1;
                case 10:
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w7.g) self).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w7.g) self).b();
        o0 = api.java.lang.String.valueOf(o0);
        return o0;
    }
}
