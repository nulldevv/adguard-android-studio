package lowered.E6;

/** OneOfBinding.kt (E6.i) */
public final class OneOfBinding {
    /** Ljava/lang/reflect/Field; */
    public Object messageField;
    /** Lcom/squareup/wire/o$a; */
    public Object key;
    public boolean writeIdentityValues;
    /** Ljava/lang/reflect/Field; */
    public Object builderField;

    /** <init>(Ljava/lang/reflect/Field;Ljava/lang/Class;Lcom/squareup/wire/o$a;Z)V */
    public static void initialize(Object self, Object messageField, Object builderType, Object key, int writeIdentityValues) throws Throwable {
        Object o0 = null;
        o0 = "messageField";
        api.kotlin.jvm.internal.Intrinsics.g(messageField, o0);
        o0 = "builderType";
        api.kotlin.jvm.internal.Intrinsics.g(builderType, o0);
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        ((api.E6.FieldOrOneOfBinding) self).$init();
        ((api.E6.OneOfBinding) self).messageField = messageField;
        ((api.E6.OneOfBinding) self).key = key;
        ((api.E6.OneOfBinding) self).writeIdentityValues = writeIdentityValues;
        messageField = ((api.java.lang.reflect.Field) messageField).getName();
        messageField = ((api.java.lang.Class) builderType).getDeclaredField(messageField);
        builderType = "getDeclaredField(...)";
        api.kotlin.jvm.internal.Intrinsics.f(messageField, builderType);
        ((api.E6.OneOfBinding) self).builderField = messageField;
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message.class);
        arg1 = ((api.E6.OneOfBinding) self).p(arg1);
        return arg1;
    }

    /** c()Ljava/lang/String; */
    public static Object getDeclaredName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.OneOfBinding) self).key;
        o0 = ((api.com.squareup.wire.OneOf$a) o0).getDeclaredName();
        return o0;
    }

    /** d(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        arg1 = ((api.E6.OneOfBinding) self).q(arg1);
        return arg1;
    }

    /** e()Lcom/squareup/wire/q; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.OneOfBinding) self).getKeyAdapter();
        o0 = bridge.Runtime.cast(o0, api.com.squareup.wire.q.class);
        return o0;
    }

    /** f()Lcom/squareup/wire/A$a; */
    public static Object getLabel(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.WireField$a.OPTIONAL;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.OneOfBinding) self).key;
        o0 = ((api.com.squareup.wire.OneOf$a) o0).getDeclaredName();
        return o0;
    }

    /** h()Z */
    public static int getRedacted(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.E6.OneOfBinding) self).key;
        i0 = ((api.com.squareup.wire.OneOf$a) o0).getRedacted();
        return i0;
    }

    /** i()Lcom/squareup/wire/q; */
    public static Object getSingleAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E6.OneOfBinding) self).key;
        o0 = ((api.com.squareup.wire.OneOf$a) o0).getAdapter();
        o1 = "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** j()I */
    public static int getTag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.E6.OneOfBinding) self).key;
        i0 = ((api.com.squareup.wire.OneOf$a) o0).getTag();
        return i0;
    }

    /** k()Ljava/lang/String; */
    public static Object getWireFieldJsonName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E6.OneOfBinding) self).key;
        o0 = ((api.com.squareup.wire.OneOf$a) o0).getJsonName();
        return o0;
    }

    /** l()Z */
    public static int isMap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** m()Z */
    public static int isMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E6.OneOfBinding) self).getSingleAdapter();
                    o0 = ((api.com.squareup.wire.q) o0).getType();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.s7.JvmClassMapping.c(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = api.com.squareup.wire.Message.class;
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        ((api.E6.OneOfBinding) self).s(arg1, arg2);
        return;
    }

    /** o(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.Message$a.class);
        ((api.E6.OneOfBinding) self).t(arg1, arg2);
        return;
    }

    /** p(Lcom/squareup/wire/m;)Ljava/lang/Object; */
    public static Object p(Object self, Object message) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.g(message, o0);
                    o0 = ((api.E6.OneOfBinding) self).messageField;
                    message = ((api.java.lang.reflect.Field) o0).get(message);
                    message = bridge.Runtime.cast(message, api.com.squareup.wire.OneOf.class);
                    if (message == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E6.OneOfBinding) self).key;
                    message = ((api.com.squareup.wire.OneOf) message).a(o0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    message = null;
                case 3:
                    return message;
            }
        }
    }

    /** q(Lcom/squareup/wire/m$a;)Ljava/lang/Object; */
    public static Object q(Object self, Object builder) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
                    o0 = ((api.E6.OneOfBinding) self).builderField;
                    builder = ((api.java.lang.reflect.Field) o0).get(builder);
                    builder = bridge.Runtime.cast(builder, api.com.squareup.wire.OneOf.class);
                    if (builder == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E6.OneOfBinding) self).key;
                    builder = ((api.com.squareup.wire.OneOf) builder).a(o0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    builder = null;
                case 3:
                    return builder;
            }
        }
    }

    /** r()Ljava/lang/Void; */
    public static Object getKeyAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "not a map";
        o1 = ((api.java.lang.Object) o1).$toString();
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** s(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void s(Object self, Object builder, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        o0 = ((api.E6.OneOfBinding) self).builderField;
        o1 = api.com.squareup.wire.OneOf.$allocate();
        o2 = ((api.E6.OneOfBinding) self).key;
        o3 = "null cannot be cast to non-null type com.squareup.wire.OneOf.Key<kotlin.Any>";
        api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
        api.kotlin.jvm.internal.Intrinsics.d(value);
        ((api.com.squareup.wire.OneOf) o1).$init(o2, value);
        ((api.java.lang.reflect.Field) o0).set(builder, o1);
        return;
    }

    /** t(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V */
    public static void t(Object self, Object builder, Object value) throws Throwable {
        Object o0 = null;
        o0 = "builder";
        api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        ((api.E6.OneOfBinding) self).s(builder, value);
        return;
    }
}
