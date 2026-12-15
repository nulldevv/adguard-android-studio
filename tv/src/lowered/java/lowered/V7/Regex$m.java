package lowered.V7;

/** Regex.kt (V7.m) */
public final class Regex$m {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [LV7/m; */
    public static Object[] $VALUES;
    /** LV7/m; */
    public static Object CANON_EQ;
    /** LV7/m; */
    public static Object COMMENTS;
    /** LV7/m; */
    public static Object DOT_MATCHES_ALL;
    /** LV7/m; */
    public static Object IGNORE_CASE;
    /** LV7/m; */
    public static Object LITERAL;
    /** LV7/m; */
    public static Object MULTILINE;
    /** LV7/m; */
    public static Object UNIX_LINES;
    public int mask;
    public int value;

    /** $values()[LV7/m; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = api.V7.Regex$m.IGNORE_CASE;
        o1 = api.V7.Regex$m.MULTILINE;
        o2 = api.V7.Regex$m.LITERAL;
        o3 = api.V7.Regex$m.UNIX_LINES;
        o4 = api.V7.Regex$m.COMMENTS;
        o5 = api.V7.Regex$m.DOT_MATCHES_ALL;
        o6 = api.V7.Regex$m.CANON_EQ;
        o0 = new api.V7.Regex$m[] {(api.V7.Regex$m) o0, (api.V7.Regex$m) o1, (api.V7.Regex$m) o2, (api.V7.Regex$m) o3, (api.V7.Regex$m) o4, (api.V7.Regex$m) o5, (api.V7.Regex$m) o6};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        o7 = api.V7.Regex$m.$allocate();
        i5 = 2;
        i6 = 0;
        o6 = null;
        o1 = "IGNORE_CASE";
        i2 = 0;
        o2 = null;
        i3 = 2;
        i4 = 0;
        o4 = null;
        o0 = o7;
        ((api.V7.Regex$m) o0).$init(o1, i2, i3, i4, i5, o6);
        api.V7.Regex$m.IGNORE_CASE = o7;
        o0 = api.V7.Regex$m.$allocate();
        i13 = 2;
        i14 = 0;
        o14 = null;
        o9 = "MULTILINE";
        i10 = 1;
        i11 = 8;
        i12 = 0;
        o12 = null;
        o8 = o0;
        ((api.V7.Regex$m) o8).$init(o9, i10, i11, i12, i13, o14);
        api.V7.Regex$m.MULTILINE = o0;
        o0 = api.V7.Regex$m.$allocate();
        i6 = 2;
        i7 = 0;
        o7 = null;
        o2 = "LITERAL";
        i4 = 16;
        i5 = 0;
        o5 = null;
        o1 = o0;
        ((api.V7.Regex$m) o1).$init(o2, i3, i4, i5, i6, o7);
        api.V7.Regex$m.LITERAL = o0;
        o0 = api.V7.Regex$m.$allocate();
        o9 = "UNIX_LINES";
        i10 = 3;
        i11 = 1;
        o8 = o0;
        ((api.V7.Regex$m) o8).$init(o9, i10, i11, i12, i13, o14);
        api.V7.Regex$m.UNIX_LINES = o0;
        o0 = api.V7.Regex$m.$allocate();
        o2 = "COMMENTS";
        i3 = 4;
        i4 = 4;
        o1 = o0;
        ((api.V7.Regex$m) o1).$init(o2, i3, i4, i5, i6, o7);
        api.V7.Regex$m.COMMENTS = o0;
        o0 = api.V7.Regex$m.$allocate();
        o9 = "DOT_MATCHES_ALL";
        i10 = 5;
        i11 = 32;
        o8 = o0;
        ((api.V7.Regex$m) o8).$init(o9, i10, i11, i12, i13, o14);
        api.V7.Regex$m.DOT_MATCHES_ALL = o0;
        o0 = api.V7.Regex$m.$allocate();
        o2 = "CANON_EQ";
        i3 = 6;
        i4 = 128;
        o1 = o0;
        ((api.V7.Regex$m) o1).$init(o2, i3, i4, i5, i6, o7);
        api.V7.Regex$m.CANON_EQ = o0;
        o0 = api.V7.Regex$m.$values();
        api.V7.Regex$m.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.V7.Regex$m.$ENTRIES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.V7.Regex$m) self).value = arg3;
        ((api.V7.Regex$m) self).mask = arg4;
        return;
    }

    /** <init>(Ljava/lang/String;IIIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg4 = arg3;
                case 2:
                    ((api.V7.Regex$m) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.V7.Regex$m.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)LV7/m; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.V7.Regex$m.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.V7.Regex$m.class);
        return arg1;
    }

    /** values()[LV7/m; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.V7.Regex$m.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.V7.Regex$m[].class);
        return o0;
    }

    /** getMask()I */
    public static int getMask(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V7.Regex$m) self).mask;
        return i0;
    }

    /** getValue()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V7.Regex$m) self).value;
        return i0;
    }
}
