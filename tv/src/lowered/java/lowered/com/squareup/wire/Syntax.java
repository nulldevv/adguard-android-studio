package lowered.com.squareup.wire;

/** Syntax.kt (com.squareup.wire.y) */
public final class Syntax {
    /** Lu6/a; */
    public static Object $ENTRIES;
    /** [Lcom/squareup/wire/y; */
    public static Object[] $VALUES;
    /** Lcom/squareup/wire/y$a; */
    public static Object Companion;
    /** Lcom/squareup/wire/y; */
    public static Object PROTO_2;
    /** Lcom/squareup/wire/y; */
    public static Object PROTO_3;
    public String string;

    /** $values()[Lcom/squareup/wire/y; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.squareup.wire.Syntax.PROTO_2;
        o1 = api.com.squareup.wire.Syntax.PROTO_3;
        o0 = new api.com.squareup.wire.Syntax[] {(api.com.squareup.wire.Syntax) o0, (api.com.squareup.wire.Syntax) o1};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.Syntax.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "proto2";
        o3 = "PROTO_2";
        ((api.com.squareup.wire.Syntax) o0).$init(o3, i1, o2);
        api.com.squareup.wire.Syntax.PROTO_2 = o0;
        o0 = api.com.squareup.wire.Syntax.$allocate();
        i1 = 1;
        o2 = "proto3";
        o3 = "PROTO_3";
        ((api.com.squareup.wire.Syntax) o0).$init(o3, i1, o2);
        api.com.squareup.wire.Syntax.PROTO_3 = o0;
        o0 = api.com.squareup.wire.Syntax.$values();
        api.com.squareup.wire.Syntax.$VALUES = o0;
        o0 = api.u6.EnumEntries$b.a(o0);
        api.com.squareup.wire.Syntax.$ENTRIES = o0;
        o0 = api.com.squareup.wire.Syntax$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.Syntax$a) o0).$init(o1);
        api.com.squareup.wire.Syntax.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.squareup.wire.Syntax) self).string = arg3;
        return;
    }

    /** access$getString$p(Lcom/squareup/wire/y;)Ljava/lang/String; */
    public static Object access$getString$p(Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.Syntax) arg1).string;
        return arg1;
    }

    /** getEntries()Lu6/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.Syntax.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/squareup/wire/y; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.Syntax.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Syntax.class);
        return arg1;
    }

    /** values()[Lcom/squareup/wire/y; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.Syntax.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.Syntax[].class);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.Syntax) self).string;
        return o0;
    }
}
