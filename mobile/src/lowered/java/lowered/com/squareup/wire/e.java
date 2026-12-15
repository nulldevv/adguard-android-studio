package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.e) */
public final class e {
    /** Lcom/squareup/wire/q; */
    public Object originalAdapter;

    /** <init>(Lcom/squareup/wire/q;)V */
    public static void initialize(Object self, Object originalAdapter) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0;
        o0 = "originalAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(originalAdapter, o0);
        o2 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
        o0 = float[].class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o0);
        o5 = ((api.com.squareup.wire.q) originalAdapter).getSyntax();
        i0 = 0;
        o0 = null;
        o6 = new float[i0];
        i4 = 0;
        o4 = null;
        o1 = self;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6);
        ((api.com.squareup.wire.e) self).originalAdapter = originalAdapter;
        return;
    }

    /** a(Lcom/squareup/wire/t;)[F */
    public static Object a(Object self, Object reader) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "reader";
        api.kotlin.jvm.internal.Intrinsics.g(reader, o0);
        o0 = api.kotlin.jvm.internal.PrimitiveCompanionObjects$j.a;
        iA1 = ((api.com.squareup.wire.ProtoReader) reader).m();
        iA1 = Float.floatToRawIntBits(api.java.lang.Float.intBitsToFloat(iA1));
        i0 = 1;
        o0 = new float[i0];
        i1 = 0;
        o1 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(iA1);
        return o0;
    }

    /** b(Lcom/squareup/wire/u;[F)V */
    public static void b(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    i0 = java.lang.reflect.Array.getLength(value);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.squareup.wire.e) self).originalAdapter;
                    i3 = Float.floatToRawIntBits(((float[]) value)[i1]);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    ((api.com.squareup.wire.q) o2).encode(writer, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Lcom/squareup/wire/w;[F)V */
    public static void c(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    i0 = java.lang.reflect.Array.getLength(value);
                    i0 = i0 + -1;
                case 1:
                    i1 = -1;
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i1 = Float.floatToRawIntBits(((float[]) value)[i0]);
                    i1 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i1));
                    ((api.com.squareup.wire.ReverseProtoWriter) writer).h(i1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** d(Lcom/squareup/wire/u;I[F)V */
    public static void d(Object self, Object writer, int tag, Object value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (value == null) { block = 6; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(value);
                    i1 = 1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.squareup.wire.q) self).encodeWithTag3(writer, tag, value);
                case 6:
                    return;
            }
        }
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.e) self).a(arg1);
        return arg1;
    }

    /** e(Lcom/squareup/wire/w;I[F)V */
    public static void e(Object self, Object writer, int tag, Object value) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (value == null) { block = 6; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(value);
                    i1 = 1;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.squareup.wire.q) self).encodeWithTag4(writer, tag, value);
                case 6:
                    return;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, float[].class);
        ((api.com.squareup.wire.e) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, float[].class);
        ((api.com.squareup.wire.e) self).c(arg1, arg2);
        return;
    }

    /** encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V */
    public static void encodeWithTag(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, float[].class);
        ((api.com.squareup.wire.e) self).d(arg1, arg2, arg3);
        return;
    }

    /** encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V */
    public static void encodeWithTag$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, float[].class);
        ((api.com.squareup.wire.e) self).e(arg1, arg2, arg3);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, float[].class);
        iA1 = ((api.com.squareup.wire.e) self).f(arg1);
        return iA1;
    }

    /** encodedSizeWithTag(ILjava/lang/Object;)I */
    public static int encodedSizeWithTag(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, float[].class);
        arg1 = ((api.com.squareup.wire.e) self).g(arg1, arg2);
        return arg1;
    }

    /** f([F)I */
    public static int f(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    i0 = java.lang.reflect.Array.getLength(value);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.squareup.wire.e) self).originalAdapter;
                    i4 = Float.floatToRawIntBits(((float[]) value)[i1]);
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                    i3 = ((api.com.squareup.wire.q) o3).encodedSize(o4);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return i2;
            }
        }
    }

    /** g(I[F)I */
    public static int g(Object self, int tag, Object value) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == null) { block = 4; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(value);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    tag = ((api.com.squareup.wire.q) self).encodedSizeWithTag2(tag, value);
                    block = 5; continue;
                case 4:
                    tag = 0;
                    oA1 = null;
                case 5:
                    return tag;
            }
        }
    }

    /** h([F)[F */
    public static Object h(Object self, Object value) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(value, o0);
        iA1 = 0;
        value = null;
        value = new float[iA1];
        return value;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, float[].class);
        arg1 = ((api.com.squareup.wire.e) self).h(arg1);
        return arg1;
    }
}
