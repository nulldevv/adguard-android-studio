package lowered.com.fasterxml.jackson.core;

/** Base64Variant.java (com.fasterxml.jackson.core.Base64Variant) */
public final class Base64Variant {
    public static final int BASE64_VALUE_INVALID = -1;
    public static final int BASE64_VALUE_PADDING = -2;
    public static final int INT_SPACE = 32;
    public static final char PADDING_CHAR_NONE = 0;
    public static final long serialVersionUID = 1L;
    /** [I */
    public transient int[] _asciiToBase64;
    /** [B */
    public transient byte[] _base64ToAsciiB;
    /** [C */
    public transient char[] _base64ToAsciiC;
    public int _maxLineLength;
    public String _name;
    public char _paddingChar;
    /** Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public Object _paddingReadBehaviour;
    public boolean _writePadding;

    /** <init>(Lcom/fasterxml/jackson/core/Base64Variant;Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        o2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._name;
        i3 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._writePadding;
        i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._paddingChar;
        i6 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._maxLineLength;
        o0 = self;
        o1 = arg1;
        o5 = arg2;
        ((api.com.fasterxml.jackson.core.Base64Variant) o0).$init(o1, o2, i3, i4, o5, i6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/lang/String;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i3 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._writePadding;
        i4 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._paddingChar;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i5 = arg3;
        ((api.com.fasterxml.jackson.core.Base64Variant) o0).$init(o1, o2, i3, i4, i5);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/lang/String;ZCI)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        o5 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._paddingReadBehaviour;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i6 = arg5;
        ((api.com.fasterxml.jackson.core.Base64Variant) o0).$init(o1, o2, i3, i4, o5, i6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/lang/String;ZCLcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour;I)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 128;
        o0 = new int[i0];
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64 = o0;
        i1 = 64;
        o2 = new char[i1];
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC = o2;
        o1 = new byte[i1];
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB = o1;
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._name = arg2;
        arg2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._base64ToAsciiB;
        i3 = java.lang.reflect.Array.getLength(arg2);
        i4 = 0;
        o4 = null;
        api.java.lang.System.arraycopy(arg2, i4, o1, i4, i3);
        arg2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._base64ToAsciiC;
        i1 = java.lang.reflect.Array.getLength(arg2);
        api.java.lang.System.arraycopy(arg2, i4, o2, i4, i1);
        arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._asciiToBase64;
        iA2 = java.lang.reflect.Array.getLength(arg1);
        api.java.lang.System.arraycopy(arg1, i4, o0, i4, iA2);
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._writePadding = arg3;
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar = arg4;
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength = arg6;
        ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour = arg5;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;ZCI)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 128;
                    o0 = new int[i0];
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64 = o0;
                    i1 = 64;
                    o2 = new char[i1];
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC = o2;
                    o3 = new byte[i1];
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB = o3;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._name = arg1;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._writePadding = arg3;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar = arg4;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength = arg5;
                    iA1 = ((api.java.lang.String) arg2).length();
                    if (iA1 != i1) { block = 10; continue; }
                case 1:
                    arg5 = 0;
                    oA5 = null;
                    ((api.java.lang.String) arg2).getChars(arg5, iA1, o2, arg5);
                    iA2 = -1;
                    api.java.util.Arrays.fill$2(o0, iA2);
                case 2:
                    if (arg5 >= iA1) { block = 4; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    iA2 = ((char[]) arg2)[arg5];
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB;
                    i1 = (byte) iA2;
                    ((byte[]) o0)[arg5] = (byte) i1;
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64;
                    ((int[]) o0)[iA2] = arg5;
                    arg5 = arg5 + 1;
                    block = 2; continue;
                case 4:
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64;
                    iA2 = -2;
                    ((int[]) arg1)[arg4] = iA2;
                case 6:
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_REQUIRED;
                    block = 9; continue;
                case 8:
                    arg1 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_FORBIDDEN;
                case 9:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour = arg1;
                    return;
                case 10:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    oA4 = "Base64Alphabet length must be exactly 64 (was ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append(iA1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** _reportBase64EOF()V */
    public static void _reportBase64EOF(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self).missingPaddingMessage();
        ((api.java.lang.IllegalArgumentException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** _reportBase64UnexpectedPadding()V */
    public static void _reportBase64UnexpectedPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self).unexpectedPaddingMessage();
        ((api.java.lang.IllegalArgumentException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** _reportInvalidBase64(CILjava/lang/String;)V */
    public static void _reportInvalidBase64(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Illegal white space character (code 0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ") as character #";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    arg2 = arg2 + 1;
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA1 = " of 4-char base64 unit: can only used between units";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 9; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).usesPaddingChar(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "Unexpected padding character (\'";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getPaddingChar();
                    ((api.java.lang.StringBuilder) oA1).append$2(i0);
                    o0 = "\') as character #";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    arg2 = arg2 + 1;
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    oA2 = " of 4-char base64 unit: padding only legal as 3rd or 4th character";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    block = 9; continue;
                case 4:
                    arg2 = api.java.lang.Character.isDefined(arg1);
                    o0 = ") in base64 content";
                    if (arg2 == 0) { block = 8; continue; }
                case 5:
                    arg2 = api.java.lang.Character.isISOControl(arg1);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "Illegal character \'";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append$2(arg1);
                    o1 = "\' (code 0x";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    oA1 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 9; continue;
                case 8:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "Illegal character (code 0x";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    oA1 = api.java.lang.Integer.toHexString(arg1);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 9:
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ": ";
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                case 11:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** acceptsPaddingOnRead()Z */
    public static int acceptsPaddingOnRead(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
                    o1 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_FORBIDDEN;
                    if (o0 == o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** decode(Ljava/lang/String;Lcom/fasterxml/jackson/core/util/ByteArrayBuilder;)V */
    public static void decode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 < i0) { block = 3; continue; }
                case 2:
                    block = 27; continue;
                case 3:
                    i3 = i2 + 1;
                    i4 = ((api.java.lang.String) arg1).charAt(i2);
                    i5 = 32;
                    if (i4 <= i5) { block = 36; continue; }
                case 4:
                    i5 = ((api.com.fasterxml.jackson.core.Base64Variant) self).decodeBase64Char(i4);
                    i6 = 0;
                    o6 = null;
                    if (i5 >= 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportInvalidBase64(i4, i1, o6);
                case 6:
                    if (i3 < i0) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportBase64EOF();
                case 8:
                    i4 = i2 + 2;
                    i3 = ((api.java.lang.String) arg1).charAt(i3);
                    i7 = ((api.com.fasterxml.jackson.core.Base64Variant) self).decodeBase64Char(i3);
                    if (i7 >= 0) { block = 10; continue; }
                case 9:
                    i8 = 1;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportInvalidBase64(i3, i8, o6);
                case 10:
                    i3 = i5 << 6;
                    i3 = i3 | i7;
                    if (i4 < i0) { block = 14; continue; }
                case 11:
                    i5 = ((api.com.fasterxml.jackson.core.Base64Variant) self).requiresPaddingOnRead();
                    if (i5 != 0) { block = 13; continue; }
                case 12:
                    iA1 = i3 >> 4;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg2).append(iA1);
                    block = 27; continue;
                case 13:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportBase64EOF();
                case 14:
                    i5 = i2 + 3;
                    i4 = ((api.java.lang.String) arg1).charAt(i4);
                    i7 = ((api.com.fasterxml.jackson.core.Base64Variant) self).decodeBase64Char(i4);
                    i8 = -2;
                    i9 = 3;
                    i10 = 2;
                    if (i7 >= 0) { block = 24; continue; }
                case 15:
                    if (i7 == i8) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportInvalidBase64(i4, i10, o6);
                case 17:
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) self).acceptsPaddingOnRead();
                    if (i4 != 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportBase64UnexpectedPadding();
                case 19:
                    if (i5 < i0) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportBase64EOF();
                case 21:
                    i2 = i2 + 4;
                    i4 = ((api.java.lang.String) arg1).charAt(i5);
                    i5 = ((api.com.fasterxml.jackson.core.Base64Variant) self).usesPaddingChar(i4);
                    if (i5 != 0) { block = 23; continue; }
                case 22:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "expected padding character \'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    i6 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getPaddingChar();
                    ((api.java.lang.StringBuilder) o5).append$2(i6);
                    o6 = "\'";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportInvalidBase64(i4, i9, o5);
                case 23:
                    i3 = i3 >> 4;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg2).append(i3);
                    block = 1; continue;
                case 24:
                    i3 = i3 << 6;
                    i3 = i3 | i7;
                    if (i5 < i0) { block = 29; continue; }
                case 25:
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) self).requiresPaddingOnRead();
                    if (i4 != 0) { block = 28; continue; }
                case 26:
                    iA1 = i3 >> 2;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg2).appendTwoBytes(iA1);
                case 27:
                    return;
                case 28:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportBase64EOF();
                case 29:
                    i2 = i2 + 4;
                    i4 = ((api.java.lang.String) arg1).charAt(i5);
                    i5 = ((api.com.fasterxml.jackson.core.Base64Variant) self).decodeBase64Char(i4);
                    if (i5 >= 0) { block = 35; continue; }
                case 30:
                    if (i5 == i8) { block = 32; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportInvalidBase64(i4, i9, o6);
                case 32:
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) self).acceptsPaddingOnRead();
                    if (i4 != 0) { block = 34; continue; }
                case 33:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self)._reportBase64UnexpectedPadding();
                case 34:
                    i3 = i3 >> 2;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg2).appendTwoBytes(i3);
                    block = 1; continue;
                case 35:
                    i3 = i3 << 6;
                    i3 = i3 | i5;
                    ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) arg2).appendThreeBytes(i3);
                    block = 1; continue;
                case 36:
                    i2 = i3;
                    block = 1; continue;
            }
        }
    }

    /** decode(Ljava/lang/String;)[B */
    public static Object decode$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.ByteArrayBuilder.$allocate();
        ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).$init();
        ((api.com.fasterxml.jackson.core.Base64Variant) self).decode(arg1, o0);
        arg1 = ((api.com.fasterxml.jackson.core.util.ByteArrayBuilder) o0).toByteArray();
        return arg1;
    }

    /** decodeBase64Byte(B)I */
    public static int decodeBase64Byte(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = -1;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64;
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
            }
        }
    }

    /** decodeBase64Char(C)I */
    public static int decodeBase64Char(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 127;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64;
                    arg1 = ((int[]) o0)[arg1];
                    block = 3; continue;
                case 2:
                    arg1 = -1;
                case 3:
                    return arg1;
            }
        }
    }

    /** decodeBase64Char(I)I */
    public static int decodeBase64Char$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 127;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._asciiToBase64;
                    arg1 = ((int[]) o0)[arg1];
                    block = 3; continue;
                case 2:
                    arg1 = -1;
                case 3:
                    return arg1;
            }
        }
    }

    /** encode([B)Ljava/lang/String; */
    public static Object encode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) self).encode(arg1, i0);
        return arg1;
    }

    /** encode([BZ)Ljava/lang/String; */
    public static Object encode$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = i0 >> 2;
                    i2 = i2 + i0;
                    i3 = i0 >> 3;
                    i2 = i2 + i3;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 34;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                case 2:
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getMaxLineLength();
                    i4 = 2;
                    i3 = i3 >> i4;
                    i5 = i0 + -3;
                    i6 = 0;
                    o6 = null;
                case 3:
                    if (i6 > i5) { block = 6; continue; }
                case 4:
                    i7 = i6 + 1;
                    i8 = ((byte[]) arg1)[i6];
                    i8 = i8 << 8;
                    i9 = i6 + 2;
                    i7 = ((byte[]) arg1)[i7];
                    i7 = i7 & 255;
                    i7 = i7 | i8;
                    i7 = i7 << 8;
                    i6 = i6 + 3;
                    i8 = ((byte[]) arg1)[i9];
                    i8 = i8 & 255;
                    i7 = i7 | i8;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self).encodeBase64Chunk(o1, i7);
                    i3 = i3 + -1;
                    if (i3 > 0) { block = 3; continue; }
                case 5:
                    i3 = 92;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i3 = 110;
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getMaxLineLength();
                    i3 = i3 >> i4;
                    block = 3; continue;
                case 6:
                    i0 = i0 - i6;
                    if (i0 <= 0) { block = 10; continue; }
                case 7:
                    i3 = i6 + 1;
                    i5 = ((byte[]) arg1)[i6];
                    i5 = i5 << 16;
                    if (i0 != i4) { block = 9; continue; }
                case 8:
                    iA1 = ((byte[]) arg1)[i3];
                    iA1 = iA1 & 255;
                    iA1 = iA1 << 8;
                    i5 = i5 | iA1;
                case 9:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self).encodeBase64Partial(o1, i5, i0);
                case 10:
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                case 12:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** encode([BZLjava/lang/String;)Ljava/lang/String; */
    public static Object encode$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = i0 >> 2;
                    i2 = i2 + i0;
                    i3 = i0 >> 3;
                    i2 = i2 + i3;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 34;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                case 2:
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getMaxLineLength();
                    i4 = 2;
                    i3 = i3 >> i4;
                    i5 = i0 + -3;
                    i6 = 0;
                    o6 = null;
                case 3:
                    if (i6 > i5) { block = 6; continue; }
                case 4:
                    i7 = i6 + 1;
                    i8 = ((byte[]) arg1)[i6];
                    i8 = i8 << 8;
                    i9 = i6 + 2;
                    i7 = ((byte[]) arg1)[i7];
                    i7 = i7 & 255;
                    i7 = i7 | i8;
                    i7 = i7 << 8;
                    i6 = i6 + 3;
                    i8 = ((byte[]) arg1)[i9];
                    i8 = i8 & 255;
                    i7 = i7 | i8;
                    ((api.com.fasterxml.jackson.core.Base64Variant) self).encodeBase64Chunk(o1, i7);
                    i3 = i3 + -1;
                    if (i3 > 0) { block = 3; continue; }
                case 5:
                    ((api.java.lang.StringBuilder) o1).append(arg3);
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getMaxLineLength();
                    i3 = i3 >> i4;
                    block = 3; continue;
                case 6:
                    i0 = i0 - i6;
                    if (i0 <= 0) { block = 10; continue; }
                case 7:
                    iA3 = i6 + 1;
                    i3 = ((byte[]) arg1)[i6];
                    i3 = i3 << 16;
                    if (i0 != i4) { block = 9; continue; }
                case 8:
                    iA1 = ((byte[]) arg1)[iA3];
                    iA1 = iA1 & 255;
                    iA1 = iA1 << 8;
                    i3 = i3 | iA1;
                case 9:
                    ((api.com.fasterxml.jackson.core.Base64Variant) self).encodeBase64Partial(o1, i3, i0);
                case 10:
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                case 12:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** encodeBase64BitsAsByte(I)B */
    public static int encodeBase64BitsAsByte(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB;
        arg1 = ((byte[]) o0)[arg1];
        return arg1;
    }

    /** encodeBase64BitsAsChar(I)C */
    public static int encodeBase64BitsAsChar(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
        arg1 = ((char[]) o0)[arg1];
        return arg1;
    }

    /** encodeBase64Chunk(I[BI)I */
    public static int encodeBase64Chunk(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = arg3 + 1;
        o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB;
        i2 = arg1 >> 18;
        i2 = i2 & 63;
        i2 = ((byte[]) o1)[i2];
        ((byte[]) arg2)[arg3] = (byte) i2;
        i2 = arg3 + 2;
        i3 = arg1 >> 12;
        i3 = i3 & 63;
        i3 = ((byte[]) o1)[i3];
        ((byte[]) arg2)[i0] = (byte) i3;
        i0 = arg3 + 3;
        i3 = arg1 >> 6;
        i3 = i3 & 63;
        i3 = ((byte[]) o1)[i3];
        ((byte[]) arg2)[i2] = (byte) i3;
        arg3 = arg3 + 4;
        arg1 = arg1 & 63;
        arg1 = ((byte[]) o1)[arg1];
        ((byte[]) arg2)[i0] = (byte) arg1;
        return arg3;
    }

    /** encodeBase64Chunk(I[CI)I */
    public static int encodeBase64Chunk$2(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = arg3 + 1;
        o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
        i2 = arg1 >> 18;
        i2 = i2 & 63;
        i2 = ((char[]) o1)[i2];
        ((char[]) arg2)[arg3] = (char) i2;
        i2 = arg3 + 2;
        i3 = arg1 >> 12;
        i3 = i3 & 63;
        i3 = ((char[]) o1)[i3];
        ((char[]) arg2)[i0] = (char) i3;
        i0 = arg3 + 3;
        i3 = arg1 >> 6;
        i3 = i3 & 63;
        i3 = ((char[]) o1)[i3];
        ((char[]) arg2)[i2] = (char) i3;
        arg3 = arg3 + 4;
        arg1 = arg1 & 63;
        arg1 = ((char[]) o1)[arg1];
        ((char[]) arg2)[i0] = (char) arg1;
        return arg3;
    }

    /** encodeBase64Chunk(Ljava/lang/StringBuilder;I)V */
    public static void encodeBase64Chunk$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
        i1 = arg2 >> 18;
        i1 = i1 & 63;
        i0 = ((char[]) o0)[i1];
        ((api.java.lang.StringBuilder) arg1).append$2(i0);
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
        i1 = arg2 >> 12;
        i1 = i1 & 63;
        i0 = ((char[]) o0)[i1];
        ((api.java.lang.StringBuilder) arg1).append$2(i0);
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
        i1 = arg2 >> 6;
        i1 = i1 & 63;
        i0 = ((char[]) o0)[i1];
        ((api.java.lang.StringBuilder) arg1).append$2(i0);
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
        arg2 = arg2 & 63;
        arg2 = ((char[]) o0)[arg2];
        ((api.java.lang.StringBuilder) arg1).append$2(arg2);
        return;
    }

    /** encodeBase64Partial(II[BI)I */
    public static int encodeBase64Partial(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 + 1;
                    o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB;
                    i2 = arg1 >> 18;
                    i2 = i2 & 63;
                    i2 = ((byte[]) o1)[i2];
                    ((byte[]) arg3)[arg4] = (byte) i2;
                    i2 = arg4 + 2;
                    i3 = arg1 >> 12;
                    i3 = i3 & 63;
                    i1 = ((byte[]) o1)[i3];
                    ((byte[]) arg3)[i0] = (byte) i1;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).usesPadding();
                    i1 = 2;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    i0 = (byte) i0;
                    i3 = arg4 + 3;
                    if (arg2 != i1) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB;
                    arg1 = arg1 >> 6;
                    arg1 = arg1 & 63;
                    arg1 = ((byte[]) oA2)[arg1];
                    block = 4; continue;
                case 3:
                    arg1 = i0;
                case 4:
                    ((byte[]) arg3)[i2] = (byte) arg1;
                    i2 = arg4 + 4;
                    ((byte[]) arg3)[i3] = (byte) i0;
                    block = 7; continue;
                case 5:
                    if (arg2 != i1) { block = 7; continue; }
                case 6:
                    arg4 = arg4 + 3;
                    oA2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiB;
                    arg1 = arg1 >> 6;
                    arg1 = arg1 & 63;
                    arg1 = ((byte[]) oA2)[arg1];
                    ((byte[]) arg3)[i2] = (byte) arg1;
                    i2 = arg4;
                case 7:
                    return i2;
            }
        }
    }

    /** encodeBase64Partial(II[CI)I */
    public static int encodeBase64Partial$2(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg4 + 1;
                    o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    i2 = arg1 >> 18;
                    i2 = i2 & 63;
                    i2 = ((char[]) o1)[i2];
                    ((char[]) arg3)[arg4] = (char) i2;
                    i2 = arg4 + 2;
                    i3 = arg1 >> 12;
                    i3 = i3 & 63;
                    i1 = ((char[]) o1)[i3];
                    ((char[]) arg3)[i0] = (char) i1;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).usesPadding();
                    i1 = 2;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = arg4 + 3;
                    if (arg2 != i1) { block = 3; continue; }
                case 2:
                    oA2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    arg1 = arg1 >> 6;
                    arg1 = arg1 & 63;
                    arg1 = ((char[]) oA2)[arg1];
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                case 4:
                    ((char[]) arg3)[i2] = (char) arg1;
                    i2 = arg4 + 4;
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    ((char[]) arg3)[i0] = (char) arg1;
                    block = 7; continue;
                case 5:
                    if (arg2 != i1) { block = 7; continue; }
                case 6:
                    arg4 = arg4 + 3;
                    oA2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    arg1 = arg1 >> 6;
                    arg1 = arg1 & 63;
                    arg1 = ((char[]) oA2)[arg1];
                    ((char[]) arg3)[i2] = (char) arg1;
                    i2 = arg4;
                case 7:
                    return i2;
            }
        }
    }

    /** encodeBase64Partial(Ljava/lang/StringBuilder;II)V */
    public static void encodeBase64Partial$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    i1 = arg2 >> 18;
                    i1 = i1 & 63;
                    i0 = ((char[]) o0)[i1];
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    i1 = arg2 >> 12;
                    i1 = i1 & 63;
                    i0 = ((char[]) o0)[i1];
                    ((api.java.lang.StringBuilder) arg1).append$2(i0);
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).usesPadding();
                    i1 = 2;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (arg3 != i1) { block = 3; continue; }
                case 2:
                    oA3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    arg2 = arg2 >> 6;
                    arg2 = arg2 & 63;
                    arg2 = ((char[]) oA3)[arg2];
                    block = 4; continue;
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    block = 7; continue;
                case 5:
                    if (arg3 != i1) { block = 7; continue; }
                case 6:
                    oA3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._base64ToAsciiC;
                    arg2 = arg2 >> 6;
                    arg2 = arg2 & 63;
                    arg2 = ((char[]) oA3)[arg2];
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                case 7:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 13; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.com.fasterxml.jackson.core.Base64Variant.class;
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.Base64Variant.class);
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._paddingChar;
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    if (i2 != i3) { block = 11; continue; }
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._maxLineLength;
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength;
                    if (i2 != i3) { block = 11; continue; }
                case 7:
                    i2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._writePadding;
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._writePadding;
                    if (i2 != i3) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._paddingReadBehaviour;
                    o3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
                    if (o2 != o3) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
                    arg1 = ((api.com.fasterxml.jackson.core.Base64Variant) arg1)._name;
                    iA1 = ((api.java.lang.String) o2).$equals(arg1);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    return i0;
                case 13:
                    return i1;
            }
        }
    }

    /** getMaxLineLength()I */
    public static int getMaxLineLength(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength;
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
        return o0;
    }

    /** getPaddingByte()B */
    public static int getPaddingByte(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
        i0 = (byte) i0;
        return i0;
    }

    /** getPaddingChar()C */
    public static int getPaddingChar(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** missingPaddingMessage()Ljava/lang/String; */
    public static Object missingPaddingMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getName();
        i1 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getPaddingChar();
        o1 = api.java.lang.Character.valueOf(i1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        o1 = "Unexpected end of base64-encoded String: base64 variant \'%s\' expects padding (one or more \'%c\' characters) at the end. This Base64Variant might have been incorrectly configured";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** paddingReadBehaviour()Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour; */
    public static Object paddingReadBehaviour(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
        return o0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
                    o2 = api.com.fasterxml.jackson.core.Base64Variants.valueOf(o0);
                    i4 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._writePadding;
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) o2)._writePadding;
                    if (i4 != i0) { block = 7; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) o2)._paddingChar;
                    if (i1 != i3) { block = 7; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
                    o3 = ((api.com.fasterxml.jackson.core.Base64Variant) o2)._paddingReadBehaviour;
                    if (o1 != o3) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength;
                    i3 = ((api.com.fasterxml.jackson.core.Base64Variant) o2)._maxLineLength;
                    if (i1 != i3) { block = 7; continue; }
                case 4:
                    if (i4 == i0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    return o2;
                case 7:
                    o0 = api.com.fasterxml.jackson.core.Base64Variant.$allocate();
                    o3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
                    i5 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    o6 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
                    i7 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.core.Base64Variant) o1).$init(o2, o3, i4, i5, o6, i7);
                    return o0;
            }
        }
    }

    /** requiresPaddingOnRead()Z */
    public static int requiresPaddingOnRead(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
                    o1 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_REQUIRED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
        return o0;
    }

    /** unexpectedPaddingMessage()Ljava/lang/String; */
    public static Object unexpectedPaddingMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).getName();
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o1 = "Unexpected end of base64-encoded String: base64 variant \'%s\' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** usesPadding()Z */
    public static int usesPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._writePadding;
        return i0;
    }

    /** usesPaddingChar(C)Z */
    public static int usesPaddingChar(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** usesPaddingChar(I)Z */
    public static int usesPaddingChar$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** withPaddingAllowed()Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object withPaddingAllowed(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_ALLOWED;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).withReadPadding(o0);
        return o0;
    }

    /** withPaddingForbidden()Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object withPaddingForbidden(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_FORBIDDEN;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).withReadPadding(o0);
        return o0;
    }

    /** withPaddingRequired()Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object withPaddingRequired(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Base64Variant$PaddingReadBehaviour.PADDING_REQUIRED;
        o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self).withReadPadding(o0);
        return o0;
    }

    /** withReadPadding(Lcom/fasterxml/jackson/core/Base64Variant$PaddingReadBehaviour;)Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object withReadPadding(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingReadBehaviour;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.Base64Variant.$allocate();
                    ((api.com.fasterxml.jackson.core.Base64Variant) o0).$init(self, arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** withWritePadding(Z)Lcom/fasterxml/jackson/core/Base64Variant; */
    public static Object withWritePadding(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._writePadding;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.Base64Variant.$allocate();
                    o3 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._name;
                    i5 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._paddingChar;
                    i6 = ((api.com.fasterxml.jackson.core.Base64Variant) self)._maxLineLength;
                    o1 = o0;
                    o2 = self;
                    i4 = arg1;
                    ((api.com.fasterxml.jackson.core.Base64Variant) o1).$init(o2, o3, i4, i5, i6);
                case 3:
                    return o0;
            }
        }
    }
}
