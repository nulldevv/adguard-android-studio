package lowered.q5;

/** HighLevelEncoder.java (q5.d) */
public final class HighLevelEncoder {
    /** [Ljava/lang/String; */
    public static String[] c;
    /** [[I */
    public static int[][] d;
    /** [[I */
    public static int[][] e;
    /** [[I */
    public static int[][] f;
    /** [B */
    public byte[] a;
    /** Ljava/nio/charset/Charset; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i3 = 12;
                    i4 = 44;
                    i6 = 28;
                    i7 = 13;
                    i8 = 46;
                    o9 = "MIXED";
                    o10 = "PUNCT";
                    o11 = "UPPER";
                    o12 = "LOWER";
                    o13 = "DIGIT";
                    o9 = new api.java.lang.String[] {(api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o9, (api.java.lang.String) o10};
                    api.q5.HighLevelEncoder.c = o9;
                    i9 = 0;
                    o9 = null;
                    i10 = 0x5001c;
                    i11 = 0x5001e;
                    i12 = 0x5001d;
                    i13 = 0xa03be;
                    o14 = new int[] {i9, i10, i11, i12, i13};
                    i15 = 0x901ee;
                    o15 = new int[] {i15, i9, i11, i12, i13};
                    i0 = 0x901dd;
                    i1 = 0xe3bbe;
                    i5 = 0x4000e;
                    i2 = 0x901dc;
                    o0 = new int[] {i5, i2, i9, i0, i1};
                    o1 = new int[] {i12, i10, i13, i9, i11};
                    i2 = 0xa03fe;
                    i5 = 0xa03fd;
                    i10 = 0x5001f;
                    i11 = 0xa03fc;
                    o2 = new int[] {i10, i11, i2, i5, i9};
                    o0 = new int[][] {(int[]) o14, (int[]) o15, (int[]) o0, (int[]) o1, (int[]) o2};
                    api.q5.HighLevelEncoder.d = o0;
                    i0 = 2;
                    o1 = new int[i0];
                    i2 = 1;
                    i5 = 256;
                    ((int[]) o1)[i2] = i5;
                    i5 = 5;
                    ((int[]) o1)[i9] = i5;
                    o5 = api.java.lang.Integer.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o5, o1);
                    o1 = bridge.Runtime.cast(o1, int[][].class);
                    api.q5.HighLevelEncoder.e = o1;
                    o1 = ((Object[]) o1)[i9];
                    i5 = 32;
                    ((int[]) o1)[i5] = i2;
                    i1 = 65;
                case 1:
                    i10 = 90;
                    if (i1 > i10) { block = 3; continue; }
                case 2:
                    o10 = api.q5.HighLevelEncoder.e;
                    o10 = ((Object[]) o10)[i9];
                    i11 = i1 + -63;
                    ((int[]) o10)[i1] = i11;
                    i1 = i1 + i2;
                    block = 1; continue;
                case 3:
                    o1 = api.q5.HighLevelEncoder.e;
                    o1 = ((Object[]) o1)[i2];
                    ((int[]) o1)[i5] = i2;
                    i1 = 97;
                case 4:
                    i10 = 122;
                    if (i1 > i10) { block = 6; continue; }
                case 5:
                    o10 = api.q5.HighLevelEncoder.e;
                    o10 = ((Object[]) o10)[i2];
                    i11 = i1 + -95;
                    ((int[]) o10)[i1] = i11;
                    i1 = i1 + i2;
                    block = 4; continue;
                case 6:
                    o1 = api.q5.HighLevelEncoder.e;
                    o1 = ((Object[]) o1)[i0];
                    ((int[]) o1)[i5] = i2;
                    i1 = 48;
                case 7:
                    i5 = 57;
                    if (i1 > i5) { block = 9; continue; }
                case 8:
                    o5 = api.q5.HighLevelEncoder.e;
                    o5 = ((Object[]) o5)[i0];
                    i10 = i1 + -46;
                    ((int[]) o5)[i1] = i10;
                    i1 = i1 + i2;
                    block = 7; continue;
                case 9:
                    o1 = api.q5.HighLevelEncoder.e;
                    o1 = ((Object[]) o1)[i0];
                    ((int[]) o1)[i4] = i3;
                    ((int[]) o1)[i8] = i7;
                    o1 = new int[i6];
                    ((int[]) o1)[0] = 0;
                    ((int[]) o1)[1] = 32;
                    ((int[]) o1)[2] = 1;
                    ((int[]) o1)[3] = 2;
                    ((int[]) o1)[4] = 3;
                    ((int[]) o1)[5] = 4;
                    ((int[]) o1)[6] = 5;
                    ((int[]) o1)[7] = 6;
                    ((int[]) o1)[8] = 7;
                    ((int[]) o1)[9] = 8;
                    ((int[]) o1)[10] = 9;
                    ((int[]) o1)[11] = 10;
                    ((int[]) o1)[12] = 11;
                    ((int[]) o1)[13] = 12;
                    ((int[]) o1)[14] = 13;
                    ((int[]) o1)[15] = 27;
                    ((int[]) o1)[16] = 28;
                    ((int[]) o1)[17] = 29;
                    ((int[]) o1)[18] = 30;
                    ((int[]) o1)[19] = 31;
                    ((int[]) o1)[20] = 64;
                    ((int[]) o1)[21] = 92;
                    ((int[]) o1)[22] = 94;
                    ((int[]) o1)[23] = 95;
                    ((int[]) o1)[24] = 96;
                    ((int[]) o1)[25] = 124;
                    ((int[]) o1)[26] = 126;
                    ((int[]) o1)[27] = 127;
                    i3 = i9;
                case 10:
                    if (i3 >= i6) { block = 12; continue; }
                case 11:
                    o4 = api.q5.HighLevelEncoder.e;
                    i5 = 3;
                    o4 = ((Object[]) o4)[i5];
                    i5 = ((int[]) o1)[i3];
                    ((int[]) o4)[i5] = i3;
                    i3 = i3 + i2;
                    block = 10; continue;
                case 12:
                    i3 = 31;
                    o1 = new int[i3];
                    ((int[]) o1)[0] = 0;
                    ((int[]) o1)[1] = 13;
                    ((int[]) o1)[2] = 0;
                    ((int[]) o1)[3] = 0;
                    ((int[]) o1)[4] = 0;
                    ((int[]) o1)[5] = 0;
                    ((int[]) o1)[6] = 33;
                    ((int[]) o1)[7] = 39;
                    ((int[]) o1)[8] = 35;
                    ((int[]) o1)[9] = 36;
                    ((int[]) o1)[10] = 37;
                    ((int[]) o1)[11] = 38;
                    ((int[]) o1)[12] = 39;
                    ((int[]) o1)[13] = 40;
                    ((int[]) o1)[14] = 41;
                    ((int[]) o1)[15] = 42;
                    ((int[]) o1)[16] = 43;
                    ((int[]) o1)[17] = 44;
                    ((int[]) o1)[18] = 45;
                    ((int[]) o1)[19] = 46;
                    ((int[]) o1)[20] = 47;
                    ((int[]) o1)[21] = 58;
                    ((int[]) o1)[22] = 59;
                    ((int[]) o1)[23] = 60;
                    ((int[]) o1)[24] = 61;
                    ((int[]) o1)[25] = 62;
                    ((int[]) o1)[26] = 63;
                    ((int[]) o1)[27] = 91;
                    ((int[]) o1)[28] = 93;
                    ((int[]) o1)[29] = 123;
                    ((int[]) o1)[30] = 125;
                    i4 = i9;
                case 13:
                    if (i4 >= i3) { block = 17; continue; }
                case 14:
                    i5 = ((int[]) o1)[i4];
                    if (i5 <= 0) { block = 16; continue; }
                case 15:
                    o7 = api.q5.HighLevelEncoder.e;
                    i8 = 4;
                    o7 = ((Object[]) o7)[i8];
                    ((int[]) o7)[i5] = i4;
                case 16:
                    i4 = i4 + i2;
                    block = 13; continue;
                case 17:
                    o1 = new int[i0];
                    i3 = 6;
                    ((int[]) o1)[i2] = i3;
                    ((int[]) o1)[i9] = i3;
                    o3 = api.java.lang.Integer.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o3, o1);
                    o1 = bridge.Runtime.cast(o1, int[][].class);
                    api.q5.HighLevelEncoder.f = o1;
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i9;
                case 18:
                    if (i4 >= i3) { block = 20; continue; }
                case 19:
                    o5 = ((Object[]) o1)[i4];
                    i7 = -1;
                    api.java.util.Arrays.fill$2(o5, i7);
                    i4 = i4 + i2;
                    block = 18; continue;
                case 20:
                    o1 = api.q5.HighLevelEncoder.f;
                    o3 = ((Object[]) o1)[i9];
                    i4 = 4;
                    ((int[]) o3)[i4] = i9;
                    o2 = ((Object[]) o1)[i2];
                    ((int[]) o2)[i4] = i9;
                    ((int[]) o2)[i9] = i6;
                    i2 = 3;
                    o2 = ((Object[]) o1)[i2];
                    ((int[]) o2)[i4] = i9;
                    o0 = ((Object[]) o1)[i0];
                    ((int[]) o0)[i4] = i9;
                    i1 = 15;
                    ((int[]) o0)[i9] = i1;
                    return;
            }
        }
    }

    /** <init>([BLjava/nio/charset/Charset;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.q5.HighLevelEncoder) self).a = arg1;
        ((api.q5.HighLevelEncoder) self).b = arg2;
        return;
    }

    /** b(Ljava/lang/Iterable;)Ljava/util/Collection; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.q5.State.class);
                    o2 = ((api.java.util.Deque) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.q5.State.class);
                    i4 = ((api.q5.State) o3).h(o1);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    i3 = ((api.q5.State) o1).h(o3);
                    if (i3 == 0) { block = 3; continue; }
                case 7:
                    ((api.java.util.Iterator) o2).remove();
                    block = 3; continue;
                case 8:
                    ((api.java.util.Deque) o0).addFirst(o1);
                    block = 1; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** d(Lq5/f;IILjava/util/Collection;)V */
    public static void d(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q5.State) arg1).d(arg2);
                    i1 = 4;
                    o2 = ((api.q5.State) o0).i(i1, arg3);
                    ((api.java.util.Collection) arg4).add(o2);
                    i2 = ((api.q5.State) arg1).g();
                    if (i2 == i1) { block = 2; continue; }
                case 1:
                    o2 = ((api.q5.State) o0).j(i1, arg3);
                    ((api.java.util.Collection) arg4).add(o2);
                case 2:
                    i2 = 3;
                    i3 = 1;
                    if (arg3 == i2) { block = 4; continue; }
                case 3:
                    if (arg3 != i1) { block = 5; continue; }
                case 4:
                    arg3 = 16 - arg3;
                    i1 = 2;
                    oA2 = ((api.q5.State) o0).i(i1, arg3);
                    oA2 = ((api.q5.State) oA2).i(i1, i3);
                    ((api.java.util.Collection) arg4).add(oA2);
                case 5:
                    arg3 = ((api.q5.State) arg1).e();
                    if (arg3 <= 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.q5.State) arg1).a(arg2);
                    arg2 = arg2 + i3;
                    arg1 = ((api.q5.State) arg1).a(arg2);
                    ((api.java.util.Collection) arg4).add(arg1);
                case 7:
                    return;
            }
        }
    }

    /** f(Ljava/lang/Iterable;II)Ljava/util/Collection; */
    public static Object f(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.q5.State.class);
                    api.q5.HighLevelEncoder.d(o1, arg2, arg3, o0);
                    block = 1; continue;
                case 3:
                    arg1 = api.q5.HighLevelEncoder.b(o0);
                    return arg1;
            }
        }
    }

    /** a()Lr5/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q5.State.f;
                    o1 = ((api.q5.HighLevelEncoder) self).b;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = api.r5.CharacterSetECI.getCharacterSetECI(o1);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.r5.CharacterSetECI) o1).getValue();
                    o0 = ((api.q5.State) o0).b(i1);
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No ECI code for character set ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.q5.HighLevelEncoder) self).b;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.util.Collections.singletonList(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 5:
                    o3 = ((api.q5.HighLevelEncoder) self).a;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i4) { block = 26; continue; }
                case 6:
                    i4 = i2 + 1;
                    i5 = java.lang.reflect.Array.getLength(o3);
                    if (i4 >= i5) { block = 8; continue; }
                case 7:
                    i5 = ((byte[]) o3)[i4];
                    block = 9; continue;
                case 8:
                    i5 = i1;
                case 9:
                    i3 = ((byte[]) o3)[i2];
                    i6 = 13;
                    if (i3 == i6) { block = 20; continue; }
                case 10:
                    i6 = 44;
                    i7 = 32;
                    if (i3 == i6) { block = 18; continue; }
                case 11:
                    i6 = 46;
                    if (i3 == i6) { block = 16; continue; }
                case 12:
                    i6 = 58;
                    if (i3 == i6) { block = 14; continue; }
                case 13:
                    i3 = i1;
                    block = 22; continue;
                case 14:
                    if (i5 != i7) { block = 13; continue; }
                case 15:
                    i3 = 5;
                    block = 22; continue;
                case 16:
                    if (i5 != i7) { block = 13; continue; }
                case 17:
                    i3 = 3;
                    block = 22; continue;
                case 18:
                    if (i5 != i7) { block = 13; continue; }
                case 19:
                    i3 = 4;
                    block = 22; continue;
                case 20:
                    i3 = 10;
                    if (i5 != i3) { block = 13; continue; }
                case 21:
                    i3 = 2;
                case 22:
                    if (i3 <= 0) { block = 24; continue; }
                case 23:
                    o0 = api.q5.HighLevelEncoder.f(o0, i2, i3);
                    i2 = i4;
                    block = 25; continue;
                case 24:
                    o0 = ((api.q5.HighLevelEncoder) self).e(o0, i2);
                case 25:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 26:
                    o1 = api.q5.HighLevelEncoder$a.$allocate();
                    ((api.q5.HighLevelEncoder$a) o1).$init(self);
                    o0 = api.java.util.Collections.min(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.q5.State.class);
                    o1 = ((api.q5.HighLevelEncoder) self).a;
                    o0 = ((api.q5.State) o0).k(o1);
                    return o0;
            }
        }
    }

    /** c(Lq5/f;ILjava/util/Collection;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q5.HighLevelEncoder) self).a;
                    i0 = ((byte[]) o0)[arg2];
                    i0 = i0 & 255;
                    i0 = (char) i0;
                    o1 = api.q5.HighLevelEncoder.e;
                    i2 = ((api.q5.State) arg1).g();
                    o1 = ((Object[]) o1)[i2];
                    i1 = ((int[]) o1)[i0];
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    i4 = 4;
                    if (i2 > i4) { block = 16; continue; }
                case 5:
                    o4 = api.q5.HighLevelEncoder.e;
                    o4 = ((Object[]) o4)[i2];
                    i4 = ((int[]) o4)[i0];
                    if (i4 <= 0) { block = 15; continue; }
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o3 = ((api.q5.State) arg1).d(arg2);
                case 8:
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    i5 = ((api.q5.State) arg1).g();
                    if (i2 == i5) { block = 11; continue; }
                case 10:
                    i5 = 2;
                    if (i2 != i5) { block = 12; continue; }
                case 11:
                    o5 = ((api.q5.State) o3).i(i2, i4);
                    ((api.java.util.Collection) arg3).add(o5);
                case 12:
                    if (i1 != 0) { block = 15; continue; }
                case 13:
                    o5 = api.q5.HighLevelEncoder.f;
                    i6 = ((api.q5.State) arg1).g();
                    o5 = ((Object[]) o5)[i6];
                    i5 = ((int[]) o5)[i2];
                    if (i5 < 0) { block = 15; continue; }
                case 14:
                    o4 = ((api.q5.State) o3).j(i2, i4);
                    ((api.java.util.Collection) arg3).add(o4);
                case 15:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 16:
                    i1 = ((api.q5.State) arg1).e();
                    if (i1 > 0) { block = 18; continue; }
                case 17:
                    o1 = api.q5.HighLevelEncoder.e;
                    i2 = ((api.q5.State) arg1).g();
                    o1 = ((Object[]) o1)[i2];
                    i0 = ((int[]) o1)[i0];
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.q5.State) arg1).a(arg2);
                    ((api.java.util.Collection) arg3).add(arg1);
                case 19:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Iterable;I)Ljava/util/Collection; */
    public static Object e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.q5.State.class);
                    ((api.q5.HighLevelEncoder) self).c(o1, arg2, o0);
                    block = 1; continue;
                case 3:
                    arg1 = api.q5.HighLevelEncoder.b(o0);
                    return arg1;
            }
        }
    }
}
