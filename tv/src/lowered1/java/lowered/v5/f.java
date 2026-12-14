package lowered.v5;

/** v5.f */
public final class f {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.o) self).$init();
        return;
    }

    /** i(I[I)V */
    public static void i(int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 9;
                    if (i0 >= i1) { block = 6; continue; }
                case 2:
                    i1 = 8 - i0;
                    i2 = 1;
                    i1 = i2 << i1;
                    i1 = i1 & arg1;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 2;
                case 5:
                    ((int[]) arg2)[i0] = i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 35; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    if (i3 == 0) { block = 33; continue; }
                case 3:
                    i4 = 32;
                    if (i3 == i4) { block = 32; continue; }
                case 4:
                    i5 = 64;
                    if (i3 == i5) { block = 31; continue; }
                case 5:
                    i5 = 96;
                    if (i3 == i5) { block = 30; continue; }
                case 6:
                    i5 = 45;
                    if (i3 == i5) { block = 32; continue; }
                case 7:
                    i5 = 46;
                    if (i3 == i5) { block = 32; continue; }
                case 8:
                    i5 = 26;
                    if (i3 > i5) { block = 10; continue; }
                case 9:
                    i4 = 36;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    i3 = i3 + 64;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 10:
                    i5 = 37;
                    if (i3 >= i4) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + 38;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 12:
                    i4 = 44;
                    i6 = 47;
                    if (i3 <= i4) { block = 29; continue; }
                case 13:
                    if (i3 == i6) { block = 29; continue; }
                case 14:
                    i4 = 58;
                    if (i3 != i4) { block = 16; continue; }
                case 15:
                    block = 29; continue;
                case 16:
                    i4 = 57;
                    if (i3 > i4) { block = 18; continue; }
                case 17:
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 18:
                    i4 = 63;
                    if (i3 > i4) { block = 20; continue; }
                case 19:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + 11;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 20:
                    i4 = 90;
                    if (i3 > i4) { block = 22; continue; }
                case 21:
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 22:
                    i4 = 95;
                    if (i3 > i4) { block = 24; continue; }
                case 23:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + -16;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 24:
                    i4 = 122;
                    if (i3 > i4) { block = 26; continue; }
                case 25:
                    i4 = 43;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    i3 = i3 + -32;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 26:
                    i4 = 127;
                    if (i3 > i4) { block = 28; continue; }
                case 27:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + -43;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 28:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Requested content contains a non-encodable character: \'";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    iA0 = ((api.java.lang.String) arg1).charAt(i2);
                    ((api.java.lang.StringBuilder) o1).append$2(iA0);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 29:
                    ((api.java.lang.StringBuilder) o1).append$2(i6);
                    i3 = i3 + 32;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 30:
                    o3 = "%W";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    block = 34; continue;
                case 31:
                    o3 = "%V";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    block = 34; continue;
                case 32:
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 34; continue;
                case 33:
                    o3 = "%U";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                case 34:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 35:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = "Requested contents should be less than 80 digits long, but got ";
                    i2 = 80;
                    if (i0 > i2) { block = 12; continue; }
                case 1:
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 2:
                    o5 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";
                    if (i4 >= i0) { block = 8; continue; }
                case 3:
                    i6 = ((api.java.lang.String) arg1).charAt(i4);
                    i6 = ((api.java.lang.String) o5).indexOf(i6);
                    if (i6 >= 0) { block = 7; continue; }
                case 4:
                    arg1 = api.v5.f.j(arg1);
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 > i2) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = " (extended full ASCII mode)";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 8:
                    i1 = 9;
                    o1 = new int[i1];
                    i2 = i0 * 13;
                    i2 = i2 + 25;
                    o2 = new boolean[i2];
                    i4 = 148;
                    api.v5.f.i(i4, o1);
                    i6 = 1;
                    i7 = api.v5.o.b(o2, i3, o1, i6);
                    o8 = new int[] {i6};
                    i9 = api.v5.o.b(o2, i7, o8, i3);
                    i7 = i7 + i9;
                    i9 = i3;
                case 9:
                    if (i9 >= i0) { block = 11; continue; }
                case 10:
                    i10 = ((api.java.lang.String) arg1).charAt(i9);
                    i10 = ((api.java.lang.String) o5).indexOf(i10);
                    o11 = api.v5.e.e;
                    i10 = ((int[]) o11)[i10];
                    api.v5.f.i(i10, o1);
                    i10 = api.v5.o.b(o2, i7, o1, i6);
                    i7 = i7 + i10;
                    i10 = api.v5.o.b(o2, i7, o8, i3);
                    i7 = i7 + i10;
                    i9 = i9 + 1;
                    block = 9; continue;
                case 11:
                    api.v5.f.i(i4, o1);
                    api.v5.o.b(o2, i7, o1, i6);
                    return o2;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o5.a.CODE_39;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
