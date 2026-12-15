package lowered.q5;

/** State.java (q5.f) */
public final class State {
    /** Lq5/f; */
    public static Object f;
    public int a;
    /** Lq5/g; */
    public Object b;
    public int c;
    public int d;
    public int e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.q5.State.$allocate();
        o1 = api.q5.Token.b;
        i2 = 0;
        o2 = null;
        ((api.q5.State) o0).$init(o1, i2, i2, i2);
        api.q5.State.f = o0;
        return;
    }

    /** <init>(Lq5/g;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.q5.State) self).b = arg1;
        ((api.q5.State) self).a = arg2;
        ((api.q5.State) self).c = arg3;
        ((api.q5.State) self).d = arg4;
        iA1 = api.q5.State.c(arg3);
        ((api.q5.State) self).e = iA1;
        return;
    }

    /** c(I)I */
    public static int c(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 62;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = 21;
                    return arg1;
                case 2:
                    i0 = 31;
                    if (arg1 <= i0) { block = 4; continue; }
                case 3:
                    arg1 = 20;
                    return arg1;
                case 4:
                    if (arg1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = 10;
                    return arg1;
                case 6:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
            }
        }
    }

    /** a(I)Lq5/f; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q5.State) self).b;
                    i1 = ((api.q5.State) self).a;
                    i2 = ((api.q5.State) self).d;
                    i3 = 4;
                    if (i1 == i3) { block = 2; continue; }
                case 1:
                    i3 = 2;
                    if (i1 != i3) { block = 3; continue; }
                case 2:
                    o3 = api.q5.HighLevelEncoder.d;
                    o1 = ((Object[]) o3)[i1];
                    i3 = 0;
                    o3 = null;
                    i1 = ((int[]) o1)[i3];
                    i4 = 65535;
                    i4 = i4 & i1;
                    i1 = i1 >> 16;
                    o0 = ((api.q5.Token) o0).a(i4, i1);
                    i2 = i2 + i1;
                    i1 = i3;
                case 3:
                    i3 = ((api.q5.State) self).c;
                    if (i3 == 0) { block = 9; continue; }
                case 4:
                    i4 = 31;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i4 = 62;
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    i4 = 9;
                    block = 10; continue;
                case 8:
                    i4 = 8;
                    block = 10; continue;
                case 9:
                    i4 = 18;
                case 10:
                    o5 = api.q5.State.$allocate();
                    i3 = i3 + 1;
                    i2 = i2 + i4;
                    ((api.q5.State) o5).$init(o0, i1, i3, i2);
                    i0 = ((api.q5.State) o5).c;
                    i1 = 2078;
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    arg1 = arg1 + 1;
                    o5 = ((api.q5.State) o5).d(arg1);
                case 12:
                    return o5;
            }
        }
    }

    /** b(I)Lq5/f; */
    public static Object b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.q5.State) self).j(i0, i1);
                    o2 = ((api.q5.State) o2).b;
                    i3 = 3;
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.q5.Token) o2).a(i1, i3);
                    block = 7; continue;
                case 2:
                    i4 = 0xf423f;
                    if (arg1 > i4) { block = 8; continue; }
                case 3:
                    oA1 = api.java.lang.Integer.$toString(arg1);
                    o4 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
                    oA1 = ((api.java.lang.String) oA1).getBytes(o4);
                    i4 = java.lang.reflect.Array.getLength(oA1);
                    o2 = ((api.q5.Token) o2).a(i4, i3);
                    i4 = java.lang.reflect.Array.getLength(oA1);
                    i5 = i1;
                case 4:
                    if (i5 >= i4) { block = 6; continue; }
                case 5:
                    i6 = ((byte[]) oA1)[i5];
                    i6 = i6 + -46;
                    o2 = ((api.q5.Token) o2).a(i6, i0);
                    i5 = i5 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    arg1 = arg1 * i0;
                    i3 = i3 + arg1;
                    oA1 = o2;
                case 7:
                    o0 = api.q5.State.$allocate();
                    i2 = ((api.q5.State) self).a;
                    i4 = ((api.q5.State) self).d;
                    i4 = i4 + i3;
                    ((api.q5.State) o0).$init(oA1, i2, i1, i4);
                    return o0;
                case 8:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "ECI code must be between 0 and 999999";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** d(I)Lq5/f; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q5.State) self).c;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o1 = ((api.q5.State) self).b;
                    arg1 = arg1 - i0;
                    oA1 = ((api.q5.Token) o1).b(arg1, i0);
                    o0 = api.q5.State.$allocate();
                    i1 = ((api.q5.State) self).a;
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.q5.State) self).d;
                    ((api.q5.State) o0).$init(oA1, i1, i2, i3);
                    return o0;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.q5.State) self).c;
        return i0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.q5.State) self).d;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.q5.State) self).a;
        return i0;
    }

    /** h(Lq5/f;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q5.State) self).d;
                    o1 = api.q5.HighLevelEncoder.d;
                    i2 = ((api.q5.State) self).a;
                    o1 = ((Object[]) o1)[i2];
                    i2 = ((api.q5.State) arg1).a;
                    i1 = ((int[]) o1)[i2];
                    i1 = i1 >> 16;
                    i0 = i0 + i1;
                    i1 = ((api.q5.State) self).c;
                    i2 = ((api.q5.State) arg1).c;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i1 = ((api.q5.State) arg1).e;
                    i2 = ((api.q5.State) self).e;
                    i1 = i1 - i2;
                    i0 = i0 + i1;
                    block = 5; continue;
                case 2:
                    if (i1 <= i2) { block = 5; continue; }
                case 3:
                    if (i2 <= 0) { block = 5; continue; }
                case 4:
                    i0 = i0 + 10;
                case 5:
                    iA1 = ((api.q5.State) arg1).d;
                    if (i0 > iA1) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return iA1;
            }
        }
    }

    /** i(II)Lq5/f; */
    public static Object i(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.q5.State) self).d;
                    o1 = ((api.q5.State) self).b;
                    i2 = ((api.q5.State) self).a;
                    if (arg1 == i2) { block = 2; continue; }
                case 1:
                    o3 = api.q5.HighLevelEncoder.d;
                    o2 = ((Object[]) o3)[i2];
                    i2 = ((int[]) o2)[arg1];
                    i3 = 65535;
                    i3 = i3 & i2;
                    i2 = i2 >> 16;
                    o1 = ((api.q5.Token) o1).a(i3, i2);
                    i0 = i0 + i2;
                case 2:
                    i2 = 2;
                    if (arg1 != i2) { block = 4; continue; }
                case 3:
                    i2 = 4;
                    block = 5; continue;
                case 4:
                    i2 = 5;
                case 5:
                    oA2 = ((api.q5.Token) o1).a(arg2, i2);
                    o1 = api.q5.State.$allocate();
                    i3 = 0;
                    o3 = null;
                    i0 = i0 + i2;
                    ((api.q5.State) o1).$init(oA2, arg1, i3, i0);
                    return o1;
            }
        }
    }

    /** j(II)Lq5/f; */
    public static Object j(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q5.State) self).b;
                    i1 = ((api.q5.State) self).a;
                    i2 = 2;
                    i3 = 5;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    i2 = 4;
                    block = 3; continue;
                case 2:
                    i2 = i3;
                case 3:
                    o4 = api.q5.HighLevelEncoder.f;
                    o1 = ((Object[]) o4)[i1];
                    arg1 = ((int[]) o1)[arg1];
                    oA1 = ((api.q5.Token) o0).a(arg1, i2);
                    oA1 = ((api.q5.Token) oA1).a(arg2, i3);
                    oA2 = api.q5.State.$allocate();
                    i0 = ((api.q5.State) self).a;
                    i1 = ((api.q5.State) self).d;
                    i1 = i1 + i2;
                    i1 = i1 + i3;
                    i2 = 0;
                    o2 = null;
                    ((api.q5.State) oA2).$init(oA1, i0, i2, i1);
                    return oA2;
            }
        }
    }

    /** k([B)Lr5/a; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    o1 = ((api.q5.State) self).d(i1);
                    o1 = ((api.q5.State) o1).b;
                case 1:
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.java.util.List) o0).add(o1);
                    o1 = ((api.q5.Token) o1).d();
                    block = 1; continue;
                case 3:
                    o1 = api.r5.BitArray.$allocate();
                    ((api.r5.BitArray) o1).$init();
                    i2 = ((api.java.util.List) o0).size();
                    i2 = i2 + -1;
                case 4:
                    if (i2 < 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.List) o0).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.q5.Token.class);
                    ((api.q5.Token) o3).c(o1, arg1);
                    i2 = i2 + -1;
                    block = 4; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.q5.HighLevelEncoder.c;
        i1 = ((api.q5.State) self).a;
        o0 = ((Object[]) o0)[i1];
        i1 = ((api.q5.State) self).d;
        o1 = api.java.lang.Integer.valueOf(i1);
        i2 = ((api.q5.State) self).c;
        o2 = api.java.lang.Integer.valueOf(i2);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o1 = "%s bits=%d bytes=%d";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }
}
