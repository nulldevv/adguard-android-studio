package lowered.o5;

/** Dimension.java (o5.b) */
public final class Dimension {
    public int a;
    public int b;

    /** a()I */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o5.Dimension) self).b;
        return i0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o5.Dimension) self).a;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.o5.Dimension ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.o5.Dimension.class);
                    i0 = ((api.o5.Dimension) self).a;
                    i2 = ((api.o5.Dimension) arg1).a;
                    if (i0 != i2) { block = 4; continue; }
                case 2:
                    i0 = ((api.o5.Dimension) self).b;
                    iA1 = ((api.o5.Dimension) arg1).b;
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.o5.Dimension) self).a;
        i0 = i0 * 32713;
        i1 = ((api.o5.Dimension) self).b;
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = ((api.o5.Dimension) self).a;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "x";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.o5.Dimension) self).b;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
