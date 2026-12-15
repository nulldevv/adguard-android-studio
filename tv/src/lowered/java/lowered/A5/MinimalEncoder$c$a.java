package lowered.A5;

/** MinimalEncoder.java (A5.f$c$a) */
public final class MinimalEncoder$c$a {
    /** Lz5/b; */
    public Object a;
    public int b;
    public int c;
    public int d;
    /** LA5/f$c; */
    public Object e;

    /** <init>(LA5/f$c;Lz5/b;III)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.A5.MinimalEncoder$c$a) self).e = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.A5.MinimalEncoder$c$a) self).a = arg2;
        ((api.A5.MinimalEncoder$c$a) self).b = arg3;
        ((api.A5.MinimalEncoder$c$a) self).c = arg4;
        ((api.A5.MinimalEncoder$c$a) self).d = arg5;
        return;
    }

    /** a(LA5/f$c$a;)Lz5/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder$c$a) arg1).a;
        return arg1;
    }

    /** b(LA5/f$c$a;Lz5/c;)I */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.A5.MinimalEncoder$c$a) arg1).f(arg2);
        return iA0;
    }

    /** c(LA5/f$c$a;Lr5/a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.A5.MinimalEncoder$c$a) arg1).d(arg2);
        return;
    }

    /** d(Lr5/a;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).a;
                    i0 = ((api.z5.Mode) o0).getBits();
                    i1 = 4;
                    ((api.r5.BitArray) arg1).c(i0, i1);
                    i0 = ((api.A5.MinimalEncoder$c$a) self).d;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.A5.MinimalEncoder$c$a) self).e();
                    o1 = ((api.A5.MinimalEncoder$c$a) self).a;
                    o2 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o2 = api.A5.MinimalEncoder$c.a(o2);
                    i1 = ((api.z5.Mode) o1).getCharacterCountBits(o2);
                    ((api.r5.BitArray) arg1).c(i0, i1);
                case 2:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).a;
                    o1 = api.z5.Mode.ECI;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o0 = ((api.A5.MinimalEncoder$c) o0).c;
                    o0 = api.A5.MinimalEncoder.c(o0);
                    i1 = ((api.A5.MinimalEncoder$c$a) self).c;
                    i0 = ((api.r5.ECIEncoderSet) o0).e(i1);
                    i1 = 8;
                    ((api.r5.BitArray) arg1).c(i0, i1);
                    block = 6; continue;
                case 4:
                    i0 = ((api.A5.MinimalEncoder$c$a) self).d;
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o0 = ((api.A5.MinimalEncoder$c) o0).c;
                    o0 = api.A5.MinimalEncoder.b(o0);
                    i1 = ((api.A5.MinimalEncoder$c$a) self).b;
                    i2 = ((api.A5.MinimalEncoder$c$a) self).d;
                    i2 = i2 + i1;
                    o0 = ((api.java.lang.String) o0).substring(i1, i2);
                    o1 = ((api.A5.MinimalEncoder$c$a) self).a;
                    o2 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o2 = ((api.A5.MinimalEncoder$c) o2).c;
                    o2 = api.A5.MinimalEncoder.c(o2);
                    i3 = ((api.A5.MinimalEncoder$c$a) self).c;
                    o2 = ((api.r5.ECIEncoderSet) o2).d(i3);
                    api.A5.Encoder.c(o0, o1, arg1, o2);
                case 6:
                    return;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).a;
                    o1 = api.z5.Mode.BYTE;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o0 = ((api.A5.MinimalEncoder$c) o0).c;
                    o0 = api.A5.MinimalEncoder.c(o0);
                    o1 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o1 = ((api.A5.MinimalEncoder$c) o1).c;
                    o1 = api.A5.MinimalEncoder.b(o1);
                    i2 = ((api.A5.MinimalEncoder$c$a) self).b;
                    i3 = ((api.A5.MinimalEncoder$c$a) self).d;
                    i3 = i3 + i2;
                    o1 = ((api.java.lang.String) o1).substring(i2, i3);
                    i2 = ((api.A5.MinimalEncoder$c$a) self).c;
                    o0 = ((api.r5.ECIEncoderSet) o0).c(o1, i2);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    block = 3; continue;
                case 2:
                    i0 = ((api.A5.MinimalEncoder$c$a) self).d;
                case 3:
                    return i0;
            }
        }
    }

    /** f(Lz5/c;)I */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.MinimalEncoder$c$a) self).a;
                    iA1 = ((api.z5.Mode) o0).getCharacterCountBits(arg1);
                    i0 = iA1 + 4;
                    o1 = api.A5.MinimalEncoder$a.b;
                    o2 = ((api.A5.MinimalEncoder$c$a) self).a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 16; continue; }
                case 1:
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    if (i1 == i4) { block = 14; continue; }
                case 2:
                    i5 = 3;
                    i6 = 4;
                    if (i1 == i5) { block = 9; continue; }
                case 3:
                    if (i1 == i6) { block = 7; continue; }
                case 4:
                    i2 = 5;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    block = 17; continue;
                case 6:
                    i0 = iA1 + 12;
                    block = 17; continue;
                case 7:
                    iA1 = ((api.A5.MinimalEncoder$c$a) self).e();
                    iA1 = iA1 * 8;
                case 8:
                    i0 = i0 + iA1;
                    block = 17; continue;
                case 9:
                    iA1 = ((api.A5.MinimalEncoder$c$a) self).d;
                    i1 = iA1 / 3;
                    i1 = i1 * 10;
                    i0 = i0 + i1;
                    iA1 = iA1 % i5;
                    if (iA1 != i2) { block = 11; continue; }
                case 10:
                    i3 = i6;
                    block = 13; continue;
                case 11:
                    if (iA1 != i4) { block = 13; continue; }
                case 12:
                    i3 = 7;
                case 13:
                    i0 = i0 + i3;
                    block = 17; continue;
                case 14:
                    iA1 = ((api.A5.MinimalEncoder$c$a) self).d;
                    i1 = iA1 / 2;
                    i1 = i1 * 11;
                    i0 = i0 + i1;
                    iA1 = iA1 % i4;
                    if (iA1 != i2) { block = 13; continue; }
                case 15:
                    i3 = 6;
                    block = 13; continue;
                case 16:
                    iA1 = ((api.A5.MinimalEncoder$c$a) self).d;
                    iA1 = iA1 * 13;
                    block = 8; continue;
                case 17:
                    return i0;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 8; continue; }
                case 2:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 32;
                    if (i2 < i3) { block = 6; continue; }
                case 3:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 126;
                    if (i2 <= i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 7; continue;
                case 6:
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.A5.MinimalEncoder$c$a) self).a;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = 40;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.A5.MinimalEncoder$c$a) self).a;
                    o2 = api.z5.Mode.ECI;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    o1 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o1 = ((api.A5.MinimalEncoder$c) o1).c;
                    o1 = api.A5.MinimalEncoder.c(o1);
                    i2 = ((api.A5.MinimalEncoder$c$a) self).c;
                    o1 = ((api.r5.ECIEncoderSet) o1).d(i2);
                    o1 = ((api.java.nio.charset.Charset) o1).displayName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.A5.MinimalEncoder$c$a) self).e;
                    o1 = ((api.A5.MinimalEncoder$c) o1).c;
                    o1 = api.A5.MinimalEncoder.b(o1);
                    i2 = ((api.A5.MinimalEncoder$c$a) self).b;
                    i3 = ((api.A5.MinimalEncoder$c$a) self).d;
                    i3 = i3 + i2;
                    o1 = ((api.java.lang.String) o1).substring(i2, i3);
                    o1 = ((api.A5.MinimalEncoder$c$a) self).g(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 3:
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
