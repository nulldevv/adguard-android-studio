package lowered.v5;

/** Code128Writer.java (v5.d) */
public final class Code128Writer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.OneDimensionalCodeWriter) self).$init();
        return;
    }

    /** i(Ljava/lang/String;Ljava/util/Map;)I */
    public static int i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    if (i0 < i1) { block = 42; continue; }
                case 1:
                    i2 = 80;
                    if (i0 > i2) { block = 42; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    if (arg2 == null) { block = 19; continue; }
                case 3:
                    o4 = api.o5.EncodeHintType.FORCE_CODE_SET;
                    i5 = ((api.java.util.Map) arg2).containsKey(o4);
                    if (i5 == 0) { block = 19; continue; }
                case 4:
                    arg2 = ((api.java.util.Map) arg2).get(o4);
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.String) arg2).$hashCode();
                    i4 = ((api.java.lang.String) arg2).$hashCode();
                    switch (i4) {
                        case 65: block = 11; continue;
                        case 66: block = 9; continue;
                        case 67: block = 6; continue;
                    }
                case 5:
                    i1 = i3;
                    block = 14; continue;
                case 6:
                    o1 = "C";
                    i1 = ((api.java.lang.String) arg2).$equals(o1);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    i1 = 2;
                    block = 14; continue;
                case 9:
                    o4 = "B";
                    i4 = ((api.java.lang.String) arg2).$equals(o4);
                    if (i4 != 0) { block = 14; continue; }
                case 10:
                    block = 5; continue;
                case 11:
                    o1 = "A";
                    i1 = ((api.java.lang.String) arg2).$equals(o1);
                    if (i1 != 0) { block = 13; continue; }
                case 12:
                    block = 5; continue;
                case 13:
                    i1 = i2;
                case 14:
                    switch (i1) {
                        case 0: block = 18; continue;
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                    }
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported code set hint: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    i3 = 99;
                    block = 19; continue;
                case 17:
                    i3 = 100;
                    block = 19; continue;
                case 18:
                    i3 = 101;
                case 19:
                    if (i2 >= i0) { block = 41; continue; }
                case 20:
                    iA1 = ((api.java.lang.String) arg1).charAt(i2);
                    i1 = 127;
                    switch (iA1) {
                        case 241: block = 24; continue;
                        case 242: block = 24; continue;
                        case 243: block = 24; continue;
                        case 244: block = 24; continue;
                    }
                case 21:
                    if (iA1 > i1) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Bad character in input: ASCII value=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 24:
                    switch (i3) {
                        case 99: block = 33; continue;
                        case 100: block = 30; continue;
                        case 101: block = 26; continue;
                    }
                case 25:
                    block = 39; continue;
                case 26:
                    i4 = 95;
                    if (iA1 <= i4) { block = 39; continue; }
                case 27:
                    if (iA1 <= i1) { block = 29; continue; }
                case 28:
                    block = 39; continue;
                case 29:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Bad character in input for forced code set A: ASCII value=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 30:
                    i1 = 32;
                    if (iA1 <= i1) { block = 32; continue; }
                case 31:
                    block = 39; continue;
                case 32:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Bad character in input for forced code set B: ASCII value=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 33:
                    i4 = 48;
                    if (iA1 < i4) { block = 40; continue; }
                case 34:
                    i4 = 57;
                    if (iA1 <= i4) { block = 36; continue; }
                case 35:
                    if (iA1 <= i1) { block = 40; continue; }
                case 36:
                    i1 = 242;
                    if (iA1 == i1) { block = 40; continue; }
                case 37:
                    i1 = 243;
                    if (iA1 == i1) { block = 40; continue; }
                case 38:
                    i1 = 244;
                    if (iA1 == i1) { block = 40; continue; }
                case 39:
                    i2 = i2 + 1;
                    block = 19; continue;
                case 40:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Bad character in input for forced code set C: ASCII value=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(iA1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 41:
                    return i3;
                case 42:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Contents length should be between 1 and 80 characters, but got ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** j(Ljava/lang/CharSequence;II)I */
    public static int j(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.v5.Code128Writer.l(arg1, arg2);
                    o1 = api.v5.Code128Writer$b.ONE_DIGIT;
                    i2 = 101;
                    i3 = 100;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    if (arg3 != i2) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    return i3;
                case 4:
                    o4 = api.v5.Code128Writer$b.UNCODABLE;
                    if (o0 != o4) { block = 13; continue; }
                case 5:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 >= i0) { block = 12; continue; }
                case 6:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    arg2 = 32;
                    if (iA0 < arg2) { block = 11; continue; }
                case 7:
                    if (arg3 != i2) { block = 12; continue; }
                case 8:
                    arg2 = 96;
                    if (iA0 < arg2) { block = 11; continue; }
                case 9:
                    arg2 = 241;
                    if (iA0 < arg2) { block = 12; continue; }
                case 10:
                    arg2 = 244;
                    if (iA0 > arg2) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i3;
                case 13:
                    if (arg3 != i2) { block = 16; continue; }
                case 14:
                    o5 = api.v5.Code128Writer$b.FNC_1;
                    if (o0 != o5) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i2 = 99;
                    if (arg3 != i2) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    if (arg3 != i3) { block = 35; continue; }
                case 19:
                    oA2 = api.v5.Code128Writer$b.FNC_1;
                    if (o0 != oA2) { block = 21; continue; }
                case 20:
                    return i3;
                case 21:
                    i0 = arg2 + 2;
                    o0 = api.v5.Code128Writer.l(arg1, i0);
                    if (o0 == o4) { block = 34; continue; }
                case 22:
                    if (o0 != o1) { block = 24; continue; }
                case 23:
                    block = 34; continue;
                case 24:
                    if (o0 != oA2) { block = 28; continue; }
                case 25:
                    arg2 = arg2 + 3;
                    arg1 = api.v5.Code128Writer.l(arg1, arg2);
                    oA1 = api.v5.Code128Writer$b.TWO_DIGITS;
                    if (arg1 != oA1) { block = 27; continue; }
                case 26:
                    return i2;
                case 27:
                    return i3;
                case 28:
                    arg2 = arg2 + 4;
                case 29:
                    oA2 = api.v5.Code128Writer.l(arg1, arg2);
                    o0 = api.v5.Code128Writer$b.TWO_DIGITS;
                    if (oA2 != o0) { block = 31; continue; }
                case 30:
                    arg2 = arg2 + 2;
                    block = 29; continue;
                case 31:
                    arg1 = api.v5.Code128Writer$b.ONE_DIGIT;
                    if (oA2 != arg1) { block = 33; continue; }
                case 32:
                    return i3;
                case 33:
                    return i2;
                case 34:
                    return i3;
                case 35:
                    oA2 = api.v5.Code128Writer$b.FNC_1;
                    if (o0 != oA2) { block = 37; continue; }
                case 36:
                    arg2 = arg2 + 1;
                    o0 = api.v5.Code128Writer.l(arg1, arg2);
                case 37:
                    arg1 = api.v5.Code128Writer$b.TWO_DIGITS;
                    if (o0 != arg1) { block = 39; continue; }
                case 38:
                    return i2;
                case 39:
                    return i3;
            }
        }
    }

    /** k(Ljava/lang/String;I)[Z */
    public static Object k(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o7 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = i2;
                    i5 = i4;
                    i6 = i3;
                case 1:
                    if (i2 >= i0) { block = 32; continue; }
                case 2:
                    i7 = -1;
                    if (arg2 != i7) { block = 4; continue; }
                case 3:
                    i7 = api.v5.Code128Writer.j(arg1, i2, i5);
                    block = 5; continue;
                case 4:
                    i7 = arg2;
                case 5:
                    i8 = 100;
                    i9 = 101;
                    if (i7 != i5) { block = 21; continue; }
                case 6:
                    i7 = ((api.java.lang.String) arg1).charAt(i2);
                    switch (i7) {
                        case 241: block = 19; continue;
                        case 242: block = 18; continue;
                        case 243: block = 17; continue;
                        case 244: block = 15; continue;
                    }
                case 7:
                    if (i5 == i8) { block = 14; continue; }
                case 8:
                    if (i5 == i9) { block = 12; continue; }
                case 9:
                    i7 = i2 + 1;
                    if (i7 == i0) { block = 11; continue; }
                case 10:
                    i8 = i2 + 2;
                    o2 = ((api.java.lang.String) arg1).substring(i2, i8);
                    i8 = api.java.lang.Integer.parseInt(o2);
                    i2 = i7;
                    block = 20; continue;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "Bad number of characters for digit only encoding.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 12:
                    i7 = ((api.java.lang.String) arg1).charAt(i2);
                    i8 = i7 + -32;
                    if (i8 >= 0) { block = 20; continue; }
                case 13:
                    i8 = i7 + 64;
                    block = 20; continue;
                case 14:
                    i7 = ((api.java.lang.String) arg1).charAt(i2);
                    i8 = i7 + -32;
                    block = 20; continue;
                case 15:
                    if (i5 != i9) { block = 20; continue; }
                case 16:
                    i8 = i9;
                    block = 20; continue;
                case 17:
                    i8 = 96;
                    block = 20; continue;
                case 18:
                    i8 = 97;
                    block = 20; continue;
                case 19:
                    i8 = 102;
                case 20:
                    i2 = i2 + i3;
                    block = 30; continue;
                case 21:
                    if (i5 != 0) { block = 28; continue; }
                case 22:
                    if (i7 == i8) { block = 27; continue; }
                case 23:
                    if (i7 == i9) { block = 26; continue; }
                case 24:
                    i5 = 105;
                case 25:
                    i8 = i5;
                    block = 29; continue;
                case 26:
                    i5 = 103;
                    block = 25; continue;
                case 27:
                    i5 = 104;
                    block = 25; continue;
                case 28:
                    i8 = i7;
                case 29:
                    i5 = i7;
                case 30:
                    o7 = api.v5.Code128Reader.a;
                    o7 = ((Object[]) o7)[i8];
                    ((api.java.util.Collection) o1).add(o7);
                    i8 = i8 * i6;
                    i4 = i4 + i8;
                    if (i2 == 0) { block = 1; continue; }
                case 31:
                    i6 = i6 + 1;
                    block = 1; continue;
                case 32:
                    arg1 = api.v5.Code128Writer.m(o1, i4);
                    return arg1;
            }
        }
    }

    /** l(Ljava/lang/CharSequence;I)Lv5/d$b; */
    public static Object l(Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 < i0) { block = 2; continue; }
                case 1:
                    arg1 = api.v5.Code128Writer$b.UNCODABLE;
                    return arg1;
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    i2 = 241;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    arg1 = api.v5.Code128Writer$b.FNC_1;
                    return arg1;
                case 4:
                    i2 = 48;
                    if (i1 < i2) { block = 14; continue; }
                case 5:
                    i3 = 57;
                    if (i1 <= i3) { block = 7; continue; }
                case 6:
                    block = 14; continue;
                case 7:
                    arg2 = arg2 + 1;
                    if (arg2 < i0) { block = 9; continue; }
                case 8:
                    arg1 = api.v5.Code128Writer$b.ONE_DIGIT;
                    return arg1;
                case 9:
                    iA0 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    if (iA0 < i2) { block = 13; continue; }
                case 10:
                    if (iA0 <= i3) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = api.v5.Code128Writer$b.TWO_DIGITS;
                    return arg1;
                case 13:
                    arg1 = api.v5.Code128Writer$b.ONE_DIGIT;
                    return arg1;
                case 14:
                    arg1 = api.v5.Code128Writer$b.UNCODABLE;
                    return arg1;
            }
        }
    }

    /** m(Ljava/util/Collection;I)[Z */
    public static Object m(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 % 103;
                    o0 = api.v5.Code128Reader.a;
                    oA1 = ((Object[]) o0)[arg2];
                    ((api.java.util.Collection) arg1).add(oA1);
                    arg2 = 106;
                    oA1 = ((Object[]) o0)[arg2];
                    ((api.java.util.Collection) arg1).add(oA1);
                    oA1 = ((api.java.util.Collection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) oA1).next();
                    o2 = bridge.Runtime.cast(o2, int[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = i0;
                case 3:
                    if (i4 >= i3) { block = 1; continue; }
                case 4:
                    i5 = ((int[]) o2)[i4];
                    i1 = i1 + i5;
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    oA1 = new boolean[i1];
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, int[].class);
                    i2 = 1;
                    i1 = api.v5.OneDimensionalCodeWriter.b(oA1, i0, o1, i2);
                    i0 = i0 + i1;
                    block = 6; continue;
                case 8:
                    return oA1;
            }
        }
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.v5.Code128Writer) self).e(arg1, o0);
        return arg1;
    }

    /** e(Ljava/lang/String;Ljava/util/Map;)[Z */
    public static Object e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.v5.Code128Writer.i(arg1, arg2);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    o1 = api.o5.EncodeHintType.CODE128_COMPACT;
                    i2 = ((api.java.util.Map) arg2).containsKey(o1);
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    arg2 = ((api.java.util.Map) arg2).get(o1);
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    iA2 = api.java.lang.Boolean.parseBoolean(arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.v5.Code128Writer$c.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.v5.Code128Writer$c) arg2).$init(o0);
                    arg1 = api.v5.Code128Writer$c.a(arg2, arg1);
                    block = 5; continue;
                case 4:
                    arg1 = api.v5.Code128Writer.k(arg1, i0);
                case 5:
                    return arg1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o5.BarcodeFormat.CODE_128;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
