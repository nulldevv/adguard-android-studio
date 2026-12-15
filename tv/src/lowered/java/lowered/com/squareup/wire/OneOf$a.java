package lowered.com.squareup.wire;

/** OneOf.kt (com.squareup.wire.o$a) */
public final class OneOf$a {
    public int tag;
    /** Lcom/squareup/wire/q; */
    public Object adapter;
    public String declaredName;
    public boolean redacted;
    public String jsonName;

    /** a()Lcom/squareup/wire/q; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.OneOf$a) self).adapter;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getDeclaredName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.OneOf$a) self).declaredName;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getJsonName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.OneOf$a) self).jsonName;
        return o0;
    }

    /** d()Z */
    public static int getRedacted(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.squareup.wire.OneOf$a) self).redacted;
        return i0;
    }

    /** e()I */
    public static int getTag(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.squareup.wire.OneOf$a) self).tag;
        return i0;
    }
}
