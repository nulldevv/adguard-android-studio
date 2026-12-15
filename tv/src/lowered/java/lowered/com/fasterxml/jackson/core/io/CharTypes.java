package lowered.com.fasterxml.jackson.core.io;

/** CharTypes.java (com.fasterxml.jackson.core.io.CharTypes) */
public final class CharTypes {
    /** [B */
    public static byte[] HB;
    /** [C */
    public static char[] HC;
    /** [I */
    public static int[] sHexValues;
    /** [I */
    public static int[] sInputCodes;
    /** [I */
    public static int[] sInputCodesComment;
    /** [I */
    public static int[] sInputCodesJsNames;
    /** [I */
    public static int[] sInputCodesUTF8;
    /** [I */
    public static int[] sInputCodesUtf8JsNames;
    /** [I */
    public static int[] sInputCodesWS;
    /** [I */
    public static int[] sOutputEscapes128;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "0123456789ABCDEF";
                    o0 = ((api.java.lang.String) o0).toCharArray();
                    api.com.fasterxml.jackson.core.io.CharTypes.HC = o0;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = new byte[i0];
                    api.com.fasterxml.jackson.core.io.CharTypes.HB = o1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = api.com.fasterxml.jackson.core.io.CharTypes.HB;
                    o4 = api.com.fasterxml.jackson.core.io.CharTypes.HC;
                    i4 = ((char[]) o4)[i2];
                    i4 = (byte) i4;
                    ((byte[]) o3)[i2] = (byte) i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    i0 = 256;
                    o2 = new int[i0];
                    i3 = i1;
                case 4:
                    i4 = 32;
                    i5 = -1;
                    if (i3 >= i4) { block = 6; continue; }
                case 5:
                    ((int[]) o2)[i3] = i5;
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    i3 = 34;
                    i6 = 1;
                    ((int[]) o2)[i3] = i6;
                    i7 = 92;
                    ((int[]) o2)[i7] = i6;
                    api.com.fasterxml.jackson.core.io.CharTypes.sInputCodes = o2;
                    i8 = java.lang.reflect.Array.getLength(o2);
                    o9 = new int[i8];
                    api.java.lang.System.arraycopy(o2, i1, o9, i1, i8);
                    i2 = 128;
                    i8 = i2;
                case 7:
                    if (i8 >= i0) { block = 16; continue; }
                case 8:
                    i10 = i8 & 224;
                    i11 = 192;
                    if (i10 != i11) { block = 10; continue; }
                case 9:
                    i10 = 2;
                    block = 15; continue;
                case 10:
                    i10 = i8 & 240;
                    i11 = 224;
                    if (i10 != i11) { block = 12; continue; }
                case 11:
                    i10 = 3;
                    block = 15; continue;
                case 12:
                    i10 = i8 & 248;
                    i11 = 240;
                    if (i10 != i11) { block = 14; continue; }
                case 13:
                    i10 = 4;
                    block = 15; continue;
                case 14:
                    i10 = i5;
                case 15:
                    ((int[]) o9)[i8] = i10;
                    i8 = i8 + 1;
                    block = 7; continue;
                case 16:
                    api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesUTF8 = o9;
                    o8 = new int[i0];
                    api.java.util.Arrays.fill$2(o8, i5);
                    i9 = 33;
                case 17:
                    if (i9 >= i0) { block = 21; continue; }
                case 18:
                    i10 = (char) i9;
                    i10 = api.java.lang.Character.isJavaIdentifierPart(i10);
                    if (i10 == 0) { block = 20; continue; }
                case 19:
                    ((int[]) o8)[i9] = i1;
                case 20:
                    i9 = i9 + 1;
                    block = 17; continue;
                case 21:
                    i9 = 64;
                    ((int[]) o8)[i9] = i1;
                    i9 = 35;
                    ((int[]) o8)[i9] = i1;
                    i10 = 42;
                    ((int[]) o8)[i10] = i1;
                    i11 = 45;
                    ((int[]) o8)[i11] = i1;
                    i11 = 43;
                    ((int[]) o8)[i11] = i1;
                    api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesJsNames = o8;
                    o11 = new int[i0];
                    api.java.lang.System.arraycopy(o8, i1, o11, i1, i0);
                    api.java.util.Arrays.fill$2(o11, i2, i2, i1);
                    api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesUtf8JsNames = o11;
                    o8 = new int[i0];
                    o11 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesUTF8;
                    api.java.lang.System.arraycopy(o11, i2, o8, i2, i2);
                    api.java.util.Arrays.fill$2(o8, i1, i4, i5);
                    i12 = 9;
                    ((int[]) o8)[i12] = i1;
                    i13 = 10;
                    ((int[]) o8)[i13] = i13;
                    i14 = 13;
                    ((int[]) o8)[i14] = i14;
                    ((int[]) o8)[i10] = i10;
                    api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesComment = o8;
                    o8 = new int[i0];
                    api.java.lang.System.arraycopy(o11, i2, o8, i2, i2);
                    api.java.util.Arrays.fill$2(o8, i1, i4, i5);
                    ((int[]) o8)[i4] = i6;
                    ((int[]) o8)[i12] = i6;
                    ((int[]) o8)[i13] = i13;
                    ((int[]) o8)[i14] = i14;
                    i6 = 47;
                    ((int[]) o8)[i6] = i6;
                    ((int[]) o8)[i9] = i9;
                    api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesWS = o8;
                    o2 = new int[i2];
                    i6 = i1;
                case 22:
                    if (i6 >= i4) { block = 24; continue; }
                case 23:
                    ((int[]) o2)[i6] = i5;
                    i6 = i6 + 1;
                    block = 22; continue;
                case 24:
                    ((int[]) o2)[i3] = i3;
                    ((int[]) o2)[i7] = i7;
                    i3 = 8;
                    i4 = 98;
                    ((int[]) o2)[i3] = i4;
                    i3 = 116;
                    ((int[]) o2)[i12] = i3;
                    i3 = 12;
                    i4 = 102;
                    ((int[]) o2)[i3] = i4;
                    i3 = 110;
                    ((int[]) o2)[i13] = i3;
                    i3 = 114;
                    ((int[]) o2)[i14] = i3;
                    api.com.fasterxml.jackson.core.io.CharTypes.sOutputEscapes128 = o2;
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.core.io.CharTypes.sHexValues = o0;
                    api.java.util.Arrays.fill$2(o0, i5);
                    i0 = i1;
                case 25:
                    if (i0 >= i13) { block = 27; continue; }
                case 26:
                    o2 = api.com.fasterxml.jackson.core.io.CharTypes.sHexValues;
                    i3 = i0 + 48;
                    ((int[]) o2)[i3] = i0;
                    i0 = i0 + 1;
                    block = 25; continue;
                case 27:
                    i0 = 6;
                    if (i1 >= i0) { block = 29; continue; }
                case 28:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.sHexValues;
                    i2 = i1 + 97;
                    i3 = i1 + 10;
                    ((int[]) o0)[i2] = i3;
                    i2 = i1 + 65;
                    ((int[]) o0)[i2] = i3;
                    i1 = i1 + 1;
                    block = 27; continue;
                case 29:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** appendQuoted(Ljava/lang/StringBuilder;Ljava/lang/String;)V */
    public static void appendQuoted(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes.sOutputEscapes128;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.java.lang.String) arg2).length();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 10; continue; }
                case 2:
                    i4 = ((api.java.lang.String) arg2).charAt(i3);
                    if (i4 >= i1) { block = 8; continue; }
                case 3:
                    i5 = ((int[]) o0)[i4];
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i5 = 92;
                    ((api.java.lang.StringBuilder) arg1).append$2(i5);
                    i5 = ((int[]) o0)[i4];
                    if (i5 >= 0) { block = 7; continue; }
                case 6:
                    i5 = 117;
                    ((api.java.lang.StringBuilder) arg1).append$2(i5);
                    i5 = 48;
                    ((api.java.lang.StringBuilder) arg1).append$2(i5);
                    ((api.java.lang.StringBuilder) arg1).append$2(i5);
                    o5 = api.com.fasterxml.jackson.core.io.CharTypes.HC;
                    i6 = i4 >> 4;
                    i6 = ((char[]) o5)[i6];
                    ((api.java.lang.StringBuilder) arg1).append$2(i6);
                    i4 = i4 & 15;
                    i4 = ((char[]) o5)[i4];
                    ((api.java.lang.StringBuilder) arg1).append$2(i4);
                    block = 9; continue;
                case 7:
                    i4 = (char) i5;
                    ((api.java.lang.StringBuilder) arg1).append$2(i4);
                    block = 9; continue;
                case 8:
                    ((api.java.lang.StringBuilder) arg1).append$2(i4);
                case 9:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** charToHex(I)I */
    public static int charToHex(int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sHexValues;
        arg1 = arg1 & 255;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** copyHexBytes()[B */
    public static Object copyHexBytes() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.HB;
        o0 = ((api.arrays.byte$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, byte[].class);
        return o0;
    }

    /** copyHexChars()[C */
    public static Object copyHexChars() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.HC;
        o0 = ((api.arrays.char$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, char[].class);
        return o0;
    }

    /** get7BitOutputEscapes()[I */
    public static Object get7BitOutputEscapes() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sOutputEscapes128;
        return o0;
    }

    /** get7BitOutputEscapes(I)[I */
    public static Object get7BitOutputEscapes$2(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 34;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA0 = api.com.fasterxml.jackson.core.io.CharTypes.sOutputEscapes128;
                    return oA0;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.io.CharTypes$AltEscapes.instance;
                    oA0 = ((api.com.fasterxml.jackson.core.io.CharTypes$AltEscapes) o0).escapesFor(arg1);
                    return oA0;
            }
        }
    }

    /** getInputCodeComment()[I */
    public static Object getInputCodeComment() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesComment;
        return o0;
    }

    /** getInputCodeLatin1()[I */
    public static Object getInputCodeLatin1() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodes;
        return o0;
    }

    /** getInputCodeLatin1JsNames()[I */
    public static Object getInputCodeLatin1JsNames() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesJsNames;
        return o0;
    }

    /** getInputCodeUtf8()[I */
    public static Object getInputCodeUtf8() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesUTF8;
        return o0;
    }

    /** getInputCodeUtf8JsNames()[I */
    public static Object getInputCodeUtf8JsNames() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesUtf8JsNames;
        return o0;
    }

    /** getInputCodeWS()[I */
    public static Object getInputCodeWS() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.io.CharTypes.sInputCodesWS;
        return o0;
    }
}
