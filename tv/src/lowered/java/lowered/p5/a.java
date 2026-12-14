package lowered.p5;

/** p5.a */
public final class a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Ljava/lang/String;Lo5/a;IILjava/nio/charset/Charset;II)Lr5/b; */
    public static Object b(Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o5.a.AZTEC;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg1 = api.q5.c.d(arg1, arg6, arg7, arg5);
                    arg1 = api.p5.a.c(arg1, arg3, arg4);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "Can only encode AZTEC, but got ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Lq5/a;II)Lr5/b; */
    public static Object c(Object arg1, int arg2, int arg3) throws Throwable {
        Object o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.q5.a) arg1).a();
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.r5.b) arg1).f();
                    i1 = ((api.r5.b) arg1).e();
                    arg2 = api.java.lang.Math.max(arg2, i0);
                    arg3 = api.java.lang.Math.max(arg3, i1);
                    i2 = arg2 / i0;
                    i3 = arg3 / i1;
                    i2 = api.java.lang.Math.min(i2, i3);
                    i3 = i0 * i2;
                    i3 = arg2 - i3;
                    i3 = i3 / 2;
                    i4 = i1 * i2;
                    i4 = arg3 - i4;
                    i4 = i4 / 2;
                    o5 = api.r5.b.$allocate();
                    ((api.r5.b) o5).$init(arg2, arg3);
                    arg2 = 0;
                    oA1 = null;
                    arg3 = arg2;
                case 2:
                    if (arg3 >= i1) { block = 9; continue; }
                case 3:
                    i6 = arg2;
                    i7 = i3;
                case 4:
                    if (i6 >= i0) { block = 8; continue; }
                case 5:
                    i8 = ((api.r5.b) arg1).d(i6, arg3);
                    if (i8 == 0) { block = 7; continue; }
                case 6:
                    ((api.r5.b) o5).h(i7, i4, i2, i2);
                case 7:
                    i6 = i6 + 1;
                    i7 = i7 + i2;
                    block = 4; continue;
                case 8:
                    arg3 = arg3 + 1;
                    i4 = i4 + i2;
                    block = 2; continue;
                case 9:
                    return o5;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 33;
                    i2 = 0;
                    o2 = null;
                    if (arg5 == null) { block = 7; continue; }
                case 1:
                    o3 = api.o5.c.CHARACTER_SET;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Map) arg5).get(o3);
                    o0 = ((api.java.lang.Object) o0).$toString();
                    o0 = api.java.nio.charset.Charset.forName(o0);
                case 3:
                    o3 = api.o5.c.ERROR_CORRECTION;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Map) arg5).get(o3);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    i1 = api.java.lang.Integer.parseInt(o1);
                case 5:
                    o3 = api.o5.c.AZTEC_LAYERS;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    arg5 = ((api.java.util.Map) arg5).get(o3);
                    arg5 = ((api.java.lang.Object) arg5).$toString();
                    i2 = api.java.lang.Integer.parseInt(arg5);
                case 7:
                    o7 = o0;
                    i8 = i1;
                    i9 = i2;
                    o3 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    arg1 = api.p5.a.b(o3, o4, i5, i6, o7, i8, i9);
                    return arg1;
            }
        }
    }
}
