package lowered.com.fasterxml.jackson.core;

/** JsonLocation.java (com.fasterxml.jackson.core.JsonLocation) */
public final class JsonLocation {
    public static final int MAX_CONTENT_SNIPPET = 500;
    /** Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object NA;
    public static final long serialVersionUID = 1L;
    public int _columnNr;
    public int _lineNr;
    /** Ljava/lang/Object; */
    public transient Object _sourceRef;
    public long _totalBytes;
    public long _totalChars;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o8 = null;
        int i1 = 0, i6 = 0, i7 = 0;
        long l2 = 0L, l4 = 0L;
        o8 = api.com.fasterxml.jackson.core.JsonLocation.$allocate();
        i6 = -1;
        i7 = -1;
        i1 = 0;
        o1 = null;
        l2 = -1L;
        l4 = -1L;
        o0 = o8;
        ((api.com.fasterxml.jackson.core.JsonLocation) o0).$init(o1, l2, l4, i6, i7);
        api.com.fasterxml.jackson.core.JsonLocation.NA = o8;
        return;
    }

    /** <init>(Ljava/lang/Object;JII)V */
    public static void initialize(Object self, Object arg1, long arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i6 = 0, i7 = 0;
        long l2 = 0L, l4 = 0L;
        l2 = -1L;
        o0 = self;
        o1 = arg1;
        l4 = arg2;
        i6 = arg3;
        i7 = arg4;
        ((api.com.fasterxml.jackson.core.JsonLocation) o0).$init(o1, l2, l4, i6, i7);
        return;
    }

    /** <init>(Ljava/lang/Object;JJII)V */
    public static void initialize$2(Object self, Object arg1, long arg2, long arg3, int arg4, int arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.core.JsonLocation) self)._sourceRef = arg1;
        ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalBytes = arg2;
        ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalChars = arg3;
        ((api.com.fasterxml.jackson.core.JsonLocation) self)._lineNr = arg4;
        ((api.com.fasterxml.jackson.core.JsonLocation) self)._columnNr = arg5;
        return;
    }

    /** _append(Ljava/lang/StringBuilder;Ljava/lang/String;)I */
    public static int _append(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 34;
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        iA1 = ((api.java.lang.String) arg2).length();
        return iA1;
    }

    /** _appendSourceDesc(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object _appendSourceDesc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._sourceRef;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "UNKNOWN";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
                case 2:
                    i1 = (o0 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    block = 5; continue;
                case 4:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                case 5:
                    o2 = ((api.java.lang.Class) o1).getName();
                    o3 = "java.";
                    i3 = ((api.java.lang.String) o2).startsWith(o3);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.lang.Class) o1).getSimpleName();
                    block = 11; continue;
                case 7:
                    i1 = (o0 instanceof byte[] ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o2 = "byte[]";
                    block = 11; continue;
                case 9:
                    i1 = (o0 instanceof char[] ? 1 : 0);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o2 = "char[]";
                case 11:
                    i1 = 40;
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                    i1 = (o0 instanceof api.java.lang.CharSequence ? 1 : 0);
                    i2 = 500;
                    i3 = 0;
                    o3 = null;
                    o4 = " chars";
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.CharSequence.class);
                    i1 = ((api.java.lang.CharSequence) o0).length();
                    i2 = api.java.lang.Math.min(i1, i2);
                    o0 = ((api.java.lang.CharSequence) o0).subSequence(i3, i2);
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    i0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._append(arg1, o0);
                case 13:
                    i3 = i1 - i0;
                    block = 18; continue;
                case 14:
                    i1 = (o0 instanceof char[] ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o0 = bridge.Runtime.cast(o0, char[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o5 = api.java.lang.String.$allocate();
                    i2 = api.java.lang.Math.min(i1, i2);
                    ((api.java.lang.String) o5).$init(o0, i3, i2);
                    i0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._append(arg1, o5);
                    block = 13; continue;
                case 16:
                    i1 = (o0 instanceof byte[] ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = api.java.lang.Math.min(i1, i2);
                    o2 = api.java.lang.String.$allocate();
                    o4 = "UTF-8";
                    o4 = api.java.nio.charset.Charset.forName(o4);
                    ((api.java.lang.String) o2).$init(o0, i3, i1, o4);
                    ((api.com.fasterxml.jackson.core.JsonLocation) self)._append(arg1, o2);
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i3 = i0 - i1;
                    o4 = " bytes";
                case 18:
                    if (i3 <= 0) { block = 20; continue; }
                case 19:
                    o0 = "[truncated ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(i3);
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    i0 = 93;
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                case 20:
                    return arg1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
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
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonLocation ? 1 : 0);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.core.JsonLocation.class);
                    o2 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._sourceRef;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.core.JsonLocation) arg1)._sourceRef;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = ((api.com.fasterxml.jackson.core.JsonLocation) arg1)._sourceRef;
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    i2 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._lineNr;
                    i3 = ((api.com.fasterxml.jackson.core.JsonLocation) arg1)._lineNr;
                    if (i2 != i3) { block = 16; continue; }
                case 12:
                    i2 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._columnNr;
                    i3 = ((api.com.fasterxml.jackson.core.JsonLocation) arg1)._columnNr;
                    if (i2 != i3) { block = 16; continue; }
                case 13:
                    l2 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalChars;
                    l4 = ((api.com.fasterxml.jackson.core.JsonLocation) arg1)._totalChars;
                    i2 = Long.compare(l2, l4);
                    if (i2 != 0) { block = 16; continue; }
                case 14:
                    l2 = ((api.com.fasterxml.jackson.core.JsonLocation) self).getByteOffset();
                    l4 = ((api.com.fasterxml.jackson.core.JsonLocation) arg1).getByteOffset();
                    iA1 = Long.compare(l2, l4);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i0 = i1;
                case 17:
                    return i0;
            }
        }
    }

    /** getByteOffset()J */
    public static long getByteOffset(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalBytes;
        return l0;
    }

    /** getCharOffset()J */
    public static long getCharOffset(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalChars;
        return l0;
    }

    /** getColumnNr()I */
    public static int getColumnNr(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._columnNr;
        return i0;
    }

    /** getLineNr()I */
    public static int getLineNr(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._lineNr;
        return i0;
    }

    /** getSourceRef()Ljava/lang/Object; */
    public static Object getSourceRef(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._sourceRef;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._sourceRef;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._lineNr;
                    i0 = i0 ^ i1;
                    i1 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._columnNr;
                    i0 = i0 + i1;
                    l1 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalChars;
                    i1 = (int) l1;
                    i0 = i0 ^ i1;
                    l1 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._totalBytes;
                    i1 = (int) l1;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** sourceDescription()Ljava/lang/String; */
    public static Object sourceDescription(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 100;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o0 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._appendSourceDesc(o0);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 80;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o1 = "[Source: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.com.fasterxml.jackson.core.JsonLocation) self)._appendSourceDesc(o0);
        o1 = "; line: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._lineNr;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", column: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.fasterxml.jackson.core.JsonLocation) self)._columnNr;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
