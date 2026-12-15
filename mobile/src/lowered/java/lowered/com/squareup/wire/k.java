package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.k) */
public final class k {
    /** Lcom/squareup/wire/q; */
    public Object keyAdapter;
    /** Lcom/squareup/wire/q; */
    public Object valueAdapter;

    /** <init>(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)V */
    public static void initialize(Object self, Object keyAdapter, Object valueAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = "keyAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(keyAdapter, o0);
        o0 = "valueAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(valueAdapter, o0);
        o0 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
        o1 = api.java.util.Map$Entry.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = ((api.com.squareup.wire.q) valueAdapter).getSyntax();
        i3 = 0;
        o3 = null;
        ((api.com.squareup.wire.q) self).$init(o0, o1, o3, o2);
        ((api.com.squareup.wire.k) self).keyAdapter = keyAdapter;
        ((api.com.squareup.wire.k) self).valueAdapter = valueAdapter;
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/util/Map$Entry; */
    public static Object a(Object self, Object reader) throws Throwable {
        Object o0 = null;
        o0 = "reader";
        api.kotlin.jvm.internal.Intrinsics.g(reader, o0);
        reader = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) reader).$init();
        throw (Throwable) reader;
    }

    /** b(Lcom/squareup/wire/u;Ljava/util/Map$Entry;)V */
    public static void b(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "writer";
        api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.com.squareup.wire.k) self).keyAdapter;
        o1 = ((api.java.util.Map$Entry) value).getKey();
        i2 = 1;
        ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i2, o1);
        o0 = ((api.com.squareup.wire.k) self).valueAdapter;
        i1 = 2;
        value = ((api.java.util.Map$Entry) value).getValue();
        ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, value);
        return;
    }

    /** c(Lcom/squareup/wire/w;Ljava/util/Map$Entry;)V */
    public static void c(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "writer";
        api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.com.squareup.wire.k) self).valueAdapter;
        o1 = ((api.java.util.Map$Entry) value).getValue();
        i2 = 2;
        ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i2, o1);
        o0 = ((api.com.squareup.wire.k) self).keyAdapter;
        i1 = 1;
        value = ((api.java.util.Map$Entry) value).getKey();
        ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, value);
        return;
    }

    /** d(Ljava/util/Map$Entry;)I */
    public static int d(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        o0 = ((api.com.squareup.wire.k) self).keyAdapter;
        o1 = ((api.java.util.Map$Entry) value).getKey();
        i2 = 1;
        i0 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i2, o1);
        o1 = ((api.com.squareup.wire.k) self).valueAdapter;
        i2 = 2;
        value = ((api.java.util.Map$Entry) value).getValue();
        iA1 = ((api.com.squareup.wire.q) o1).encodedSizeWithTag(i2, value);
        i0 = i0 + iA1;
        return i0;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.k) self).a(arg1);
        return arg1;
    }

    /** e()Lcom/squareup/wire/q; */
    public static Object getKeyAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.k) self).keyAdapter;
        return o0;
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
        ((api.com.squareup.wire.k) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
        ((api.com.squareup.wire.k) self).c(arg1, arg2);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        iA1 = ((api.com.squareup.wire.k) self).d(arg1);
        return iA1;
    }

    /** f()Lcom/squareup/wire/q; */
    public static Object getValueAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.k) self).valueAdapter;
        return o0;
    }

    /** g(Ljava/util/Map$Entry;)Ljava/util/Map$Entry; */
    public static Object g(Object self, Object value) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        value = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) value).$init();
        throw (Throwable) value;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        arg1 = ((api.com.squareup.wire.k) self).g(arg1);
        return arg1;
    }
}
