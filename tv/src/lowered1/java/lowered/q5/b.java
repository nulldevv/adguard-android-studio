package lowered.q5;

/** q5.b */
public final class b {
    public int c;
    public int d;

    /** <init>(Lq5/g;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.q5.g) self).$init(arg1);
        ((api.q5.b) self).c = arg2;
        ((api.q5.b) self).d = arg3;
        return;
    }

    /** c(Lr5/a;[B)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q5.b) self).d;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 11; continue; }
                case 2:
                    i2 = 62;
                    i3 = 31;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    if (i1 != i3) { block = 10; continue; }
                case 4:
                    if (i0 > i2) { block = 10; continue; }
                case 5:
                    i4 = 5;
                    ((api.r5.a) arg1).c(i3, i4);
                    if (i0 <= i2) { block = 7; continue; }
                case 6:
                    i2 = i0 + -31;
                    i3 = 16;
                    ((api.r5.a) arg1).c(i2, i3);
                    block = 10; continue;
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i2 = api.java.lang.Math.min(i0, i3);
                    ((api.r5.a) arg1).c(i2, i4);
                    block = 10; continue;
                case 9:
                    i2 = i0 + -31;
                    ((api.r5.a) arg1).c(i2, i4);
                case 10:
                    i2 = ((api.q5.b) self).c;
                    i2 = i2 + i1;
                    i2 = ((byte[]) arg2)[i2];
                    i3 = 8;
                    ((api.r5.a) arg1).c(i2, i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "<";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.q5.b) self).c;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "::";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.q5.b) self).c;
        i2 = ((api.q5.b) self).d;
        i1 = i1 + i2;
        i1 = i1 + -1;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 62;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
