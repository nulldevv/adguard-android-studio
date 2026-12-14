package lowered.v5;

/** v5.h */
public final class h {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.o) self).$init();
        return;
    }

    /** i([ZII)I */
    public static int i(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 9;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    i2 = 8 - i1;
                    i3 = 1;
                    i2 = i3 << i2;
                    i2 = i2 & arg3;
                    i4 = arg2 + i1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i3 = i0;
                case 5:
                    ((byte[]) arg1)[i4] = (byte) i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return i2;
            }
        }
    }

    /** j(Ljava/lang/String;I)I */
    public static int j(Object arg1, int arg2) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = i1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o4 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";
                    i5 = ((api.java.lang.String) arg1).charAt(i0);
                    i4 = ((api.java.lang.String) o4).indexOf(i5);
                    i4 = i4 * i3;
                    i2 = i2 + i4;
                    i3 = i3 + i1;
                    if (i3 <= arg2) { block = 4; continue; }
                case 3:
                    i3 = i1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    i2 = i2 % 47;
                    return i2;
            }
        }
    }

    /** k(Ljava/lang/String;)Ljava/lang/String; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = i0 * 2;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 36; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i2);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    o3 = "bU";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    block = 35; continue;
                case 4:
                    i4 = 26;
                    if (i3 > i4) { block = 6; continue; }
                case 5:
                    i4 = 97;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    i3 = i3 + 64;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 6:
                    i4 = 31;
                    i5 = 98;
                    if (i3 > i4) { block = 8; continue; }
                case 7:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + 38;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 8:
                    i4 = 32;
                    if (i3 == i4) { block = 34; continue; }
                case 9:
                    i4 = 36;
                    if (i3 == i4) { block = 34; continue; }
                case 10:
                    i4 = 37;
                    if (i3 == i4) { block = 34; continue; }
                case 11:
                    i4 = 43;
                    if (i3 != i4) { block = 13; continue; }
                case 12:
                    block = 34; continue;
                case 13:
                    i4 = 44;
                    if (i3 > i4) { block = 15; continue; }
                case 14:
                    i4 = 99;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    i3 = i3 + 32;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 15:
                    i4 = 57;
                    if (i3 > i4) { block = 17; continue; }
                case 16:
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 17:
                    i4 = 58;
                    if (i3 != i4) { block = 19; continue; }
                case 18:
                    o3 = "cZ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    block = 35; continue;
                case 19:
                    i4 = 63;
                    if (i3 > i4) { block = 21; continue; }
                case 20:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + 11;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 21:
                    i4 = 64;
                    if (i3 != i4) { block = 23; continue; }
                case 22:
                    o3 = "bV";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    block = 35; continue;
                case 23:
                    i4 = 90;
                    if (i3 > i4) { block = 25; continue; }
                case 24:
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 25:
                    i4 = 95;
                    if (i3 > i4) { block = 27; continue; }
                case 26:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + -16;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 27:
                    i4 = 96;
                    if (i3 != i4) { block = 29; continue; }
                case 28:
                    o3 = "bW";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    block = 35; continue;
                case 29:
                    i4 = 122;
                    if (i3 > i4) { block = 31; continue; }
                case 30:
                    i4 = 100;
                    ((api.java.lang.StringBuilder) o1).append$2(i4);
                    i3 = i3 + -32;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 31:
                    i4 = 127;
                    if (i3 > i4) { block = 33; continue; }
                case 32:
                    ((api.java.lang.StringBuilder) o1).append$2(i5);
                    i3 = i3 + -43;
                    i3 = (char) i3;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    block = 35; continue;
                case 33:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Requested content contains a non-encodable character: \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    o1 = "\'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 34:
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                case 35:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 36:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.v5.h.k(arg1);
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 80;
                    if (i0 > i1) { block = 5; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 + 4;
                    i1 = i1 * 9;
                    i2 = 1;
                    i1 = i1 + i2;
                    o1 = new boolean[i1];
                    i3 = api.v5.g.e;
                    i4 = 0;
                    o4 = null;
                    i3 = api.v5.h.i(o1, i4, i3);
                case 2:
                    o5 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";
                    if (i4 >= i0) { block = 4; continue; }
                case 3:
                    i6 = ((api.java.lang.String) arg1).charAt(i4);
                    i5 = ((api.java.lang.String) o5).indexOf(i6);
                    o6 = api.v5.g.d;
                    i5 = ((int[]) o6)[i5];
                    i5 = api.v5.h.i(o1, i3, i5);
                    i3 = i3 + i5;
                    i4 = i4 + 1;
                    block = 2; continue;
                case 4:
                    i0 = 20;
                    i0 = api.v5.h.j(arg1, i0);
                    o4 = api.v5.g.d;
                    i6 = ((int[]) o4)[i0];
                    i6 = api.v5.h.i(o1, i3, i6);
                    i3 = i3 + i6;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(arg1);
                    iA1 = ((api.java.lang.String) o5).charAt(i0);
                    ((api.java.lang.StringBuilder) o6).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o6).$toString();
                    i0 = 15;
                    iA1 = api.v5.h.j(arg1, i0);
                    iA1 = ((int[]) o4)[iA1];
                    iA1 = api.v5.h.i(o1, i3, iA1);
                    i3 = i3 + iA1;
                    iA1 = api.v5.g.e;
                    iA1 = api.v5.h.i(o1, i3, iA1);
                    i3 = i3 + iA1;
                    ((byte[]) o1)[i3] = (byte) i2;
                    return o1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Requested contents should be less than 80 digits long after converting to extended encoding, but got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o5.a.CODE_93;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
