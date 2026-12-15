package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.r$n) */
public final class ProtoAdapter$n {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.Struct";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/util/Map; */
    public static Object a(Object self, Object reader) throws Throwable {
        Object o0 = null, o3 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0;
        long l1 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.Intrinsics.g(reader, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    l1 = ((api.com.squareup.wire.ProtoReader) reader).e();
                case 1:
                    i3 = ((api.com.squareup.wire.ProtoReader) reader).j();
                    i4 = -1;
                    if (i3 == i4) { block = 13; continue; }
                case 2:
                    i5 = 1;
                    if (i3 == i5) { block = 4; continue; }
                case 3:
                    ((api.com.squareup.wire.ProtoReader) reader).s();
                    block = 1; continue;
                case 4:
                    l6 = ((api.com.squareup.wire.ProtoReader) reader).e();
                    i3 = 0;
                    o3 = null;
                    o8 = o3;
                case 5:
                    i9 = ((api.com.squareup.wire.ProtoReader) reader).j();
                    if (i9 == i4) { block = 11; continue; }
                case 6:
                    if (i9 == i5) { block = 10; continue; }
                case 7:
                    i10 = 2;
                    if (i9 == i10) { block = 9; continue; }
                case 8:
                    ((api.com.squareup.wire.ProtoReader) reader).p(i9);
                    block = 5; continue;
                case 9:
                    o8 = api.com.squareup.wire.q.STRUCT_VALUE;
                    o8 = ((api.com.squareup.wire.q) o8).decode(reader);
                    block = 5; continue;
                case 10:
                    o3 = api.com.squareup.wire.q.STRING;
                    o3 = ((api.com.squareup.wire.q) o3).decode(reader);
                    block = 5; continue;
                case 11:
                    ((api.com.squareup.wire.ProtoReader) reader).f(l6);
                    if (o3 == null) { block = 1; continue; }
                case 12:
                    ((api.java.util.Map) o0).put(o3, o8);
                    block = 1; continue;
                case 13:
                    ((api.com.squareup.wire.ProtoReader) reader).f(l1);
                    return o0;
            }
        }
    }

    /** b(Lcom/squareup/wire/u;Ljava/util/Map;)V */
    public static void b(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i0 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (value != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    value = ((api.java.util.Map) value).entrySet();
                    value = ((api.java.util.Set) value).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) value).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) value).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o2 = api.com.squareup.wire.q.STRING;
                    i3 = 1;
                    i4 = ((api.com.squareup.wire.q) o2).encodedSizeWithTag(i3, o1);
                    o5 = api.com.squareup.wire.q.STRUCT_VALUE;
                    i6 = 2;
                    i7 = ((api.com.squareup.wire.q) o5).encodedSizeWithTag(i6, o0);
                    i4 = i4 + i7;
                    o7 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
                    ((api.com.squareup.wire.ProtoWriter) writer).f(i3, o7);
                    ((api.com.squareup.wire.ProtoWriter) writer).g(i4);
                    ((api.com.squareup.wire.q) o2).encodeWithTag(writer, i3, o1);
                    ((api.com.squareup.wire.q) o5).encodeWithTag(writer, i6, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** c(Lcom/squareup/wire/w;Ljava/util/Map;)V */
    public static void c(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (value != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    value = ((api.java.util.Map) value).entrySet();
                    i0 = 0;
                    o0 = null;
                    o1 = new api.java.util.Map$Entry[i0];
                    value = ((api.java.util.Collection) value).toArray(o1);
                    value = bridge.Runtime.cast(value, api.java.util.Map$Entry[].class);
                    api.f7.i.i0(value);
                    i1 = java.lang.reflect.Array.getLength(value);
                case 3:
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) value)[i0];
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    i4 = ((api.com.squareup.wire.ReverseProtoWriter) writer).getByteCount();
                    o5 = api.com.squareup.wire.q.STRUCT_VALUE;
                    i6 = 2;
                    ((api.com.squareup.wire.q) o5).encodeWithTag2(writer, i6, o2);
                    o2 = api.com.squareup.wire.q.STRING;
                    i5 = 1;
                    ((api.com.squareup.wire.q) o2).encodeWithTag2(writer, i5, o3);
                    i2 = ((api.com.squareup.wire.ReverseProtoWriter) writer).getByteCount();
                    i2 = i2 - i4;
                    ((api.com.squareup.wire.ReverseProtoWriter) writer).o(i2);
                    o2 = api.com.squareup.wire.FieldEncoding.LENGTH_DELIMITED;
                    ((api.com.squareup.wire.ReverseProtoWriter) writer).m(i5, o2);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** d(Ljava/util/Map;)I */
    public static int d(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (value != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    value = ((api.java.util.Map) value).entrySet();
                    value = ((api.java.util.Set) value).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) value).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o3 = api.com.squareup.wire.q.STRING;
                    i4 = 1;
                    i2 = ((api.com.squareup.wire.q) o3).encodedSizeWithTag(i4, o2);
                    o3 = api.com.squareup.wire.q.STRUCT_VALUE;
                    i5 = 2;
                    i1 = ((api.com.squareup.wire.q) o3).encodedSizeWithTag(i5, o1);
                    i2 = i2 + i1;
                    o1 = api.com.squareup.wire.ProtoWriter.b;
                    i3 = ((api.com.squareup.wire.ProtoWriter$a) o1).g(i4);
                    i1 = ((api.com.squareup.wire.ProtoWriter$a) o1).h(i2);
                    i3 = i3 + i1;
                    i3 = i3 + i2;
                    i0 = i0 + i3;
                    block = 3; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.ProtoAdapter$n) self).a(arg1);
        return arg1;
    }

    /** e(Ljava/util/Map;)Ljava/util/Map; */
    public static Object e(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i1 = ((api.java.util.Map) value).size();
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashMap) o0).$init(i1);
                    value = ((api.java.util.Map) value).entrySet();
                    value = ((api.java.lang.Iterable) value).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) value).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = api.com.squareup.wire.q.STRUCT_VALUE;
                    o1 = ((api.com.squareup.wire.q) o3).redact(o1);
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        ((api.com.squareup.wire.ProtoAdapter$n) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
        ((api.com.squareup.wire.ProtoAdapter$n) self).c(arg1, arg2);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        iA1 = ((api.com.squareup.wire.ProtoAdapter$n) self).d(arg1);
        return iA1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        arg1 = ((api.com.squareup.wire.ProtoAdapter$n) self).e(arg1);
        return arg1;
    }
}
