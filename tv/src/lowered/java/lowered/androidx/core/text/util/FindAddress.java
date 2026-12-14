package lowered.androidx.core.text.util;

/** androidx.core.text.util.FindAddress */
public final class FindAddress {
    public static final String HOUSE_COMPONENT = "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";
    public static final String HOUSE_END = "(?=[,\"'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    public static final String HOUSE_POST_DELIM = ",\"'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final String HOUSE_PRE_DELIM = ":,\"'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final int MAX_ADDRESS_LINES = 5;
    public static final int MAX_ADDRESS_WORDS = 14;
    public static final int MAX_LOCATION_NAME_DISTANCE = 5;
    public static final int MIN_ADDRESS_WORDS = 4;
    public static final String NL = "\n\u000b\f\r\u0085\u2028\u2029";
    public static final String SP = "\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000";
    public static final String WORD_DELIM = ",*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final String WORD_END = "(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    public static final String WS = "\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final int kMaxAddressNameWordLength = 25;
    /** Ljava/util/regex/Pattern; */
    public static Object sHouseNumberRe;
    /** Ljava/util/regex/Pattern; */
    public static Object sLocationNameRe;
    /** Ljava/util/regex/Pattern; */
    public static Object sStateRe;
    /** [Landroidx/core/text/util/FindAddress$ZipRange; */
    public static Object[] sStateZipCodeRanges;
    /** Ljava/util/regex/Pattern; */
    public static Object sSuffixedNumberRe;
    /** Ljava/util/regex/Pattern; */
    public static Object sWordRe;
    /** Ljava/util/regex/Pattern; */
    public static Object sZipCodeRe;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null, o56 = null, o57 = null, o58 = null, o59 = null, o60 = null, o61 = null, o62 = null, o63 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        o1 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o0 = o1;
        i15 = 99;
        i14 = -1;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o1).$init(i15, i15, i14, i14);
        o2 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o1 = o2;
        i3 = 35;
        i4 = 36;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o2).$init(i3, i4, i14, i14);
        o3 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o2 = o3;
        i4 = 72;
        i13 = 71;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o3).$init(i13, i4, i14, i14);
        o4 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o3 = o4;
        i12 = 96;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o4).$init(i12, i12, i14, i14);
        o5 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o4 = o5;
        i6 = 85;
        i11 = 86;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o5).$init(i6, i11, i14, i14);
        o6 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o5 = o6;
        i7 = 90;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o6).$init(i7, i12, i14, i14);
        o7 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o6 = o7;
        i8 = 80;
        i9 = 81;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o7).$init(i8, i9, i14, i14);
        o8 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o7 = o8;
        i10 = 6;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o8).$init(i10, i10, i14, i14);
        o9 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o8 = o9;
        i12 = 20;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o9).$init(i12, i12, i14, i14);
        o9 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o17 = o9;
        o59 = o0;
        i0 = 19;
        o10 = o17;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o10).$init(i0, i0, i14, i14);
        o10 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o17 = o10;
        i0 = 6;
        i11 = 32;
        i12 = 34;
        o13 = o17;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o13).$init(i11, i12, i14, i14);
        o12 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        i13 = 86;
        o11 = o12;
        i13 = 96;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o12).$init(i13, i13, i14, i14);
        o12 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o16 = o12;
        i0 = 20;
        i13 = 30;
        i15 = 31;
        o0 = o16;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i13, i15, i14, i14);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o60 = o1;
        o61 = o2;
        i1 = 96;
        i2 = 86;
        i15 = 71;
        o13 = o0;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i1, i14, i14);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        i2 = i14;
        o14 = o0;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        i1 = i15;
        o15 = o0;
        i1 = 50;
        o62 = o3;
        i3 = 52;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o16 = o0;
        i1 = 83;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o17 = o0;
        i3 = 60;
        i1 = 62;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i3, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o18 = o0;
        i1 = 46;
        i3 = 47;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o19 = o0;
        i1 = 66;
        i3 = 67;
        o63 = o4;
        i4 = 73;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i4, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o20 = o0;
        i1 = 40;
        i3 = 42;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o21 = o0;
        i1 = 70;
        i3 = 71;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o22 = o0;
        i1 = 1;
        i3 = 2;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o23 = o0;
        i1 = 21;
        i3 = 20;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i3, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o24 = o0;
        i1 = 3;
        i3 = 4;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o25 = o0;
        i4 = 96;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i4, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o26 = o0;
        i4 = 48;
        i1 = 49;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i4, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o27 = o0;
        i1 = 55;
        i4 = 56;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o28 = o0;
        i3 = 63;
        i1 = 65;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i3, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o29 = o0;
        i1 = 96;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o30 = o0;
        i1 = 39;
        i3 = 38;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i3, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o31 = o0;
        i1 = 55;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o32 = o0;
        i1 = 27;
        i4 = 28;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o33 = o0;
        i1 = 58;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i1, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o34 = o0;
        i1 = 68;
        i4 = 69;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o35 = o0;
        i1 = 3;
        i4 = 4;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o36 = o0;
        i1 = 7;
        i4 = 8;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i2, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o37 = o0;
        i1 = 87;
        i4 = 88;
        i3 = 86;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i4, i3, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o38 = o0;
        i3 = 89;
        i1 = 96;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i4, i3, i1, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o39 = o0;
        i1 = 10;
        i3 = 14;
        i4 = 0;
        o4 = null;
        i2 = 6;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i3, i4, i2);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o40 = o0;
        i1 = 43;
        i2 = 45;
        i3 = -1;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o41 = o0;
        i1 = 74;
        i2 = 73;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i1, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o42 = o0;
        i1 = 97;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i1, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o43 = o0;
        i1 = 15;
        i2 = 19;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o44 = o0;
        i1 = 9;
        i2 = 6;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i2, i4, i1);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o45 = o0;
        i2 = 96;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o46 = o0;
        i2 = 2;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o47 = o0;
        i4 = 29;
        i2 = 29;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i4, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o48 = o0;
        i2 = 57;
        i4 = 57;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i4, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o49 = o0;
        i2 = 37;
        i4 = 38;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i4, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o50 = o0;
        i2 = 75;
        i4 = 79;
        i1 = 87;
        i3 = 88;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i2, i4, i1, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o51 = o0;
        i1 = 84;
        i2 = 84;
        i3 = -1;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o52 = o0;
        i1 = 22;
        i2 = 24;
        i4 = 20;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i4, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o53 = o0;
        i1 = 6;
        i2 = 9;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o54 = o0;
        i1 = 5;
        i2 = 5;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o55 = o0;
        i1 = 98;
        i2 = 99;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o56 = o0;
        i1 = 53;
        i2 = 54;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o57 = o0;
        i1 = 24;
        i2 = 26;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = api.androidx.core.text.util.FindAddress$ZipRange.$allocate();
        o58 = o0;
        i1 = 82;
        i2 = 83;
        ((api.androidx.core.text.util.FindAddress$ZipRange) o0).$init(i1, i2, i3, i3);
        o0 = o59;
        o1 = o60;
        o2 = o61;
        o3 = o62;
        o4 = o63;
        o0 = new api.androidx.core.text.util.FindAddress$ZipRange[] {(api.androidx.core.text.util.FindAddress$ZipRange) o0, (api.androidx.core.text.util.FindAddress$ZipRange) o1, (api.androidx.core.text.util.FindAddress$ZipRange) o2, (api.androidx.core.text.util.FindAddress$ZipRange) o3, (api.androidx.core.text.util.FindAddress$ZipRange) o4, (api.androidx.core.text.util.FindAddress$ZipRange) o5, (api.androidx.core.text.util.FindAddress$ZipRange) o6, (api.androidx.core.text.util.FindAddress$ZipRange) o7, (api.androidx.core.text.util.FindAddress$ZipRange) o8, (api.androidx.core.text.util.FindAddress$ZipRange) o9, (api.androidx.core.text.util.FindAddress$ZipRange) o10, (api.androidx.core.text.util.FindAddress$ZipRange) o11, (api.androidx.core.text.util.FindAddress$ZipRange) o12, (api.androidx.core.text.util.FindAddress$ZipRange) o13, (api.androidx.core.text.util.FindAddress$ZipRange) o14, (api.androidx.core.text.util.FindAddress$ZipRange) o15, (api.androidx.core.text.util.FindAddress$ZipRange) o16, (api.androidx.core.text.util.FindAddress$ZipRange) o17, (api.androidx.core.text.util.FindAddress$ZipRange) o18, (api.androidx.core.text.util.FindAddress$ZipRange) o19, (api.androidx.core.text.util.FindAddress$ZipRange) o20, (api.androidx.core.text.util.FindAddress$ZipRange) o21, (api.androidx.core.text.util.FindAddress$ZipRange) o22, (api.androidx.core.text.util.FindAddress$ZipRange) o23, (api.androidx.core.text.util.FindAddress$ZipRange) o24, (api.androidx.core.text.util.FindAddress$ZipRange) o25, (api.androidx.core.text.util.FindAddress$ZipRange) o26, (api.androidx.core.text.util.FindAddress$ZipRange) o27, (api.androidx.core.text.util.FindAddress$ZipRange) o28, (api.androidx.core.text.util.FindAddress$ZipRange) o29, (api.androidx.core.text.util.FindAddress$ZipRange) o30, (api.androidx.core.text.util.FindAddress$ZipRange) o31, (api.androidx.core.text.util.FindAddress$ZipRange) o32, (api.androidx.core.text.util.FindAddress$ZipRange) o33, (api.androidx.core.text.util.FindAddress$ZipRange) o34, (api.androidx.core.text.util.FindAddress$ZipRange) o35, (api.androidx.core.text.util.FindAddress$ZipRange) o36, (api.androidx.core.text.util.FindAddress$ZipRange) o37, (api.androidx.core.text.util.FindAddress$ZipRange) o38, (api.androidx.core.text.util.FindAddress$ZipRange) o39, (api.androidx.core.text.util.FindAddress$ZipRange) o40, (api.androidx.core.text.util.FindAddress$ZipRange) o41, (api.androidx.core.text.util.FindAddress$ZipRange) o42, (api.androidx.core.text.util.FindAddress$ZipRange) o43, (api.androidx.core.text.util.FindAddress$ZipRange) o44, (api.androidx.core.text.util.FindAddress$ZipRange) o45, (api.androidx.core.text.util.FindAddress$ZipRange) o46, (api.androidx.core.text.util.FindAddress$ZipRange) o47, (api.androidx.core.text.util.FindAddress$ZipRange) o48, (api.androidx.core.text.util.FindAddress$ZipRange) o49, (api.androidx.core.text.util.FindAddress$ZipRange) o50, (api.androidx.core.text.util.FindAddress$ZipRange) o51, (api.androidx.core.text.util.FindAddress$ZipRange) o52, (api.androidx.core.text.util.FindAddress$ZipRange) o53, (api.androidx.core.text.util.FindAddress$ZipRange) o54, (api.androidx.core.text.util.FindAddress$ZipRange) o55, (api.androidx.core.text.util.FindAddress$ZipRange) o56, (api.androidx.core.text.util.FindAddress$ZipRange) o57, (api.androidx.core.text.util.FindAddress$ZipRange) o58};
        api.androidx.core.text.util.FindAddress.sStateZipCodeRanges = o0;
        o0 = "[^,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]+(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)";
        i1 = 2;
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.androidx.core.text.util.FindAddress.sWordRe = o0;
        o0 = "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.androidx.core.text.util.FindAddress.sHouseNumberRe = o0;
        o0 = "(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+of[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+states[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+of[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+mariana[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+carolina)|(nd|north[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+dakota)|(ne|nebraska)|(nh|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+hampshire)|(nj|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+jersey)|(nm|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+mexico)|(nv|nevada)|(ny|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+york)|(oh|ohio)|(ok|oklahoma)|(or|oregon)|(pa|pennsylvania)|(pr|puerto[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+rico)|(pw|palau)|(ri|rhode[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+island)|(sc|south[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+carolina)|(sd|south[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+dakota)|(tn|tennessee)|(tx|texas)|(ut|utah)|(va|virginia)|(vi|virgin[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+islands)|(vt|vermont)|(wa|washington)|(wi|wisconsin)|(wv|west[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+virginia)|(wy|wyoming))(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.androidx.core.text.util.FindAddress.sStateRe = o0;
        o0 = "(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.androidx.core.text.util.FindAddress.sLocationNameRe = o0;
        o0 = "([0-9]+)(st|nd|rd|th)";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.androidx.core.text.util.FindAddress.sSuffixedNumberRe = o0;
        o0 = "(?:[0-9]{5}(?:-[0-9]{4})?)(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)";
        o0 = api.java.util.regex.Pattern.compile(o0, i1);
        api.androidx.core.text.util.FindAddress.sZipCodeRe = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** attemptMatch(Ljava/lang/String;Ljava/util/regex/MatchResult;)I */
    public static int attemptMatch(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o7 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.regex.MatchResult) arg2).end();
                    o0 = api.androidx.core.text.util.FindAddress.sWordRe;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i1 = -1;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    o4 = "";
                    i9 = i1;
                    i10 = i9;
                    i5 = i2;
                    i6 = i5;
                    i7 = i6;
                    i8 = i3;
                case 1:
                    i11 = ((api.java.lang.String) arg1).length();
                    if (iA1 >= i11) { block = 38; continue; }
                case 2:
                    i11 = ((api.java.util.regex.Matcher) o0).find(iA1);
                    if (i11 != 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.java.lang.String) arg1).length();
                case 4:
                    iA0 = -iA0;
                    return iA0;
                case 5:
                    i11 = ((api.java.util.regex.Matcher) o0).end();
                    i12 = ((api.java.util.regex.Matcher) o0).start();
                    i11 = i11 - i12;
                    i12 = 25;
                    if (i11 <= i12) { block = 7; continue; }
                case 6:
                    iA0 = ((api.java.util.regex.Matcher) o0).end();
                    block = 4; continue;
                case 7:
                    i11 = ((api.java.util.regex.Matcher) o0).start();
                    if (iA1 >= i11) { block = 11; continue; }
                case 8:
                    i11 = iA1 + 1;
                    iA1 = ((api.java.lang.String) arg1).charAt(iA1);
                    o12 = "\n\u000b\u000c\r\u0085\u2028\u2029";
                    iA1 = ((api.java.lang.String) o12).indexOf(iA1);
                    if (iA1 == i1) { block = 10; continue; }
                case 9:
                    i5 = i5 + 1;
                case 10:
                    iA1 = i11;
                    block = 7; continue;
                case 11:
                    i11 = 5;
                    if (i5 <= i11) { block = 13; continue; }
                case 12:
                    block = 38; continue;
                case 13:
                    i6 = i6 + i2;
                    i12 = 14;
                    if (i6 <= i12) { block = 15; continue; }
                case 14:
                    block = 38; continue;
                case 15:
                    o12 = api.androidx.core.text.util.FindAddress.matchHouseNumber(arg1, iA1);
                    if (o12 == null) { block = 21; continue; }
                case 16:
                    if (i7 == 0) { block = 19; continue; }
                case 17:
                    if (i5 <= i2) { block = 19; continue; }
                case 18:
                    iA0 = -iA1;
                    return iA0;
                case 19:
                    if (i9 != i1) { block = 37; continue; }
                case 20:
                    i9 = iA1;
                    block = 37; continue;
                case 21:
                    o7 = ((api.java.util.regex.Matcher) o0).group(i3);
                    i7 = api.androidx.core.text.util.FindAddress.isValidLocationName(o7);
                    if (i7 == 0) { block = 24; continue; }
                case 22:
                    i8 = i2;
                case 23:
                    i7 = i3;
                    block = 37; continue;
                case 24:
                    if (i6 != i11) { block = 27; continue; }
                case 25:
                    if (i8 != 0) { block = 27; continue; }
                case 26:
                    iA1 = ((api.java.util.regex.Matcher) o0).end();
                    block = 38; continue;
                case 27:
                    if (i8 == 0) { block = 23; continue; }
                case 28:
                    i7 = 4;
                    if (i6 <= i7) { block = 23; continue; }
                case 29:
                    arg2 = api.androidx.core.text.util.FindAddress.matchState(arg1, iA1);
                    if (arg2 == null) { block = 23; continue; }
                case 30:
                    o7 = "et";
                    i4 = ((api.java.lang.String) o4).$equals(o7);
                    if (i4 == 0) { block = 33; continue; }
                case 31:
                    o4 = ((api.java.util.regex.MatchResult) arg2).group(i3);
                    o7 = "al";
                    i4 = ((api.java.lang.String) o4).$equals(o7);
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    iA1 = ((api.java.util.regex.MatchResult) arg2).end();
                    block = 38; continue;
                case 33:
                    o4 = api.androidx.core.text.util.FindAddress.sWordRe;
                    o4 = ((api.java.util.regex.Pattern) o4).matcher(arg1);
                    i7 = ((api.java.util.regex.MatchResult) arg2).end();
                    i7 = ((api.java.util.regex.Matcher) o4).find(i7);
                    if (i7 == 0) { block = 36; continue; }
                case 34:
                    o7 = ((api.java.util.regex.Matcher) o4).group(i3);
                    iA1 = api.androidx.core.text.util.FindAddress.isValidZipCode(o7, arg2);
                    if (iA1 == 0) { block = 23; continue; }
                case 35:
                    iA0 = ((api.java.util.regex.Matcher) o4).end();
                    return iA0;
                case 36:
                    i10 = ((api.java.util.regex.MatchResult) arg2).end();
                    block = 23; continue;
                case 37:
                    o4 = ((api.java.util.regex.Matcher) o0).group(i3);
                    iA1 = ((api.java.util.regex.Matcher) o0).end();
                    block = 1; continue;
                case 38:
                    if (i10 <= 0) { block = 40; continue; }
                case 39:
                    return i10;
                case 40:
                    if (i9 <= 0) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i9 = iA1;
                case 43:
                    iA0 = -i9;
                    return iA0;
            }
        }
    }

    /** checkHouseNumber(Ljava/lang/String;)Z */
    public static int checkHouseNumber(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = api.java.lang.Character.isDigit(i3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = 5;
                    if (i2 <= i1) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o1 = api.androidx.core.text.util.FindAddress.sSuffixedNumberRe;
                    arg1 = ((api.java.util.regex.Pattern) o1).matcher(arg1);
                    i1 = ((api.java.util.regex.Matcher) arg1).find();
                    i2 = 1;
                    if (i1 == 0) { block = 26; continue; }
                case 8:
                    o1 = ((api.java.util.regex.Matcher) arg1).group(i2);
                    i1 = api.java.lang.Integer.parseInt(o1);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i0;
                case 10:
                    i0 = 2;
                    arg1 = ((api.java.util.regex.Matcher) arg1).group(i0);
                    o3 = api.java.util.Locale.getDefault();
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o3);
                    i3 = i1 % 10;
                    o4 = "th";
                    if (i3 == i2) { block = 22; continue; }
                case 11:
                    if (i3 == i0) { block = 18; continue; }
                case 12:
                    i0 = 3;
                    if (i3 == i0) { block = 14; continue; }
                case 13:
                    iA0 = ((api.java.lang.String) arg1).$equals(o4);
                    return iA0;
                case 14:
                    i1 = i1 % 100;
                    i0 = 13;
                    if (i1 != i0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o4 = "rd";
                case 17:
                    iA0 = ((api.java.lang.String) arg1).$equals(o4);
                    return iA0;
                case 18:
                    i1 = i1 % 100;
                    i0 = 12;
                    if (i1 != i0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o4 = "nd";
                case 21:
                    iA0 = ((api.java.lang.String) arg1).$equals(o4);
                    return iA0;
                case 22:
                    i1 = i1 % 100;
                    i0 = 11;
                    if (i1 != i0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o4 = "st";
                case 25:
                    iA0 = ((api.java.lang.String) arg1).$equals(o4);
                    return iA0;
                case 26:
                    return i2;
            }
        }
    }

    /** findAddress(Ljava/lang/String;)Ljava/lang/String; */
    public static Object findAddress(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.text.util.FindAddress.sHouseNumberRe;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i2 = ((api.java.util.regex.Matcher) o0).find(i2);
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.regex.Matcher) o0).group(i1);
                    i2 = api.androidx.core.text.util.FindAddress.checkHouseNumber(o2);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    i2 = ((api.java.util.regex.Matcher) o0).start();
                    i3 = api.androidx.core.text.util.FindAddress.attemptMatch(arg1, o0);
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.String) arg1).substring(i2, i3);
                    return arg1;
                case 5:
                    i2 = -i3;
                    block = 1; continue;
                case 6:
                    i2 = ((api.java.util.regex.Matcher) o0).end();
                    block = 1; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isValidLocationName(Ljava/lang/String;)Z */
    public static int isValidLocationName(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.core.text.util.FindAddress.sLocationNameRe;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        iA0 = ((api.java.util.regex.Matcher) arg1).matches();
        return iA0;
    }

    /** isValidZipCode(Ljava/lang/String;)Z */
    public static int isValidZipCode(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.androidx.core.text.util.FindAddress.sZipCodeRe;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        iA0 = ((api.java.util.regex.Matcher) arg1).matches();
        return iA0;
    }

    /** isValidZipCode(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int isValidZipCode$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        i0 = 0;
        o0 = null;
        arg2 = api.androidx.core.text.util.FindAddress.matchState(arg2, i0);
        iA0 = api.androidx.core.text.util.FindAddress.isValidZipCode(arg1, arg2);
        return iA0;
    }

    /** isValidZipCode(Ljava/lang/String;Ljava/util/regex/MatchResult;)Z */
    public static int isValidZipCode$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.java.util.regex.MatchResult) arg2).groupCount();
                case 3:
                    if (i1 <= 0) { block = 7; continue; }
                case 4:
                    i2 = i1 + -1;
                    o1 = ((api.java.util.regex.MatchResult) arg2).group(i1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = i2;
                    block = 7; continue;
                case 6:
                    i1 = i2;
                    block = 3; continue;
                case 7:
                    arg2 = api.androidx.core.text.util.FindAddress.sZipCodeRe;
                    arg2 = ((api.java.util.regex.Pattern) arg2).matcher(arg1);
                    iA1 = ((api.java.util.regex.Matcher) arg2).matches();
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    arg2 = api.androidx.core.text.util.FindAddress.sStateZipCodeRanges;
                    arg2 = ((Object[]) arg2)[i1];
                    iA0 = ((api.androidx.core.text.util.FindAddress$ZipRange) arg2).matches(arg1);
                    if (iA0 == 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                case 10:
                    return i0;
            }
        }
    }

    /** matchHouseNumber(Ljava/lang/String;I)Ljava/util/regex/MatchResult; */
    public static Object matchHouseNumber(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 <= 0) { block = 3; continue; }
                case 1:
                    i1 = arg2 + -1;
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    o2 = ":,\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029";
                    i1 = ((api.java.lang.String) o2).indexOf(i1);
                    i2 = -1;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o1 = api.androidx.core.text.util.FindAddress.sHouseNumberRe;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(arg1);
                    iA0 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.java.util.regex.Matcher) o1).region(arg2, iA0);
                    arg2 = ((api.java.util.regex.Matcher) arg1).lookingAt();
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.java.util.regex.Matcher) arg1).toMatchResult();
                    arg2 = 0;
                    oA1 = null;
                    oA1 = ((api.java.util.regex.MatchResult) arg1).group(arg2);
                    arg2 = api.androidx.core.text.util.FindAddress.checkHouseNumber(oA1);
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }

    /** matchState(Ljava/lang/String;I)Ljava/util/regex/MatchResult; */
    public static Object matchState(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 <= 0) { block = 3; continue; }
                case 1:
                    i1 = arg2 + -1;
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    o2 = ",*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029";
                    i1 = ((api.java.lang.String) o2).indexOf(i1);
                    i2 = -1;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o1 = api.androidx.core.text.util.FindAddress.sStateRe;
                    o1 = ((api.java.util.regex.Pattern) o1).matcher(arg1);
                    iA0 = ((api.java.lang.String) arg1).length();
                    arg1 = ((api.java.util.regex.Matcher) o1).region(arg2, iA0);
                    arg2 = ((api.java.util.regex.Matcher) arg1).lookingAt();
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.regex.Matcher) arg1).toMatchResult();
                case 5:
                    return o0;
            }
        }
    }
}
