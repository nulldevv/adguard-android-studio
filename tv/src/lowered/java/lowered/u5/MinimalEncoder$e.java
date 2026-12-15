package lowered.u5;

/** MinimalEncoder.java (u5.k$e) */
public final class MinimalEncoder$e {
    /** [B */
    public byte[] a;

    /** <init>(Lu5/k$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.u5.MinimalEncoder$b.b(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.u5.MinimalEncoder$b.c(arg1);
                    o5 = api.u5.MinimalEncoder$d.C40;
                    i6 = 0;
                    o6 = null;
                    if (o4 == o5) { block = 3; continue; }
                case 1:
                    o4 = api.u5.MinimalEncoder$b.c(arg1);
                    o5 = api.u5.MinimalEncoder$d.TEXT;
                    if (o4 == o5) { block = 3; continue; }
                case 2:
                    o4 = api.u5.MinimalEncoder$b.c(arg1);
                    o5 = api.u5.MinimalEncoder$d.X12;
                    if (o4 != o5) { block = 5; continue; }
                case 3:
                    o4 = ((api.u5.MinimalEncoder$b) arg1).o();
                    o5 = api.u5.MinimalEncoder$d.ASCII;
                    if (o4 == o5) { block = 5; continue; }
                case 4:
                    i4 = 254;
                    o4 = api.u5.MinimalEncoder$b.h(i4);
                    i4 = api.u5.MinimalEncoder$e.c(o4, o1);
                    block = 6; continue;
                case 5:
                    i4 = i6;
                case 6:
                    o5 = arg1;
                case 7:
                    if (o5 == null) { block = 17; continue; }
                case 8:
                    o7 = ((api.u5.MinimalEncoder$b) o5).m();
                    i7 = api.u5.MinimalEncoder$e.c(o7, o1);
                    i4 = i4 + i7;
                    o7 = api.u5.MinimalEncoder$b.d(o5);
                    if (o7 == null) { block = 10; continue; }
                case 9:
                    o7 = ((api.u5.MinimalEncoder$b) o5).u();
                    o8 = ((api.u5.MinimalEncoder$b) o5).s();
                    if (o7 == o8) { block = 16; continue; }
                case 10:
                    o7 = ((api.u5.MinimalEncoder$b) o5).s();
                    o8 = api.u5.MinimalEncoder$d.B256;
                    if (o7 != o8) { block = 15; continue; }
                case 11:
                    i7 = 249;
                    if (i4 > i7) { block = 13; continue; }
                case 12:
                    i7 = (byte) i4;
                    o7 = api.java.lang.Byte.valueOf(i7);
                    ((api.java.util.List) o1).add(i6, o7);
                    i4 = i4 + 1;
                    block = 14; continue;
                case 13:
                    i8 = i4 % 250;
                    i8 = (byte) i8;
                    o8 = api.java.lang.Byte.valueOf(i8);
                    ((api.java.util.List) o1).add(i6, o8);
                    i8 = i4 / 250;
                    i8 = i8 + i7;
                    i7 = (byte) i8;
                    o7 = api.java.lang.Byte.valueOf(i7);
                    ((api.java.util.List) o1).add(i6, o7);
                    i4 = i4 + 2;
                case 14:
                    i7 = ((api.java.util.List) o1).size();
                    o7 = api.java.lang.Integer.valueOf(i7);
                    ((api.java.util.List) o2).add(o7);
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.List) o3).add(o4);
                case 15:
                    o4 = ((api.u5.MinimalEncoder$b) o5).q();
                    api.u5.MinimalEncoder$e.c(o4, o1);
                    i4 = i6;
                case 16:
                    o5 = api.u5.MinimalEncoder$b.d(o5);
                    block = 7; continue;
                case 17:
                    i4 = api.u5.MinimalEncoder$c.i(o0);
                    i5 = 5;
                    if (i4 != i5) { block = 19; continue; }
                case 18:
                    i4 = 236;
                    o4 = api.u5.MinimalEncoder$b.h(i4);
                    api.u5.MinimalEncoder$e.c(o4, o1);
                    block = 21; continue;
                case 19:
                    i4 = api.u5.MinimalEncoder$c.i(o0);
                    i5 = 6;
                    if (i4 != i5) { block = 21; continue; }
                case 20:
                    i4 = 237;
                    o4 = api.u5.MinimalEncoder$b.h(i4);
                    api.u5.MinimalEncoder$e.c(o4, o1);
                case 21:
                    i0 = ((api.r5.MinimalECIInput) o0).f();
                    if (i0 <= 0) { block = 23; continue; }
                case 22:
                    i0 = 232;
                    o0 = api.u5.MinimalEncoder$b.h(i0);
                    api.u5.MinimalEncoder$e.c(o0, o1);
                case 23:
                    i0 = i6;
                case 24:
                    i4 = ((api.java.util.List) o2).size();
                    if (i0 >= i4) { block = 26; continue; }
                case 25:
                    i4 = ((api.java.util.List) o1).size();
                    o5 = ((api.java.util.List) o2).get(i0);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    i4 = i4 - i5;
                    o5 = ((api.java.util.List) o3).get(i0);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    api.u5.MinimalEncoder$e.a(o1, i4, i5);
                    i0 = i0 + 1;
                    block = 24; continue;
                case 26:
                    i0 = ((api.java.util.List) o1).size();
                    iA1 = ((api.u5.MinimalEncoder$b) arg1).r(i0);
                    i0 = ((api.java.util.List) o1).size();
                    if (i0 >= iA1) { block = 28; continue; }
                case 27:
                    i0 = -127;
                    o0 = api.java.lang.Byte.valueOf(i0);
                    ((api.java.util.List) o1).add(o0);
                case 28:
                    i0 = ((api.java.util.List) o1).size();
                    if (i0 >= iA1) { block = 30; continue; }
                case 29:
                    i0 = ((api.java.util.List) o1).size();
                    i0 = i0 + 1;
                    i0 = api.u5.MinimalEncoder$e.d(i0);
                    i0 = (byte) i0;
                    o0 = api.java.lang.Byte.valueOf(i0);
                    ((api.java.util.List) o1).add(o0);
                    block = 28; continue;
                case 30:
                    iA1 = ((api.java.util.List) o1).size();
                    arg1 = new byte[iA1];
                    ((api.u5.MinimalEncoder$e) self).a = arg1;
                case 31:
                    arg1 = ((api.u5.MinimalEncoder$e) self).a;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i6 >= i0) { block = 33; continue; }
                case 32:
                    o0 = ((api.java.util.List) o1).get(i6);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Byte.class);
                    i0 = ((api.java.lang.Byte) o0).byteValue();
                    ((byte[]) arg1)[i6] = (byte) i0;
                    i6 = i6 + 1;
                    block = 31; continue;
                case 33:
                    return;
            }
        }
    }

    /** a(Ljava/util/List;II)V */
    public static void a(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg3) { block = 6; continue; }
                case 2:
                    i1 = arg2 + i0;
                    o2 = ((api.java.util.List) arg1).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Byte.class);
                    i2 = ((api.java.lang.Byte) o2).byteValue();
                    i3 = 255;
                    i2 = i2 & i3;
                    i4 = i1 + 1;
                    i4 = i4 * 149;
                    i4 = i4 % i3;
                    i4 = i4 + 1;
                    i2 = i2 + i4;
                    if (i2 > i3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = i2 + -256;
                case 5:
                    i2 = (byte) i2;
                    o2 = api.java.lang.Byte.valueOf(i2);
                    ((api.java.util.List) arg1).set(i1, o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** c([BLjava/util/List;)I */
    public static int c(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    i1 = ((byte[]) arg1)[i0];
                    o1 = api.java.lang.Byte.valueOf(i1);
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.List) arg2).add(i2, o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    return iA0;
            }
        }
    }

    /** d(I)I */
    public static int d(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 * 149;
                    arg1 = arg1 % 253;
                    i0 = arg1 + 130;
                    i1 = 254;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = arg1 + -124;
                case 3:
                    return i0;
            }
        }
    }

    /** b()[B */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.u5.MinimalEncoder$e) self).a;
        return o0;
    }
}
