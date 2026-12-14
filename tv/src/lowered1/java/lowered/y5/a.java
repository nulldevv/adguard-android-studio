package lowered.y5;

/** y5.a */
public final class a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LA5/g;III)Lr5/b; */
    public static Object b(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A5.g) arg1).a();
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.A5.b) arg1).e();
                    i1 = ((api.A5.b) arg1).d();
                    arg4 = arg4 * 2;
                    i2 = i0 + arg4;
                    arg4 = arg4 + i1;
                    arg2 = api.java.lang.Math.max(arg2, i2);
                    arg3 = api.java.lang.Math.max(arg3, arg4);
                    i2 = arg2 / i2;
                    arg4 = arg3 / arg4;
                    arg4 = api.java.lang.Math.min(i2, arg4);
                    i2 = i0 * arg4;
                    i2 = arg2 - i2;
                    i2 = i2 / 2;
                    i3 = i1 * arg4;
                    i3 = arg3 - i3;
                    i3 = i3 / 2;
                    o4 = api.r5.b.$allocate();
                    ((api.r5.b) o4).$init(arg2, arg3);
                    arg2 = 0;
                    oA1 = null;
                    arg3 = arg2;
                case 2:
                    if (arg3 >= i1) { block = 9; continue; }
                case 3:
                    i5 = arg2;
                    i6 = i2;
                case 4:
                    if (i5 >= i0) { block = 8; continue; }
                case 5:
                    i7 = ((api.A5.b) arg1).b(i5, arg3);
                    i8 = 1;
                    if (i7 != i8) { block = 7; continue; }
                case 6:
                    ((api.r5.b) o4).h(i6, i3, arg4, arg4);
                case 7:
                    i5 = i5 + 1;
                    i6 = i6 + arg4;
                    block = 4; continue;
                case 8:
                    arg3 = arg3 + 1;
                    i3 = i3 + arg4;
                    block = 2; continue;
                case 9:
                    return o4;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 12; continue; }
                case 1:
                    o0 = api.o5.a.QR_CODE;
                    if (arg2 != o0) { block = 11; continue; }
                case 2:
                    if (arg3 < 0) { block = 10; continue; }
                case 3:
                    if (arg4 < 0) { block = 10; continue; }
                case 4:
                    arg2 = api.z5.a.L;
                    i0 = 4;
                    if (arg5 == null) { block = 9; continue; }
                case 5:
                    o1 = api.o5.c.ERROR_CORRECTION;
                    i2 = ((api.java.util.Map) arg5).containsKey(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.java.util.Map) arg5).get(o1);
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    arg2 = api.z5.a.valueOf(arg2);
                case 7:
                    o1 = api.o5.c.MARGIN;
                    i2 = ((api.java.util.Map) arg5).containsKey(o1);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Map) arg5).get(o1);
                    o0 = ((api.java.lang.Object) o0).$toString();
                    i0 = api.java.lang.Integer.parseInt(o0);
                case 9:
                    arg1 = api.A5.c.n(arg1, arg2, arg5);
                    arg1 = api.y5.a.b(arg1, arg3, arg4, i0);
                    return arg1;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg5 = "Requested dimensions are too small: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg5);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = 120;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg4);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    oA4 = "Can only encode QR_CODE, but got ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Found empty contents";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
