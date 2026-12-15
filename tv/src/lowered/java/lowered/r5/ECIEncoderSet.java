package lowered.r5;

/** ECIEncoderSet.java (r5.d) */
public final class ECIEncoderSet {
    /** Ljava/util/List; */
    public static Object c;
    /** [Ljava/nio/charset/CharsetEncoder; */
    public Object[] a;
    public int b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    api.r5.ECIEncoderSet.c = o0;
                    o19 = "windows-1256";
                    o20 = "Shift_JIS";
                    o1 = "IBM437";
                    o2 = "ISO-8859-2";
                    o3 = "ISO-8859-3";
                    o4 = "ISO-8859-4";
                    o5 = "ISO-8859-5";
                    o6 = "ISO-8859-6";
                    o7 = "ISO-8859-7";
                    o8 = "ISO-8859-8";
                    o9 = "ISO-8859-9";
                    o10 = "ISO-8859-10";
                    o11 = "ISO-8859-11";
                    o12 = "ISO-8859-13";
                    o13 = "ISO-8859-14";
                    o14 = "ISO-8859-15";
                    o15 = "ISO-8859-16";
                    o16 = "windows-1250";
                    o17 = "windows-1251";
                    o18 = "windows-1252";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20};
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = 20;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i1];
                    o3 = api.r5.CharacterSetECI.getCharacterSetECIByName(o2);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    try {
                        o3 = api.r5.ECIEncoderSet.c;
                        o2 = api.java.nio.charset.Charset.forName(o2);
                        o2 = ((api.java.nio.charset.Charset) o2).newEncoder();
                        ((api.java.util.List) o3).add(o2);
                    } catch (caught.api.java.nio.charset.UnsupportedCharsetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Ljava/nio/charset/Charset;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.nio.charset.StandardCharsets.ISO_8859_1;
                    o1 = ((api.java.nio.charset.Charset) o1).newEncoder();
                    ((api.java.util.List) o0).add(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o3 = ((api.java.nio.charset.Charset) arg2).name();
                    o4 = "UTF";
                    i3 = ((api.java.lang.String) o3).startsWith(o4);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i3 = i2;
                    block = 4; continue;
                case 3:
                    i3 = i1;
                case 4:
                    i4 = i1;
                case 5:
                    i5 = ((api.java.lang.String) arg1).length();
                    if (i4 >= i5) { block = 20; continue; }
                case 6:
                    o5 = ((api.java.util.List) o0).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 11; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.java.nio.charset.CharsetEncoder.class);
                    i7 = ((api.java.lang.String) arg1).charAt(i4);
                    if (i7 == arg3) { block = 10; continue; }
                case 9:
                    i6 = ((api.java.nio.charset.CharsetEncoder) o6).canEncode(i7);
                    if (i6 == 0) { block = 7; continue; }
                case 10:
                    i5 = i2;
                    block = 12; continue;
                case 11:
                    i5 = i1;
                case 12:
                    if (i5 != 0) { block = 17; continue; }
                case 13:
                    o6 = api.r5.ECIEncoderSet.c;
                    o6 = ((api.java.util.List) o6).iterator();
                case 14:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 17; continue; }
                case 15:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.nio.charset.CharsetEncoder.class);
                    i8 = ((api.java.lang.String) arg1).charAt(i4);
                    i8 = ((api.java.nio.charset.CharsetEncoder) o7).canEncode(i8);
                    if (i8 == 0) { block = 14; continue; }
                case 16:
                    ((api.java.util.List) o0).add(o7);
                    block = 19; continue;
                case 17:
                    if (i5 != 0) { block = 19; continue; }
                case 18:
                    i3 = i2;
                case 19:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 20:
                    iA1 = ((api.java.util.List) o0).size();
                    if (iA1 != i2) { block = 23; continue; }
                case 21:
                    if (i3 != 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.java.util.List) o0).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.nio.charset.CharsetEncoder.class);
                    arg1 = new api.java.nio.charset.CharsetEncoder[] {(api.java.nio.charset.CharsetEncoder) arg1};
                    ((api.r5.ECIEncoderSet) self).a = arg1;
                    block = 27; continue;
                case 23:
                    iA1 = ((api.java.util.List) o0).size();
                    iA1 = iA1 + 2;
                    arg1 = new api.java.nio.charset.CharsetEncoder[iA1];
                    ((api.r5.ECIEncoderSet) self).a = arg1;
                    arg1 = ((api.java.util.List) o0).iterator();
                    arg3 = i1;
                case 24:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.nio.charset.CharsetEncoder.class);
                    o3 = ((api.r5.ECIEncoderSet) self).a;
                    i4 = arg3 + 1;
                    ((Object[]) o3)[arg3] = o0;
                    arg3 = i4;
                    block = 24; continue;
                case 26:
                    arg1 = ((api.r5.ECIEncoderSet) self).a;
                    o0 = api.java.nio.charset.StandardCharsets.UTF_8;
                    o0 = ((api.java.nio.charset.Charset) o0).newEncoder();
                    ((Object[]) arg1)[arg3] = o0;
                    arg1 = ((api.r5.ECIEncoderSet) self).a;
                    arg3 = arg3 + i2;
                    o0 = api.java.nio.charset.StandardCharsets.UTF_16BE;
                    o0 = ((api.java.nio.charset.Charset) o0).newEncoder();
                    ((Object[]) arg1)[arg3] = o0;
                case 27:
                    if (arg2 == null) { block = 33; continue; }
                case 28:
                    arg1 = ((api.r5.ECIEncoderSet) self).a;
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= arg3) { block = 33; continue; }
                case 29:
                    arg1 = ((Object[]) arg1)[i1];
                    if (arg1 == null) { block = 32; continue; }
                case 30:
                    arg1 = ((api.java.nio.charset.Charset) arg2).name();
                    oA3 = ((api.r5.ECIEncoderSet) self).a;
                    oA3 = ((Object[]) oA3)[i1];
                    oA3 = ((api.java.nio.charset.CharsetEncoder) oA3).charset();
                    oA3 = ((api.java.nio.charset.Charset) oA3).name();
                    iA1 = ((api.java.lang.String) arg1).$equals(oA3);
                    if (iA1 == 0) { block = 32; continue; }
                case 31:
                    block = 34; continue;
                case 32:
                    i1 = i1 + 1;
                    block = 28; continue;
                case 33:
                    i1 = -1;
                case 34:
                    ((api.r5.ECIEncoderSet) self).b = i1;
                    return;
            }
        }
    }

    /** a(CI)Z */
    public static int a(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        o0 = ((api.r5.ECIEncoderSet) self).a;
        oA2 = ((Object[]) o0)[arg2];
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.java.nio.charset.CharsetEncoder) oA2).canEncode(oA1);
        return arg1;
    }

    /** b(CI)[B */
    public static Object b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        o0 = ((api.r5.ECIEncoderSet) self).a;
        oA2 = ((Object[]) o0)[arg2];
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        oA2 = ((api.java.nio.charset.CharsetEncoder) oA2).charset();
        oA1 = ((api.java.lang.String) oA1).getBytes(oA2);
        return oA1;
    }

    /** c(Ljava/lang/String;I)[B */
    public static Object c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.r5.ECIEncoderSet) self).a;
        oA2 = ((Object[]) o0)[arg2];
        oA2 = ((api.java.nio.charset.CharsetEncoder) oA2).charset();
        arg1 = ((api.java.lang.String) arg1).getBytes(oA2);
        return arg1;
    }

    /** d(I)Ljava/nio/charset/Charset; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.r5.ECIEncoderSet) self).a;
        oA1 = ((Object[]) o0)[arg1];
        oA1 = ((api.java.nio.charset.CharsetEncoder) oA1).charset();
        return oA1;
    }

    /** e(I)I */
    public static int e(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.r5.ECIEncoderSet) self).a;
        oA1 = ((Object[]) o0)[arg1];
        oA1 = ((api.java.nio.charset.CharsetEncoder) oA1).charset();
        oA1 = api.r5.CharacterSetECI.getCharacterSetECI(oA1);
        arg1 = ((api.r5.CharacterSetECI) oA1).getValue();
        return arg1;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.r5.ECIEncoderSet) self).b;
        return i0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.r5.ECIEncoderSet) self).a;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }
}
