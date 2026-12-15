package lowered.v5;

/** Code128Writer.java (v5.d$c) */
public final class Code128Writer$c {
    /** [[I */
    public int[][] a;
    /** [[Lv5/d$c$b; */
    public Object[][] b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lv5/d$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.v5.Code128Writer$c) self).$init();
        return;
    }

    /** a(Lv5/d$c;Ljava/lang/String;)[Z */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.v5.Code128Writer$c) arg1).e(arg2);
        return arg1;
    }

    /** b(Ljava/util/Collection;I[I[II)V */
    public static void b(Object arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v5.Code128Reader.a;
                    o0 = ((Object[]) o0)[arg2];
                    ((api.java.util.Collection) arg1).add(o0);
                    iA0 = 0;
                    arg1 = null;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg5 = ((int[]) arg4)[iA0];
                    arg5 = arg5 + 1;
                    ((int[]) arg4)[iA0] = arg5;
                case 2:
                    arg5 = ((int[]) arg3)[iA0];
                    iA3 = ((int[]) arg4)[iA0];
                    arg2 = arg2 * iA3;
                    arg5 = arg5 + arg2;
                    ((int[]) arg3)[iA0] = arg5;
                    return;
            }
        }
    }

    /** f(C)Z */
    public static int f(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 48;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 57;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA0 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/CharSequence;Lv5/d$c$a;I)Z */
    public static int c(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).charAt(arg3);
                    o1 = api.v5.Code128Writer$a.b;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                    i1 = 244;
                    i2 = 243;
                    i3 = 242;
                    i4 = 241;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (iA2 == i6) { block = 17; continue; }
                case 1:
                    i7 = 2;
                    if (iA2 == i7) { block = 10; continue; }
                case 2:
                    i1 = 3;
                    if (iA2 == i1) { block = 4; continue; }
                case 3:
                    return i5;
                case 4:
                    if (i0 == i4) { block = 8; continue; }
                case 5:
                    arg3 = arg3 + i6;
                    iA2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg3 >= iA2) { block = 9; continue; }
                case 6:
                    iA2 = api.v5.Code128Writer$c.f(i0);
                    if (iA2 == 0) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.CharSequence) arg1).charAt(arg3);
                    iA1 = api.v5.Code128Writer$c.f(iA1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    i5 = i6;
                case 9:
                    return i5;
                case 10:
                    if (i0 == i4) { block = 15; continue; }
                case 11:
                    if (i0 == i3) { block = 15; continue; }
                case 12:
                    if (i0 == i2) { block = 15; continue; }
                case 13:
                    if (i0 == i1) { block = 15; continue; }
                case 14:
                    arg1 = " !\"#$%&\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f\u00ff";
                    iA1 = ((api.java.lang.String) arg1).indexOf(i0);
                    if (iA1 < 0) { block = 16; continue; }
                case 15:
                    i5 = i6;
                case 16:
                    return i5;
                case 17:
                    if (i0 == i4) { block = 22; continue; }
                case 18:
                    if (i0 == i3) { block = 22; continue; }
                case 19:
                    if (i0 == i2) { block = 22; continue; }
                case 20:
                    if (i0 == i1) { block = 22; continue; }
                case 21:
                    arg1 = " !\"#$%&\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\u0008\t\n\u000b\u000c\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f\u00ff";
                    iA1 = ((api.java.lang.String) arg1).indexOf(i0);
                    if (iA1 < 0) { block = 23; continue; }
                case 22:
                    i5 = i6;
                case 23:
                    return i5;
            }
        }
    }

    /** d(Ljava/lang/CharSequence;Lv5/d$c$a;I)I */
    public static int d(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.Code128Writer$c) self).a;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    o0 = ((Object[]) o0)[i1];
                    i0 = ((int[]) o0)[arg3];
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = api.v5.Code128Writer$c$b.NONE;
                    i1 = arg3 + 1;
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    i2 = i4;
                    block = 5; continue;
                case 4:
                    i2 = i3;
                case 5:
                    o5 = api.v5.Code128Writer$c$a.A;
                    o6 = api.v5.Code128Writer$c$a.B;
                    o5 = new api.v5.Code128Writer$c$a[] {(api.v5.Code128Writer$c$a) o5, (api.v5.Code128Writer$c$a) o6};
                    i6 = 0x7fffffff;
                    i7 = i6;
                case 6:
                    i8 = 2;
                    if (i3 > i4) { block = 21; continue; }
                case 7:
                    o9 = ((Object[]) o5)[i3];
                    i9 = ((api.v5.Code128Writer$c) self).c(arg1, o9, arg3);
                    if (i9 == 0) { block = 20; continue; }
                case 8:
                    o9 = api.v5.Code128Writer$c$b.NONE;
                    o10 = ((Object[]) o5)[i3];
                    if (arg2 == o10) { block = 10; continue; }
                case 9:
                    o9 = ((api.java.lang.Object) o10).$toString();
                    o9 = api.v5.Code128Writer$c$b.valueOf(o9);
                    i10 = i8;
                    block = 11; continue;
                case 10:
                    i10 = i4;
                case 11:
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    o11 = ((Object[]) o5)[i3];
                    i11 = ((api.v5.Code128Writer$c) self).d(arg1, o11, i1);
                    i10 = i10 + i11;
                case 13:
                    if (i10 >= i7) { block = 15; continue; }
                case 14:
                    o0 = o9;
                    i7 = i10;
                case 15:
                    i9 = i3 + 1;
                    i9 = i9 % i8;
                    o9 = ((Object[]) o5)[i9];
                    if (arg2 != o9) { block = 20; continue; }
                case 16:
                    o9 = api.v5.Code128Writer$c$b.SHIFT;
                    if (i2 != 0) { block = 18; continue; }
                case 17:
                    i10 = ((api.v5.Code128Writer$c) self).d(arg1, arg2, i1);
                    i8 = i8 + i10;
                case 18:
                    if (i8 >= i7) { block = 20; continue; }
                case 19:
                    i7 = i8;
                    o0 = o9;
                case 20:
                    i3 = i3 + 1;
                    block = 6; continue;
                case 21:
                    o1 = api.v5.Code128Writer$c$a.C;
                    i2 = ((api.v5.Code128Writer$c) self).c(arg1, o1, arg3);
                    if (i2 == 0) { block = 32; continue; }
                case 22:
                    o2 = api.v5.Code128Writer$c$b.NONE;
                    if (arg2 == o1) { block = 24; continue; }
                case 23:
                    o2 = api.v5.Code128Writer$c$b.C;
                    i3 = i8;
                    block = 25; continue;
                case 24:
                    i3 = i4;
                case 25:
                    i5 = ((api.java.lang.CharSequence) arg1).charAt(arg3);
                    i9 = 241;
                    if (i5 != i9) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i4 = i8;
                case 28:
                    i4 = i4 + arg3;
                    i5 = ((api.java.lang.CharSequence) arg1).length();
                    if (i4 >= i5) { block = 30; continue; }
                case 29:
                    i1 = ((api.v5.Code128Writer$c) self).d(arg1, o1, i4);
                    i3 = i3 + i1;
                case 30:
                    if (i3 >= i7) { block = 32; continue; }
                case 31:
                    o0 = o2;
                    i7 = i3;
                case 32:
                    if (i7 == i6) { block = 34; continue; }
                case 33:
                    arg1 = ((api.v5.Code128Writer$c) self).a;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    arg1 = ((Object[]) arg1)[i1];
                    ((int[]) arg1)[arg3] = i7;
                    arg1 = ((api.v5.Code128Writer$c) self).b;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    arg1 = ((Object[]) arg1)[iA2];
                    ((Object[]) arg1)[arg3] = o0;
                    return i7;
                case 34:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Bad character in input: ASCII value=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    iA1 = ((api.java.lang.CharSequence) arg1).charAt(arg3);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e(Ljava/lang/String;)[Z */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = ((api.java.lang.String) arg1).length();
                    i3 = 2;
                    o4 = new int[i3];
                    i5 = 1;
                    ((int[]) o4)[i5] = i2;
                    i2 = 0;
                    o2 = null;
                    i6 = 4;
                    ((int[]) o4)[i2] = i6;
                    o7 = api.java.lang.Integer.TYPE;
                    o4 = api.java.lang.reflect.Array.newInstance(o7, o4);
                    o4 = bridge.Runtime.cast(o4, int[][].class);
                    ((api.v5.Code128Writer$c) o0).a = o4;
                    i4 = ((api.java.lang.String) arg1).length();
                    o7 = new int[i3];
                    ((int[]) o7)[i5] = i4;
                    ((int[]) o7)[i2] = i6;
                    o4 = api.v5.Code128Writer$c$b.class;
                    o4 = api.java.lang.reflect.Array.newInstance(o4, o7);
                    o4 = bridge.Runtime.cast(o4, api.v5.Code128Writer$c$b[][].class);
                    ((api.v5.Code128Writer$c) o0).b = o4;
                    o4 = api.v5.Code128Writer$c$a.NONE;
                    ((api.v5.Code128Writer$c) o0).d(o1, o4, i2);
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o8 = new int[] {i2};
                    o9 = new int[] {i5};
                    i10 = ((api.java.lang.String) arg1).length();
                    i11 = i2;
                case 1:
                    if (i11 >= i10) { block = 45; continue; }
                case 2:
                    o12 = ((api.v5.Code128Writer$c) o0).b;
                    i13 = ((api.java.lang.Enum) o4).ordinal();
                    o12 = ((Object[]) o12)[i13];
                    o12 = ((Object[]) o12)[i11];
                    o13 = api.v5.Code128Writer$a.a;
                    i14 = ((api.java.lang.Enum) o12).ordinal();
                    i13 = ((int[]) o13)[i14];
                    i14 = 101;
                    i15 = 100;
                    if (i13 == i5) { block = 17; continue; }
                case 3:
                    if (i13 == i3) { block = 13; continue; }
                case 4:
                    i3 = 3;
                    if (i13 == i3) { block = 8; continue; }
                case 5:
                    if (i13 == i6) { block = 7; continue; }
                case 6:
                    block = 21; continue;
                case 7:
                    i3 = 98;
                    api.v5.Code128Writer$c.b(o7, i3, o8, o9, i11);
                    block = 21; continue;
                case 8:
                    o3 = api.v5.Code128Writer$c$a.C;
                    if (i11 != 0) { block = 10; continue; }
                case 9:
                    i4 = 105;
                    block = 11; continue;
                case 10:
                    i4 = 99;
                case 11:
                    api.v5.Code128Writer$c.b(o7, i4, o8, o9, i11);
                case 12:
                    o4 = o3;
                    block = 21; continue;
                case 13:
                    o3 = api.v5.Code128Writer$c$a.B;
                    if (i11 != 0) { block = 15; continue; }
                case 14:
                    i4 = 104;
                    block = 16; continue;
                case 15:
                    i4 = i15;
                case 16:
                    api.v5.Code128Writer$c.b(o7, i4, o8, o9, i11);
                    block = 12; continue;
                case 17:
                    o3 = api.v5.Code128Writer$c$a.A;
                    if (i11 != 0) { block = 19; continue; }
                case 18:
                    i4 = 103;
                    block = 20; continue;
                case 19:
                    i4 = i14;
                case 20:
                    api.v5.Code128Writer$c.b(o7, i4, o8, o9, i11);
                    block = 12; continue;
                case 21:
                    o3 = api.v5.Code128Writer$c$a.C;
                    i13 = 102;
                    if (o4 != o3) { block = 26; continue; }
                case 22:
                    i3 = ((api.java.lang.String) o1).charAt(i11);
                    i12 = 241;
                    if (i3 != i12) { block = 24; continue; }
                case 23:
                    api.v5.Code128Writer$c.b(o7, i13, o8, o9, i11);
                    block = 44; continue;
                case 24:
                    i3 = i11 + 2;
                    o3 = ((api.java.lang.String) o1).substring(i11, i3);
                    i3 = api.java.lang.Integer.parseInt(o3);
                    api.v5.Code128Writer$c.b(o7, i3, o8, o9, i11);
                    i3 = i11 + 1;
                    if (i3 >= i10) { block = 44; continue; }
                case 25:
                    i11 = i3;
                    block = 44; continue;
                case 26:
                    i3 = ((api.java.lang.String) o1).charAt(i11);
                    switch (i3) {
                        case 241: block = 36; continue;
                        case 242: block = 35; continue;
                        case 243: block = 34; continue;
                        case 244: block = 28; continue;
                    }
                case 27:
                    i3 = ((api.java.lang.String) o1).charAt(i11);
                    i14 = i3 + -32;
                    block = 37; continue;
                case 28:
                    o3 = api.v5.Code128Writer$c$a.A;
                    if (o4 != o3) { block = 30; continue; }
                case 29:
                    o3 = api.v5.Code128Writer$c$b.SHIFT;
                    if (o12 != o3) { block = 37; continue; }
                case 30:
                    o3 = api.v5.Code128Writer$c$a.B;
                    if (o4 != o3) { block = 33; continue; }
                case 31:
                    o3 = api.v5.Code128Writer$c$b.SHIFT;
                    if (o12 != o3) { block = 33; continue; }
                case 32:
                    block = 37; continue;
                case 33:
                    i14 = i15;
                    block = 37; continue;
                case 34:
                    i14 = 96;
                    block = 37; continue;
                case 35:
                    i14 = 97;
                    block = 37; continue;
                case 36:
                    i14 = i13;
                case 37:
                    o3 = api.v5.Code128Writer$c$a.A;
                    if (o4 != o3) { block = 39; continue; }
                case 38:
                    o3 = api.v5.Code128Writer$c$b.SHIFT;
                    if (o12 != o3) { block = 41; continue; }
                case 39:
                    o3 = api.v5.Code128Writer$c$a.B;
                    if (o4 != o3) { block = 43; continue; }
                case 40:
                    o3 = api.v5.Code128Writer$c$b.SHIFT;
                    if (o12 != o3) { block = 43; continue; }
                case 41:
                    if (i14 >= 0) { block = 43; continue; }
                case 42:
                    i14 = i14 + 96;
                case 43:
                    api.v5.Code128Writer$c.b(o7, i14, o8, o9, i11);
                case 44:
                    i11 = i11 + i5;
                    i3 = 2;
                    block = 1; continue;
                case 45:
                    i1 = 0;
                    o1 = null;
                    ((api.v5.Code128Writer$c) o0).a = o1;
                    ((api.v5.Code128Writer$c) o0).b = o1;
                    i1 = ((int[]) o8)[i2];
                    o1 = api.v5.Code128Writer.m(o7, i1);
                    return o1;
            }
        }
    }
}
