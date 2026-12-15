package lowered.com.squareup.wire;

/** FieldEncoding.kt (com.squareup.wire.d) */
public final class FieldEncoding {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/squareup/wire/d; */
    public static Object[] $VALUES;
    /** Lcom/squareup/wire/d$a; */
    public static Object Companion;
    /** Lcom/squareup/wire/d; */
    public static Object FIXED32;
    /** Lcom/squareup/wire/d; */
    public static Object FIXED64;
    /** Lcom/squareup/wire/d; */
    public static Object LENGTH_DELIMITED;
    /** Lcom/squareup/wire/d; */
    public static Object VARINT;
    public int value;

    /** $values()[Lcom/squareup/wire/d; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.squareup.wire.FieldEncoding.VARINT;
        o1 = api.com.squareup.wire.FieldEncoding.FIXED64;
        o2 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
        o3 = api.com.squareup.wire.FieldEncoding.FIXED32;
        o0 = new api.com.squareup.wire.FieldEncoding[] {(api.com.squareup.wire.FieldEncoding) o0, (api.com.squareup.wire.FieldEncoding) o1, (api.com.squareup.wire.FieldEncoding) o2, (api.com.squareup.wire.FieldEncoding) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.com.squareup.wire.FieldEncoding.$allocate();
        o1 = "VARINT";
        i2 = 0;
        o2 = null;
        ((api.com.squareup.wire.FieldEncoding) o0).$init(o1, i2, i2);
        api.com.squareup.wire.FieldEncoding.VARINT = o0;
        o0 = api.com.squareup.wire.FieldEncoding.$allocate();
        o1 = "FIXED64";
        i2 = 1;
        ((api.com.squareup.wire.FieldEncoding) o0).$init(o1, i2, i2);
        api.com.squareup.wire.FieldEncoding.FIXED64 = o0;
        o0 = api.com.squareup.wire.FieldEncoding.$allocate();
        o1 = "LENGTH_DELIMITED";
        i2 = 2;
        ((api.com.squareup.wire.FieldEncoding) o0).$init(o1, i2, i2);
        api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED = o0;
        o0 = api.com.squareup.wire.FieldEncoding.$allocate();
        i1 = 3;
        i2 = 5;
        o3 = "FIXED32";
        ((api.com.squareup.wire.FieldEncoding) o0).$init(o3, i1, i2);
        api.com.squareup.wire.FieldEncoding.FIXED32 = o0;
        o0 = api.com.squareup.wire.FieldEncoding.$values();
        api.com.squareup.wire.FieldEncoding.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.squareup.wire.FieldEncoding.$ENTRIES = o0;
        o0 = api.com.squareup.wire.FieldEncoding$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.FieldEncoding$a) o0).$init(o1);
        api.com.squareup.wire.FieldEncoding.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.squareup.wire.FieldEncoding) self).value = arg3;
        return;
    }

    /** get$wire_runtime(I)Lcom/squareup/wire/d; */
    public static Object get$wire_runtime(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        o0 = api.com.squareup.wire.FieldEncoding.Companion;
        oA0 = ((api.com.squareup.wire.FieldEncoding$a) o0).a(arg1);
        return oA0;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.FieldEncoding.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/squareup/wire/d; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.FieldEncoding.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.FieldEncoding.class);
        return arg1;
    }

    /** values()[Lcom/squareup/wire/d; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.FieldEncoding.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.FieldEncoding[].class);
        return o0;
    }

    /** getValue$wire_runtime()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.squareup.wire.FieldEncoding) self).value;
        return i0;
    }

    /** rawProtoAdapter()Lcom/squareup/wire/q; */
    public static Object rawProtoAdapter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.FieldEncoding$b.a;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    o0 = api.com.squareup.wire.q.BYTES;
                    block = 9; continue;
                case 5:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 6:
                    o0 = api.com.squareup.wire.q.FIXED64;
                    block = 9; continue;
                case 7:
                    o0 = api.com.squareup.wire.q.FIXED32;
                    block = 9; continue;
                case 8:
                    o0 = api.com.squareup.wire.q.UINT64;
                case 9:
                    return o0;
            }
        }
    }
}
