package lowered.r5;

/** CharacterSetECI.java (r5.c) */
public final class CharacterSetECI {
    /** [Lr5/c; */
    public static Object[] $VALUES;
    /** Lr5/c; */
    public static Object ASCII;
    /** Lr5/c; */
    public static Object Big5;
    /** Lr5/c; */
    public static Object Cp1250;
    /** Lr5/c; */
    public static Object Cp1251;
    /** Lr5/c; */
    public static Object Cp1252;
    /** Lr5/c; */
    public static Object Cp1256;
    /** Lr5/c; */
    public static Object Cp437;
    /** Lr5/c; */
    public static Object EUC_KR;
    /** Lr5/c; */
    public static Object GB18030;
    /** Lr5/c; */
    public static Object ISO8859_1;
    /** Lr5/c; */
    public static Object ISO8859_13;
    /** Lr5/c; */
    public static Object ISO8859_15;
    /** Lr5/c; */
    public static Object ISO8859_16;
    /** Lr5/c; */
    public static Object ISO8859_2;
    /** Lr5/c; */
    public static Object ISO8859_3;
    /** Lr5/c; */
    public static Object ISO8859_4;
    /** Lr5/c; */
    public static Object ISO8859_5;
    /** Lr5/c; */
    public static Object ISO8859_7;
    /** Lr5/c; */
    public static Object ISO8859_9;
    /** Ljava/util/Map; */
    public static Object NAME_TO_ECI;
    /** Lr5/c; */
    public static Object SJIS;
    /** Lr5/c; */
    public static Object UTF8;
    /** Lr5/c; */
    public static Object UnicodeBigUnmarked;
    /** Ljava/util/Map; */
    public static Object VALUE_TO_ECI;
    /** [Ljava/lang/String; */
    public String[] otherEncodingNames;
    /** [I */
    public int[] values;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i26 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.r5.CharacterSetECI.$allocate();
                    o0 = o1;
                    i15 = 0;
                    o15 = null;
                    i3 = 2;
                    o2 = new int[] {i15, i3};
                    o4 = new api.java.lang.String[i15];
                    o5 = "Cp437";
                    ((api.r5.CharacterSetECI) o1).$init(o5, i15, o2, o4);
                    api.r5.CharacterSetECI.Cp437 = o1;
                    o2 = api.r5.CharacterSetECI.$allocate();
                    o1 = o2;
                    i4 = 1;
                    i5 = 3;
                    o6 = new int[] {i4, i5};
                    o7 = "ISO-8859-1";
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o7};
                    o8 = "ISO8859_1";
                    ((api.r5.CharacterSetECI) o2).$init(o8, i4, o6, o7);
                    api.r5.CharacterSetECI.ISO8859_1 = o2;
                    o4 = api.r5.CharacterSetECI.$allocate();
                    o2 = o4;
                    o6 = "ISO-8859-2";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o6};
                    o7 = "ISO8859_2";
                    i8 = 4;
                    ((api.r5.CharacterSetECI) o4).$init(o7, i3, i8, o6);
                    api.r5.CharacterSetECI.ISO8859_2 = o4;
                    o4 = api.r5.CharacterSetECI.$allocate();
                    o3 = o4;
                    o6 = "ISO-8859-3";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o6};
                    o7 = "ISO8859_3";
                    i9 = 5;
                    ((api.r5.CharacterSetECI) o4).$init(o7, i5, i9, o6);
                    api.r5.CharacterSetECI.ISO8859_3 = o4;
                    o5 = api.r5.CharacterSetECI.$allocate();
                    o4 = o5;
                    o6 = "ISO-8859-4";
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o6};
                    o7 = "ISO8859_4";
                    i10 = 6;
                    ((api.r5.CharacterSetECI) o5).$init(o7, i8, i10, o6);
                    api.r5.CharacterSetECI.ISO8859_4 = o5;
                    o6 = api.r5.CharacterSetECI.$allocate();
                    o5 = o6;
                    o7 = "ISO-8859-5";
                    o7 = new api.java.lang.String[] {(api.java.lang.String) o7};
                    o8 = "ISO8859_5";
                    i11 = 7;
                    ((api.r5.CharacterSetECI) o6).$init(o8, i9, i11, o7);
                    api.r5.CharacterSetECI.ISO8859_5 = o6;
                    o7 = api.r5.CharacterSetECI.$allocate();
                    o6 = o7;
                    o8 = "ISO-8859-7";
                    o8 = new api.java.lang.String[] {(api.java.lang.String) o8};
                    o9 = "ISO8859_7";
                    i12 = 9;
                    ((api.r5.CharacterSetECI) o7).$init(o9, i10, i12, o8);
                    api.r5.CharacterSetECI.ISO8859_7 = o7;
                    o8 = api.r5.CharacterSetECI.$allocate();
                    o7 = o8;
                    o9 = "ISO-8859-9";
                    o9 = new api.java.lang.String[] {(api.java.lang.String) o9};
                    o10 = "ISO8859_9";
                    i13 = 11;
                    ((api.r5.CharacterSetECI) o8).$init(o10, i11, i13, o9);
                    api.r5.CharacterSetECI.ISO8859_9 = o8;
                    o9 = api.r5.CharacterSetECI.$allocate();
                    o8 = o9;
                    o10 = "ISO-8859-13";
                    o10 = new api.java.lang.String[] {(api.java.lang.String) o10};
                    o11 = "ISO8859_13";
                    i14 = 8;
                    i13 = 15;
                    ((api.r5.CharacterSetECI) o9).$init(o11, i14, i13, o10);
                    api.r5.CharacterSetECI.ISO8859_13 = o9;
                    o10 = api.r5.CharacterSetECI.$allocate();
                    o9 = o10;
                    o11 = "ISO-8859-15";
                    o11 = new api.java.lang.String[] {(api.java.lang.String) o11};
                    o14 = "ISO8859_15";
                    o22 = o0;
                    i0 = 17;
                    ((api.r5.CharacterSetECI) o10).$init(o14, i12, i0, o11);
                    api.r5.CharacterSetECI.ISO8859_15 = o10;
                    o11 = api.r5.CharacterSetECI.$allocate();
                    o10 = o11;
                    o12 = "ISO-8859-16";
                    o12 = new api.java.lang.String[] {(api.java.lang.String) o12};
                    o14 = "ISO8859_16";
                    i13 = 10;
                    i0 = 18;
                    ((api.r5.CharacterSetECI) o11).$init(o14, i13, i0, o12);
                    api.r5.CharacterSetECI.ISO8859_16 = o11;
                    o12 = api.r5.CharacterSetECI.$allocate();
                    o11 = o12;
                    o13 = "Shift_JIS";
                    o13 = new api.java.lang.String[] {(api.java.lang.String) o13};
                    o14 = "SJIS";
                    i0 = 20;
                    i15 = 11;
                    ((api.r5.CharacterSetECI) o12).$init(o14, i15, i0, o13);
                    api.r5.CharacterSetECI.SJIS = o12;
                    o13 = api.r5.CharacterSetECI.$allocate();
                    o12 = o13;
                    o14 = "windows-1250";
                    o14 = new api.java.lang.String[] {(api.java.lang.String) o14};
                    o15 = "Cp1250";
                    i0 = 12;
                    o23 = o1;
                    i1 = 21;
                    ((api.r5.CharacterSetECI) o13).$init(o15, i0, i1, o14);
                    api.r5.CharacterSetECI.Cp1250 = o13;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    i15 = 15;
                    o13 = o0;
                    o14 = "windows-1251";
                    o14 = new api.java.lang.String[] {(api.java.lang.String) o14};
                    o15 = "Cp1251";
                    i1 = 13;
                    o24 = o2;
                    i2 = 22;
                    ((api.r5.CharacterSetECI) o0).$init(o15, i1, i2, o14);
                    api.r5.CharacterSetECI.Cp1251 = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o14 = o0;
                    o1 = "windows-1252";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o2 = "Cp1252";
                    i15 = 14;
                    o25 = o3;
                    i3 = 23;
                    ((api.r5.CharacterSetECI) o0).$init(o2, i15, i3, o1);
                    api.r5.CharacterSetECI.Cp1252 = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    i1 = 15;
                    i26 = 0;
                    o26 = null;
                    o15 = o0;
                    o2 = "windows-1256";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
                    o3 = "Cp1256";
                    o27 = o4;
                    i4 = 24;
                    ((api.r5.CharacterSetECI) o0).$init(o3, i1, i4, o2);
                    api.r5.CharacterSetECI.Cp1256 = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o16 = o0;
                    o1 = "UTF-16BE";
                    o2 = "UnicodeBig";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2};
                    o2 = "UnicodeBigUnmarked";
                    i3 = 16;
                    i4 = 25;
                    ((api.r5.CharacterSetECI) o0).$init(o2, i3, i4, o1);
                    api.r5.CharacterSetECI.UnicodeBigUnmarked = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o17 = o0;
                    o1 = "UTF-8";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o2 = "UTF8";
                    i3 = 26;
                    i4 = 17;
                    ((api.r5.CharacterSetECI) o0).$init(o2, i4, i3, o1);
                    api.r5.CharacterSetECI.UTF8 = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o18 = o0;
                    i1 = 27;
                    i2 = 170;
                    o1 = new int[] {i1, i2};
                    o2 = "US-ASCII";
                    o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
                    o3 = "ASCII";
                    i4 = 18;
                    ((api.r5.CharacterSetECI) o0).$init(o3, i4, o1, o2);
                    api.r5.CharacterSetECI.ASCII = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o19 = o0;
                    i1 = 19;
                    i2 = 28;
                    o3 = "Big5";
                    ((api.r5.CharacterSetECI) o0).$init(o3, i1, i2);
                    api.r5.CharacterSetECI.Big5 = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o20 = o0;
                    o1 = "EUC_CN";
                    o2 = "GBK";
                    o3 = "GB2312";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o1, (api.java.lang.String) o2};
                    o2 = "GB18030";
                    i3 = 29;
                    i4 = 20;
                    ((api.r5.CharacterSetECI) o0).$init(o2, i4, i3, o1);
                    api.r5.CharacterSetECI.GB18030 = o0;
                    o0 = api.r5.CharacterSetECI.$allocate();
                    o21 = o0;
                    o1 = "EUC-KR";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o2 = "EUC_KR";
                    i3 = 30;
                    i4 = 21;
                    ((api.r5.CharacterSetECI) o0).$init(o2, i4, i3, o1);
                    api.r5.CharacterSetECI.EUC_KR = o0;
                    o0 = o22;
                    o1 = o23;
                    o2 = o24;
                    o3 = o25;
                    o4 = o27;
                    o0 = new api.r5.CharacterSetECI[] {(api.r5.CharacterSetECI) o0, (api.r5.CharacterSetECI) o1, (api.r5.CharacterSetECI) o2, (api.r5.CharacterSetECI) o3, (api.r5.CharacterSetECI) o4, (api.r5.CharacterSetECI) o5, (api.r5.CharacterSetECI) o6, (api.r5.CharacterSetECI) o7, (api.r5.CharacterSetECI) o8, (api.r5.CharacterSetECI) o9, (api.r5.CharacterSetECI) o10, (api.r5.CharacterSetECI) o11, (api.r5.CharacterSetECI) o12, (api.r5.CharacterSetECI) o13, (api.r5.CharacterSetECI) o14, (api.r5.CharacterSetECI) o15, (api.r5.CharacterSetECI) o16, (api.r5.CharacterSetECI) o17, (api.r5.CharacterSetECI) o18, (api.r5.CharacterSetECI) o19, (api.r5.CharacterSetECI) o20, (api.r5.CharacterSetECI) o21};
                    api.r5.CharacterSetECI.$VALUES = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.r5.CharacterSetECI.VALUE_TO_ECI = o0;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.r5.CharacterSetECI.NAME_TO_ECI = o0;
                    o0 = api.r5.CharacterSetECI.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i15 = i26;
                case 1:
                    if (i15 >= i1) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) o0)[i15];
                    o3 = ((api.r5.CharacterSetECI) o2).values;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = i26;
                case 3:
                    if (i5 >= i4) { block = 5; continue; }
                case 4:
                    i6 = ((int[]) o3)[i5];
                    o7 = api.r5.CharacterSetECI.VALUE_TO_ECI;
                    o6 = api.java.lang.Integer.valueOf(i6);
                    ((api.java.util.Map) o7).put(o6, o2);
                    i5 = i5 + 1;
                    block = 3; continue;
                case 5:
                    o3 = api.r5.CharacterSetECI.NAME_TO_ECI;
                    o4 = ((api.java.lang.Enum) o2).name();
                    ((api.java.util.Map) o3).put(o4, o2);
                    o3 = ((api.r5.CharacterSetECI) o2).otherEncodingNames;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i5 = i26;
                case 6:
                    if (i5 >= i4) { block = 8; continue; }
                case 7:
                    o6 = ((Object[]) o3)[i5];
                    o7 = api.r5.CharacterSetECI.NAME_TO_ECI;
                    ((api.java.util.Map) o7).put(o6, o2);
                    i5 = i5 + 1;
                    block = 6; continue;
                case 8:
                    i15 = i15 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        oA3 = new int[] {arg3};
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[i0];
        ((api.r5.CharacterSetECI) self).$init(arg1, arg2, oA3, o0);
        return;
    }

    /** <init>(Ljava/lang/String;II[Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        arg1 = new int[] {arg3};
        ((api.r5.CharacterSetECI) self).values = arg1;
        ((api.r5.CharacterSetECI) self).otherEncodingNames = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;I[I[Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.r5.CharacterSetECI) self).values = arg3;
        ((api.r5.CharacterSetECI) self).otherEncodingNames = arg4;
        return;
    }

    /** getCharacterSetECI(Ljava/nio/charset/Charset;)Lr5/c; */
    public static Object getCharacterSetECI(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.r5.CharacterSetECI.NAME_TO_ECI;
        arg1 = ((api.java.nio.charset.Charset) arg1).name();
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.r5.CharacterSetECI.class);
        return arg1;
    }

    /** getCharacterSetECIByName(Ljava/lang/String;)Lr5/c; */
    public static Object getCharacterSetECIByName(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.r5.CharacterSetECI.NAME_TO_ECI;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.r5.CharacterSetECI.class);
        return arg1;
    }

    /** getCharacterSetECIByValue(I)Lr5/c; */
    public static Object getCharacterSetECIByValue(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = 900;
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = api.r5.CharacterSetECI.VALUE_TO_ECI;
                    oA0 = api.java.lang.Integer.valueOf(arg1);
                    oA0 = ((api.java.util.Map) o0).get(oA0);
                    oA0 = bridge.Runtime.cast(oA0, api.r5.CharacterSetECI.class);
                    return oA0;
                case 3:
                    oA0 = api.o5.FormatException.a();
                    throw (Throwable) oA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lr5/c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.r5.CharacterSetECI.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.r5.CharacterSetECI.class);
        return arg1;
    }

    /** values()[Lr5/c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.r5.CharacterSetECI.$VALUES;
        o0 = ((api.arrays.api_r5_c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.r5.CharacterSetECI[].class);
        return o0;
    }

    /** getCharset()Ljava/nio/charset/Charset; */
    public static Object getCharset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Enum) self).name();
        o0 = api.java.nio.charset.Charset.forName(o0);
        return o0;
    }

    /** getValue()I */
    public static int getValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.r5.CharacterSetECI) self).values;
        i1 = 0;
        o1 = null;
        i0 = ((int[]) o0)[i1];
        return i0;
    }
}
