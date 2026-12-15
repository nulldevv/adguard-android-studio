package lowered.A5;

/** MinimalEncoder.java (A5.f) */
public final class MinimalEncoder {
    public String a;
    public boolean b;
    /** Lr5/d; */
    public Object c;
    /** Lz5/a; */
    public Object d;

    /** <init>(Ljava/lang/String;Ljava/nio/charset/Charset;ZLz5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.A5.MinimalEncoder) self).a = arg1;
        ((api.A5.MinimalEncoder) self).b = arg3;
        oA3 = api.r5.ECIEncoderSet.$allocate();
        i0 = -1;
        ((api.r5.ECIEncoderSet) oA3).$init(arg1, arg2, i0);
        ((api.A5.MinimalEncoder) self).c = oA3;
        ((api.A5.MinimalEncoder) self).d = arg4;
        return;
    }

    /** a(LA5/f;)Lz5/a; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder) arg1).d;
        return arg1;
    }

    /** b(LA5/f;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder) arg1).a;
        return arg1;
    }

    /** c(LA5/f;)Lr5/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.A5.MinimalEncoder) arg1).c;
        return arg1;
    }

    /** d(LA5/f;)Z */
    public static int d(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.A5.MinimalEncoder) arg1).b;
        return iA0;
    }

    /** h(Ljava/lang/String;Lz5/c;Ljava/nio/charset/Charset;ZLz5/a;)LA5/f$c; */
    public static Object h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = api.A5.MinimalEncoder.$allocate();
        ((api.A5.MinimalEncoder) o0).$init(arg1, arg3, arg4, arg5);
        arg1 = ((api.A5.MinimalEncoder) o0).i(arg2);
        return arg1;
    }

    /** k(Lz5/b;)I */
    public static int k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = api.A5.MinimalEncoder$a.b;
                    i2 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 10; continue; }
                case 3:
                    i0 = 2;
                    if (i1 == i0) { block = 9; continue; }
                case 4:
                    i2 = 3;
                    if (i1 == i2) { block = 8; continue; }
                case 5:
                    i0 = 4;
                    if (i1 != i0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal mode ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 8:
                    return i0;
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** l(LA5/f$d;)Lz5/c; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A5.MinimalEncoder$a.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    if (iA0 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 3; continue; }
                case 2:
                    iA0 = 40;
                    arg1 = api.z5.Version.e(iA0);
                    return arg1;
                case 3:
                    iA0 = 26;
                    arg1 = api.z5.Version.e(iA0);
                    return arg1;
                case 4:
                    iA0 = 9;
                    arg1 = api.z5.Version.e(iA0);
                    return arg1;
            }
        }
    }

    /** m(Lz5/c;)LA5/f$d; */
    public static Object m(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.z5.Version) arg1).f();
                    i1 = 9;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    arg1 = api.A5.MinimalEncoder$d.SMALL;
                    block = 5; continue;
                case 2:
                    iA0 = ((api.z5.Version) arg1).f();
                    i0 = 26;
                    if (iA0 > i0) { block = 4; continue; }
                case 3:
                    arg1 = api.A5.MinimalEncoder$d.MEDIUM;
                    block = 5; continue;
                case 4:
                    arg1 = api.A5.MinimalEncoder$d.LARGE;
                case 5:
                    return arg1;
            }
        }
    }

    /** n(C)Z */
    public static int n(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.A5.Encoder.p(arg1);
                    i0 = -1;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA0 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** o(C)Z */
    public static int o(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.java.lang.String.valueOf(arg1);
        arg1 = api.A5.Encoder.s(oA0);
        return arg1;
    }

    /** p(C)Z */
    public static int p(int arg1) throws Throwable {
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

    /** e([[[LA5/f$b;ILA5/f$b;)V */
    public static void e(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.A5.MinimalEncoder$b.a(arg3);
                    arg2 = arg2 + i0;
                    arg1 = ((Object[]) arg1)[arg2];
                    arg2 = api.A5.MinimalEncoder$b.b(arg3);
                    arg1 = ((Object[]) arg1)[arg2];
                    oA2 = api.A5.MinimalEncoder$b.c(arg3);
                    arg2 = api.A5.MinimalEncoder.k(oA2);
                    o0 = ((Object[]) arg1)[arg2];
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.A5.MinimalEncoder$b.d(o0);
                    i1 = api.A5.MinimalEncoder$b.d(arg3);
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    ((Object[]) arg1)[arg2] = arg3;
                case 3:
                    return;
            }
        }
    }

    /** f(Lz5/c;[[[LA5/f$b;ILA5/f$b;)V */
    public static void f(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o10 = arg2;
                    i11 = arg3;
                    o0 = ((api.A5.MinimalEncoder) o9).c;
                    i0 = ((api.r5.ECIEncoderSet) o0).g();
                    o1 = ((api.A5.MinimalEncoder) o9).c;
                    i1 = ((api.r5.ECIEncoderSet) o1).f();
                    if (i1 < 0) { block = 4; continue; }
                case 1:
                    o2 = ((api.A5.MinimalEncoder) o9).c;
                    o3 = ((api.A5.MinimalEncoder) o9).a;
                    i3 = ((api.java.lang.String) o3).charAt(i11);
                    i2 = ((api.r5.ECIEncoderSet) o2).a(i3, i1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i0 = i1 + 1;
                case 3:
                    i12 = i0;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 5:
                    i13 = i1;
                case 6:
                    if (i13 >= i12) { block = 10; continue; }
                case 7:
                    o0 = ((api.A5.MinimalEncoder) o9).c;
                    o1 = ((api.A5.MinimalEncoder) o9).a;
                    i1 = ((api.java.lang.String) o1).charAt(i11);
                    i0 = ((api.r5.ECIEncoderSet) o0).a(i1, i13);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o14 = api.A5.MinimalEncoder$b.$allocate();
                    o2 = api.z5.Mode.BYTE;
                    i5 = 1;
                    i8 = 0;
                    o8 = null;
                    o0 = o14;
                    o1 = self;
                    i3 = arg3;
                    i4 = i13;
                    o6 = arg4;
                    o7 = arg1;
                    ((api.A5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, i5, o6, o7, o8);
                    ((api.A5.MinimalEncoder) o9).e(o10, i11, o14);
                case 9:
                    i13 = i13 + 1;
                    block = 6; continue;
                case 10:
                    o2 = api.z5.Mode.KANJI;
                    o0 = ((api.A5.MinimalEncoder) o9).a;
                    i0 = ((api.java.lang.String) o0).charAt(i11);
                    i0 = ((api.A5.MinimalEncoder) o9).g(o2, i0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o12 = api.A5.MinimalEncoder$b.$allocate();
                    i5 = 1;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o12;
                    o1 = self;
                    i3 = arg3;
                    o6 = arg4;
                    o7 = arg1;
                    ((api.A5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, i5, o6, o7, o8);
                    ((api.A5.MinimalEncoder) o9).e(o10, i11, o12);
                case 12:
                    o0 = ((api.A5.MinimalEncoder) o9).a;
                    i12 = ((api.java.lang.String) o0).length();
                    o2 = api.z5.Mode.ALPHANUMERIC;
                    o0 = ((api.A5.MinimalEncoder) o9).a;
                    i0 = ((api.java.lang.String) o0).charAt(i11);
                    i0 = ((api.A5.MinimalEncoder) o9).g(o2, i0);
                    i13 = 2;
                    i14 = 1;
                    if (i0 == 0) { block = 19; continue; }
                case 13:
                    o15 = api.A5.MinimalEncoder$b.$allocate();
                    i0 = i11 + 1;
                    if (i0 >= i12) { block = 17; continue; }
                case 14:
                    o1 = ((api.A5.MinimalEncoder) o9).a;
                    i0 = ((api.java.lang.String) o1).charAt(i0);
                    i0 = ((api.A5.MinimalEncoder) o9).g(o2, i0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i5 = i13;
                    block = 18; continue;
                case 17:
                    i5 = i14;
                case 18:
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o15;
                    o1 = self;
                    i3 = arg3;
                    o6 = arg4;
                    o7 = arg1;
                    ((api.A5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, i5, o6, o7, o8);
                    ((api.A5.MinimalEncoder) o9).e(o10, i11, o15);
                case 19:
                    o2 = api.z5.Mode.NUMERIC;
                    o0 = ((api.A5.MinimalEncoder) o9).a;
                    i0 = ((api.java.lang.String) o0).charAt(i11);
                    i0 = ((api.A5.MinimalEncoder) o9).g(o2, i0);
                    if (i0 == 0) { block = 30; continue; }
                case 20:
                    o15 = api.A5.MinimalEncoder$b.$allocate();
                    i0 = i11 + 1;
                    if (i0 >= i12) { block = 28; continue; }
                case 21:
                    o1 = ((api.A5.MinimalEncoder) o9).a;
                    i0 = ((api.java.lang.String) o1).charAt(i0);
                    i0 = ((api.A5.MinimalEncoder) o9).g(o2, i0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 28; continue;
                case 23:
                    i0 = i11 + 2;
                    if (i0 >= i12) { block = 27; continue; }
                case 24:
                    o1 = ((api.A5.MinimalEncoder) o9).a;
                    i0 = ((api.java.lang.String) o1).charAt(i0);
                    i0 = ((api.A5.MinimalEncoder) o9).g(o2, i0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = 3;
                    i5 = i0;
                    block = 29; continue;
                case 27:
                    i5 = i13;
                    block = 29; continue;
                case 28:
                    i5 = i14;
                case 29:
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = o15;
                    o1 = self;
                    i3 = arg3;
                    o6 = arg4;
                    o7 = arg1;
                    ((api.A5.MinimalEncoder$b) o0).$init(o1, o2, i3, i4, i5, o6, o7, o8);
                    ((api.A5.MinimalEncoder) o9).e(o10, i11, o15);
                case 30:
                    return;
            }
        }
    }

    /** g(Lz5/b;C)Z */
    public static int g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A5.MinimalEncoder$a.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (iA1 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (iA1 == i1) { block = 6; continue; }
                case 3:
                    arg2 = 4;
                    if (iA1 == arg2) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 5:
                    return i0;
                case 6:
                    iA1 = api.A5.MinimalEncoder.p(arg2);
                    return iA1;
                case 7:
                    iA1 = api.A5.MinimalEncoder.n(arg2);
                    return iA1;
                case 8:
                    iA1 = api.A5.MinimalEncoder.o(arg2);
                    return iA1;
            }
        }
    }

    /** i(Lz5/c;)LA5/f$c; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 10; continue; }
                case 1:
                    arg1 = api.A5.MinimalEncoder$d.SMALL;
                    arg1 = api.A5.MinimalEncoder.l(arg1);
                    o0 = api.A5.MinimalEncoder$d.MEDIUM;
                    o0 = api.A5.MinimalEncoder.l(o0);
                    o1 = api.A5.MinimalEncoder$d.LARGE;
                    o1 = api.A5.MinimalEncoder.l(o1);
                    arg1 = new api.z5.Version[] {(api.z5.Version) arg1, (api.z5.Version) o0, (api.z5.Version) o1};
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    o1 = ((api.A5.MinimalEncoder) self).j(o1);
                    i2 = 1;
                    o2 = ((Object[]) arg1)[i2];
                    o2 = ((api.A5.MinimalEncoder) self).j(o2);
                    i3 = 2;
                    o3 = ((Object[]) arg1)[i3];
                    o3 = ((api.A5.MinimalEncoder) self).j(o3);
                    o1 = new api.A5.MinimalEncoder$c[] {(api.A5.MinimalEncoder$c) o1, (api.A5.MinimalEncoder$c) o2, (api.A5.MinimalEncoder$c) o3};
                    i2 = 0x7fffffff;
                    i3 = -1;
                case 2:
                    i4 = 3;
                    if (i0 >= i4) { block = 7; continue; }
                case 3:
                    o4 = ((Object[]) o1)[i0];
                    i4 = ((api.A5.MinimalEncoder$c) o4).c();
                    o5 = ((Object[]) arg1)[i0];
                    o6 = ((api.A5.MinimalEncoder) self).d;
                    i5 = api.A5.Encoder.v(i4, o5, o6);
                    if (i5 == 0) { block = 6; continue; }
                case 4:
                    if (i4 >= i2) { block = 6; continue; }
                case 5:
                    i3 = i0;
                    i2 = i4;
                case 6:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 7:
                    if (i3 < 0) { block = 9; continue; }
                case 8:
                    arg1 = ((Object[]) o1)[i3];
                    return arg1;
                case 9:
                    arg1 = api.o5.WriterException.$allocate();
                    o0 = "Data too big for any version";
                    ((api.o5.WriterException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    o0 = ((api.A5.MinimalEncoder) self).j(arg1);
                    i1 = ((api.A5.MinimalEncoder$c) o0).c();
                    o2 = ((api.A5.MinimalEncoder$c) o0).e();
                    o2 = api.A5.MinimalEncoder.m(o2);
                    o2 = api.A5.MinimalEncoder.l(o2);
                    o3 = ((api.A5.MinimalEncoder) self).d;
                    i1 = api.A5.Encoder.v(i1, o2, o3);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = api.o5.WriterException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Data too big for version";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.o5.WriterException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(Lz5/c;)LA5/f$c; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.MinimalEncoder) self).a;
                    i0 = ((api.java.lang.String) o0).length();
                    i1 = i0 + 1;
                    o2 = ((api.A5.MinimalEncoder) self).c;
                    i2 = ((api.r5.ECIEncoderSet) o2).g();
                    i3 = 3;
                    o3 = new int[i3];
                    i4 = 2;
                    i5 = 4;
                    ((int[]) o3)[i4] = i5;
                    i4 = 1;
                    ((int[]) o3)[i4] = i2;
                    i2 = 0;
                    o2 = null;
                    ((int[]) o3)[i2] = i1;
                    o1 = api.A5.MinimalEncoder$b.class;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.A5.MinimalEncoder$b[][][].class);
                    i3 = 0;
                    o3 = null;
                    ((api.A5.MinimalEncoder) self).f(arg1, o1, i2, o3);
                case 1:
                    if (i4 > i0) { block = 12; continue; }
                case 2:
                    i3 = i2;
                case 3:
                    o6 = ((api.A5.MinimalEncoder) self).c;
                    i6 = ((api.r5.ECIEncoderSet) o6).g();
                    if (i3 >= i6) { block = 11; continue; }
                case 4:
                    i6 = i2;
                case 5:
                    if (i6 >= i5) { block = 10; continue; }
                case 6:
                    o7 = ((Object[]) o1)[i4];
                    o7 = ((Object[]) o7)[i3];
                    o7 = ((Object[]) o7)[i6];
                    if (o7 == null) { block = 9; continue; }
                case 7:
                    if (i4 >= i0) { block = 9; continue; }
                case 8:
                    ((api.A5.MinimalEncoder) self).f(arg1, o1, i4, o7);
                case 9:
                    i6 = i6 + 1;
                    block = 5; continue;
                case 10:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 11:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 12:
                    i3 = -1;
                    i4 = 0x7fffffff;
                    i7 = i2;
                    i6 = i4;
                    i4 = i3;
                case 13:
                    o8 = ((api.A5.MinimalEncoder) self).c;
                    i8 = ((api.r5.ECIEncoderSet) o8).g();
                    if (i7 >= i8) { block = 21; continue; }
                case 14:
                    i8 = i2;
                case 15:
                    if (i8 >= i5) { block = 20; continue; }
                case 16:
                    o9 = ((Object[]) o1)[i0];
                    o9 = ((Object[]) o9)[i7];
                    o9 = ((Object[]) o9)[i8];
                    if (o9 == null) { block = 19; continue; }
                case 17:
                    i10 = api.A5.MinimalEncoder$b.d(o9);
                    if (i10 >= i6) { block = 19; continue; }
                case 18:
                    i6 = api.A5.MinimalEncoder$b.d(o9);
                    i3 = i7;
                    i4 = i8;
                case 19:
                    i8 = i8 + 1;
                    block = 15; continue;
                case 20:
                    i7 = i7 + 1;
                    block = 13; continue;
                case 21:
                    if (i3 < 0) { block = 23; continue; }
                case 22:
                    o2 = api.A5.MinimalEncoder$c.$allocate();
                    o0 = ((Object[]) o1)[i0];
                    o0 = ((Object[]) o0)[i3];
                    o0 = ((Object[]) o0)[i4];
                    ((api.A5.MinimalEncoder$c) o2).$init(self, arg1, o0);
                    return o2;
                case 23:
                    arg1 = api.o5.WriterException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Internal error: failed to encode \"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.A5.MinimalEncoder) self).a;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.o5.WriterException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
