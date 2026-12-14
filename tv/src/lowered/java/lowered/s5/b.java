package lowered.s5;

/** s5.b */
public final class b {
    /** Ls5/a; */
    public Object a;
    /** [I */
    public int[] b;

    /** <init>(Ls5/a;[I)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    ((api.s5.b) self).a = arg1;
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 1;
                    if (iA1 <= i0) { block = 9; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    i2 = ((int[]) arg2)[i1];
                    if (i2 != 0) { block = 9; continue; }
                case 3:
                    if (i0 >= iA1) { block = 6; continue; }
                case 4:
                    i2 = ((int[]) arg2)[i0];
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 6:
                    if (i0 != iA1) { block = 8; continue; }
                case 7:
                    arg1 = new int[] {i1};
                    ((api.s5.b) self).b = arg1;
                    block = 10; continue;
                case 8:
                    iA1 = iA1 - i0;
                    arg1 = new int[iA1];
                    ((api.s5.b) self).b = arg1;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    api.java.lang.System.arraycopy(arg2, i0, arg1, i1, i2);
                    block = 10; continue;
                case 9:
                    ((api.s5.b) self).b = arg2;
                case 10:
                    return;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ls5/b;)Ls5/b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.b) self).a;
                    o1 = ((api.s5.b) arg1).a;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.s5.b) self).f();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    i0 = ((api.s5.b) arg1).f();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = ((api.s5.b) self).b;
                    arg1 = ((api.s5.b) arg1).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o6 = o0;
                    o0 = arg1;
                    arg1 = o6;
                case 8:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new int[i1];
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 - i3;
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o0, i3, o1, i3, i2);
                    i3 = i2;
                case 9:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (i3 >= i4) { block = 11; continue; }
                case 10:
                    i4 = i3 - i2;
                    i4 = ((int[]) arg1)[i4];
                    i5 = ((int[]) o0)[i3];
                    i4 = api.s5.a.a(i4, i5);
                    ((int[]) o1)[i3] = i4;
                    i3 = i3 + 1;
                    block = 9; continue;
                case 11:
                    arg1 = api.s5.b.$allocate();
                    o0 = ((api.s5.b) self).a;
                    ((api.s5.b) arg1).$init(o0, o1);
                    return arg1;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "GenericGFPolys do not have same GenericGF field";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ls5/b;)[Ls5/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.b) self).a;
                    o1 = ((api.s5.b) arg1).a;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.s5.b) arg1).f();
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.s5.b) self).a;
                    o0 = ((api.s5.a) o0).e();
                    i1 = ((api.s5.b) arg1).e();
                    i1 = ((api.s5.b) arg1).c(i1);
                    o2 = ((api.s5.b) self).a;
                    i1 = ((api.s5.a) o2).f(i1);
                    o2 = self;
                case 3:
                    i3 = ((api.s5.b) o2).e();
                    i4 = ((api.s5.b) arg1).e();
                    if (i3 < i4) { block = 6; continue; }
                case 4:
                    i3 = ((api.s5.b) o2).f();
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    i3 = ((api.s5.b) o2).e();
                    i4 = ((api.s5.b) arg1).e();
                    i3 = i3 - i4;
                    o4 = ((api.s5.b) self).a;
                    i5 = ((api.s5.b) o2).e();
                    i5 = ((api.s5.b) o2).c(i5);
                    i4 = ((api.s5.a) o4).h(i5, i1);
                    o5 = ((api.s5.b) arg1).h(i3, i4);
                    o6 = ((api.s5.b) self).a;
                    o3 = ((api.s5.a) o6).b(i3, i4);
                    o0 = ((api.s5.b) o0).a(o3);
                    o2 = ((api.s5.b) o2).a(o5);
                    block = 3; continue;
                case 6:
                    arg1 = new api.s5.b[] {(api.s5.b) o0, (api.s5.b) o2};
                    return arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Divide by 0";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "GenericGFPolys do not have same GenericGF field";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(I)I */
    public static int c(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.s5.b) self).b;
        i1 = java.lang.reflect.Array.getLength(o0);
        i1 = i1 + -1;
        i1 = i1 - arg1;
        arg1 = ((int[]) o0)[i1];
        return arg1;
    }

    /** d()[I */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s5.b) self).b;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.s5.b) self).b;
        i0 = java.lang.reflect.Array.getLength(o0);
        i0 = i0 + -1;
        return i0;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.b) self).b;
                    i1 = 0;
                    o1 = null;
                    i0 = ((int[]) o0)[i1];
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    return i1;
            }
        }
    }

    /** g(Ls5/b;)Ls5/b; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.b) self).a;
                    o1 = ((api.s5.b) arg1).a;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.s5.b) self).f();
                    if (i0 != 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.s5.b) arg1).f();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = ((api.s5.b) self).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    arg1 = ((api.s5.b) arg1).b;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1 + i2;
                    i3 = i3 + -1;
                    o3 = new int[i3];
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 5:
                    if (i5 >= i1) { block = 10; continue; }
                case 6:
                    i6 = ((int[]) o0)[i5];
                    i7 = i4;
                case 7:
                    if (i7 >= i2) { block = 9; continue; }
                case 8:
                    i8 = i5 + i7;
                    i9 = ((int[]) o3)[i8];
                    o10 = ((api.s5.b) self).a;
                    i11 = ((int[]) arg1)[i7];
                    i10 = ((api.s5.a) o10).h(i6, i11);
                    i9 = api.s5.a.a(i9, i10);
                    ((int[]) o3)[i8] = i9;
                    i7 = i7 + 1;
                    block = 7; continue;
                case 9:
                    i5 = i5 + 1;
                    block = 5; continue;
                case 10:
                    arg1 = api.s5.b.$allocate();
                    o0 = ((api.s5.b) self).a;
                    ((api.s5.b) arg1).$init(o0, o3);
                    return arg1;
                case 11:
                    arg1 = ((api.s5.b) self).a;
                    arg1 = ((api.s5.a) arg1).e();
                    return arg1;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "GenericGFPolys do not have same GenericGF field";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(II)Ls5/b; */
    public static Object h(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 7; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.s5.b) self).a;
                    oA1 = ((api.s5.a) oA1).e();
                    return oA1;
                case 3:
                    o0 = ((api.s5.b) self).b;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    arg1 = arg1 + i0;
                    oA1 = new int[arg1];
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    o2 = ((api.s5.b) self).a;
                    o3 = ((api.s5.b) self).b;
                    i3 = ((int[]) o3)[i1];
                    i2 = ((api.s5.a) o2).h(i3, arg2);
                    ((int[]) oA1)[i1] = i2;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    oA2 = api.s5.b.$allocate();
                    o0 = ((api.s5.b) self).a;
                    ((api.s5.b) oA2).$init(o0, oA1);
                    return oA2;
                case 7:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s5.b) self).f();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "0";
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.s5.b) self).e();
                    i1 = i1 * 8;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = ((api.s5.b) self).e();
                case 3:
                    if (i1 < 0) { block = 24; continue; }
                case 4:
                    i2 = ((api.s5.b) self).c(i1);
                    if (i2 == 0) { block = 23; continue; }
                case 5:
                    if (i2 >= 0) { block = 10; continue; }
                case 6:
                    i3 = ((api.s5.b) self).e();
                    if (i1 != i3) { block = 8; continue; }
                case 7:
                    o3 = "-";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    block = 9; continue;
                case 8:
                    o3 = " - ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 9:
                    i2 = -i2;
                    block = 12; continue;
                case 10:
                    i3 = ((api.java.lang.StringBuilder) o0).length();
                    if (i3 <= 0) { block = 12; continue; }
                case 11:
                    o3 = " + ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 12:
                    i3 = 1;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    if (i2 == i3) { block = 19; continue; }
                case 14:
                    o4 = ((api.s5.b) self).a;
                    i2 = ((api.s5.a) o4).g(i2);
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    i2 = 49;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 19; continue;
                case 16:
                    if (i2 != i3) { block = 18; continue; }
                case 17:
                    i2 = 97;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 19; continue;
                case 18:
                    o4 = "a^";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                case 19:
                    if (i1 == 0) { block = 23; continue; }
                case 20:
                    if (i1 != i3) { block = 22; continue; }
                case 21:
                    i2 = 120;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 23; continue;
                case 22:
                    o2 = "x^";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                case 23:
                    i1 = i1 + -1;
                    block = 3; continue;
                case 24:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
