package lowered.r5;

/** MinimalECIInput.java (r5.f) */
public final class MinimalECIInput {
    /** [I */
    public int[] a;
    public int b;

    /** <init>(Ljava/lang/String;Ljava/nio/charset/Charset;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.r5.MinimalECIInput) self).b = arg3;
                    o0 = api.r5.ECIEncoderSet.$allocate();
                    ((api.r5.ECIEncoderSet) o0).$init(arg1, arg2, arg3);
                    iA2 = ((api.r5.ECIEncoderSet) o0).g();
                    i1 = 1;
                    if (iA2 != i1) { block = 6; continue; }
                case 1:
                    iA2 = ((api.java.lang.String) arg1).length();
                    arg2 = new int[iA2];
                    ((api.r5.MinimalECIInput) self).a = arg2;
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    o0 = ((api.r5.MinimalECIInput) self).a;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (iA2 >= i0) { block = 7; continue; }
                case 3:
                    i0 = ((api.java.lang.String) arg1).charAt(iA2);
                    o1 = ((api.r5.MinimalECIInput) self).a;
                    if (i0 != arg3) { block = 5; continue; }
                case 4:
                    i0 = 1000;
                case 5:
                    ((int[]) o1)[iA2] = i0;
                    iA2 = iA2 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = api.r5.MinimalECIInput.e(arg1, o0, arg3);
                    ((api.r5.MinimalECIInput) self).a = arg1;
                case 7:
                    return;
            }
        }
    }

    /** c([[Lr5/f$b;ILr5/f$b;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((Object[]) arg1)[arg2];
                    i1 = api.r5.MinimalECIInput$b.a(arg3);
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((Object[]) arg1)[arg2];
                    i1 = api.r5.MinimalECIInput$b.a(arg3);
                    o0 = ((Object[]) o0)[i1];
                    i0 = api.r5.MinimalECIInput$b.b(o0);
                    i1 = api.r5.MinimalECIInput$b.b(arg3);
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    arg1 = ((Object[]) arg1)[arg2];
                    arg2 = api.r5.MinimalECIInput$b.a(arg3);
                    ((Object[]) arg1)[arg2] = arg3;
                case 3:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;Lr5/d;[[Lr5/f$b;ILr5/f$b;I)V */
    public static void d(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o14 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = arg2;
                    i8 = arg4;
                    o0 = arg1;
                    i9 = arg6;
                    i10 = ((api.java.lang.String) arg1).charAt(i8);
                    i0 = ((api.r5.ECIEncoderSet) arg2).g();
                    i1 = ((api.r5.ECIEncoderSet) arg2).f();
                    if (i1 < 0) { block = 4; continue; }
                case 1:
                    if (i10 == i9) { block = 3; continue; }
                case 2:
                    i1 = ((api.r5.ECIEncoderSet) arg2).f();
                    i1 = ((api.r5.ECIEncoderSet) o7).a(i10, i1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.r5.ECIEncoderSet) arg2).f();
                    i1 = i0 + 1;
                    i11 = i1;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    i11 = i0;
                    i0 = i1;
                case 5:
                    i12 = i0;
                case 6:
                    if (i12 >= i11) { block = 13; continue; }
                case 7:
                    if (i10 == i9) { block = 11; continue; }
                case 8:
                    i0 = ((api.r5.ECIEncoderSet) o7).a(i10, i12);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = arg3;
                    block = 12; continue;
                case 11:
                    i13 = i8 + 1;
                    o14 = api.r5.MinimalECIInput$b.$allocate();
                    i6 = 0;
                    o6 = null;
                    o0 = o14;
                    i1 = i10;
                    o2 = arg2;
                    i3 = i12;
                    o4 = arg5;
                    i5 = arg6;
                    ((api.r5.MinimalECIInput$b) o0).$init(i1, o2, i3, o4, i5, o6);
                    o0 = arg3;
                    api.r5.MinimalECIInput.c(o0, i13, o14);
                case 12:
                    i12 = i12 + 1;
                    block = 6; continue;
                case 13:
                    return;
            }
        }
    }

    /** e(Ljava/lang/String;Lr5/d;I)[I */
    public static Object e(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = i0 + 1;
                    i2 = ((api.r5.ECIEncoderSet) arg2).g();
                    i3 = 2;
                    o3 = new int[i3];
                    i4 = 1;
                    ((int[]) o3)[i4] = i2;
                    i2 = 0;
                    o2 = null;
                    ((int[]) o3)[i2] = i1;
                    o1 = api.r5.MinimalECIInput$b.class;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.r5.MinimalECIInput$b[][].class);
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o5 = arg1;
                    o6 = arg2;
                    o7 = o1;
                    i10 = arg3;
                    api.r5.MinimalECIInput.d(o5, o6, o7, i8, o9, i10);
                    i3 = i4;
                case 1:
                    if (i3 > i0) { block = 12; continue; }
                case 2:
                    i11 = i2;
                case 3:
                    i5 = ((api.r5.ECIEncoderSet) arg2).g();
                    if (i11 >= i5) { block = 8; continue; }
                case 4:
                    o5 = ((Object[]) o1)[i3];
                    o9 = ((Object[]) o5)[i11];
                    if (o9 == null) { block = 7; continue; }
                case 5:
                    if (i3 >= i0) { block = 7; continue; }
                case 6:
                    o5 = arg1;
                    o6 = arg2;
                    o7 = o1;
                    i8 = i3;
                    i10 = arg3;
                    api.r5.MinimalECIInput.d(o5, o6, o7, i8, o9, i10);
                case 7:
                    i11 = i11 + 1;
                    block = 3; continue;
                case 8:
                    i5 = i2;
                case 9:
                    i6 = ((api.r5.ECIEncoderSet) arg2).g();
                    if (i5 >= i6) { block = 11; continue; }
                case 10:
                    i6 = i3 + -1;
                    o6 = ((Object[]) o1)[i6];
                    i7 = 0;
                    o7 = null;
                    ((Object[]) o6)[i5] = o7;
                    i5 = i5 + 1;
                    block = 9; continue;
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    arg3 = -1;
                    i3 = 0x7fffffff;
                    i5 = i2;
                case 13:
                    i6 = ((api.r5.ECIEncoderSet) arg2).g();
                    if (i5 >= i6) { block = 18; continue; }
                case 14:
                    o6 = ((Object[]) o1)[i0];
                    o6 = ((Object[]) o6)[i5];
                    if (o6 == null) { block = 17; continue; }
                case 15:
                    i7 = api.r5.MinimalECIInput$b.b(o6);
                    if (i7 >= i3) { block = 17; continue; }
                case 16:
                    arg3 = api.r5.MinimalECIInput$b.b(o6);
                    i3 = arg3;
                    arg3 = i5;
                case 17:
                    i5 = i5 + 1;
                    block = 13; continue;
                case 18:
                    if (arg3 < 0) { block = 36; continue; }
                case 19:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                    o0 = ((Object[]) o1)[i0];
                    oA2 = ((Object[]) o0)[arg3];
                case 20:
                    if (oA2 == null) { block = 32; continue; }
                case 21:
                    i0 = ((api.r5.MinimalECIInput$b) oA2).e();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    i0 = 1000;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(i2, o0);
                    block = 26; continue;
                case 23:
                    i0 = api.r5.MinimalECIInput$b.c(oA2);
                    i1 = api.r5.MinimalECIInput$b.a(oA2);
                    o0 = ((api.r5.ECIEncoderSet) arg2).b(i0, i1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 - i4;
                case 24:
                    if (i1 < 0) { block = 26; continue; }
                case 25:
                    i3 = ((byte[]) o0)[i1];
                    i3 = i3 & 255;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.List) arg1).add(i2, o3);
                    i1 = i1 + -1;
                    block = 24; continue;
                case 26:
                    o0 = api.r5.MinimalECIInput$b.d(oA2);
                    if (o0 != null) { block = 28; continue; }
                case 27:
                    i0 = i2;
                    block = 29; continue;
                case 28:
                    o0 = api.r5.MinimalECIInput$b.d(oA2);
                    i0 = api.r5.MinimalECIInput$b.a(o0);
                case 29:
                    i1 = api.r5.MinimalECIInput$b.a(oA2);
                    if (i0 == i1) { block = 31; continue; }
                case 30:
                    i0 = api.r5.MinimalECIInput$b.a(oA2);
                    i0 = ((api.r5.ECIEncoderSet) arg2).e(i0);
                    i0 = i0 + 256;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.List) arg1).add(i2, o0);
                case 31:
                    oA2 = api.r5.MinimalECIInput$b.d(oA2);
                    block = 20; continue;
                case 32:
                    iA1 = ((api.java.util.List) arg1).size();
                    oA2 = new int[iA1];
                case 33:
                    if (i2 >= iA1) { block = 35; continue; }
                case 34:
                    o0 = ((api.java.util.List) arg1).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((int[]) oA2)[i2] = i0;
                    i2 = i2 + 1;
                    block = 33; continue;
                case 35:
                    return oA2;
                case 36:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Failed to encode \"";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "\"";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** a(I)I */
    public static int a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.r5.MinimalECIInput) self).length();
                    if (arg1 >= i0) { block = 5; continue; }
                case 2:
                    i0 = ((api.r5.MinimalECIInput) self).b(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.r5.MinimalECIInput) self).a;
                    arg1 = ((int[]) o0)[arg1];
                    arg1 = arg1 + -256;
                    return arg1;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "value at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " is not an ECI but a character";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(I)Z */
    public static int b(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.r5.MinimalECIInput) self).length();
                    if (arg1 >= i0) { block = 7; continue; }
                case 2:
                    o0 = ((api.r5.MinimalECIInput) self).a;
                    arg1 = ((int[]) o0)[arg1];
                    i0 = 255;
                    if (arg1 <= i0) { block = 5; continue; }
                case 3:
                    i0 = 999;
                    if (arg1 > i0) { block = 5; continue; }
                case 4:
                    arg1 = 1;
                    block = 6; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                case 6:
                    return arg1;
                case 7:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** charAt(I)C */
    public static int charAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.r5.MinimalECIInput) self).length();
                    if (arg1 >= i0) { block = 9; continue; }
                case 2:
                    i0 = ((api.r5.MinimalECIInput) self).b(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    i0 = ((api.r5.MinimalECIInput) self).h(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.r5.MinimalECIInput) self).b;
                case 5:
                    arg1 = (char) arg1;
                    block = 7; continue;
                case 6:
                    o0 = ((api.r5.MinimalECIInput) self).a;
                    arg1 = ((int[]) o0)[arg1];
                    block = 5; continue;
                case 7:
                    return arg1;
                case 8:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "value at ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " is not a character but an ECI";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 9:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.r5.MinimalECIInput) self).b;
        return i0;
    }

    /** g(II)Z */
    public static int g(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 + arg2;
                    i1 = 1;
                    i0 = i0 - i1;
                    o2 = ((api.r5.MinimalECIInput) self).a;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = 0;
                    o3 = null;
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    return i3;
                case 2:
                    i0 = i3;
                case 3:
                    if (i0 >= arg2) { block = 7; continue; }
                case 4:
                    i2 = arg1 + i0;
                    i2 = ((api.r5.MinimalECIInput) self).b(i2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return i3;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** h(I)Z */
    public static int h(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.r5.MinimalECIInput) self).length();
                    if (arg1 >= i0) { block = 6; continue; }
                case 2:
                    o0 = ((api.r5.MinimalECIInput) self).a;
                    arg1 = ((int[]) o0)[arg1];
                    i0 = 1000;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return arg1;
                case 6:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** length()I */
    public static int length(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.r5.MinimalECIInput) self).a;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** subSequence(II)Ljava/lang/CharSequence; */
    public static Object subSequence(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 9; continue; }
                case 1:
                    if (arg1 > arg2) { block = 9; continue; }
                case 2:
                    i0 = ((api.r5.MinimalECIInput) self).length();
                    if (arg2 > i0) { block = 9; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                case 4:
                    if (arg1 >= arg2) { block = 8; continue; }
                case 5:
                    i1 = ((api.r5.MinimalECIInput) self).b(arg1);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i1 = ((api.r5.MinimalECIInput) self).charAt(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    arg1 = arg1 + 1;
                    block = 4; continue;
                case 7:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "value at ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " is not a character but an ECI";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 8:
                    return o0;
                case 9:
                    oA2 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) oA2).$init(oA1);
                    throw (Throwable) oA2;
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
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.r5.MinimalECIInput) self).length();
                    if (i1 >= i2) { block = 10; continue; }
                case 2:
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    i2 = ((api.r5.MinimalECIInput) self).b(i1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = "ECI(";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.r5.MinimalECIInput) self).a(i1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    i2 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 9; continue;
                case 6:
                    i2 = ((api.r5.MinimalECIInput) self).charAt(i1);
                    i3 = 128;
                    if (i2 >= i3) { block = 8; continue; }
                case 7:
                    i2 = 39;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i3 = ((api.r5.MinimalECIInput) self).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    block = 9; continue;
                case 8:
                    i2 = ((api.r5.MinimalECIInput) self).charAt(i1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
