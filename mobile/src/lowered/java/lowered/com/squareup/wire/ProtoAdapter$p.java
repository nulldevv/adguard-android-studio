package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.r$p) */
public final class ProtoAdapter$p {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.Value";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object reader) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.Intrinsics.g(reader, o0);
                    l0 = ((api.com.squareup.wire.ProtoReader) reader).e();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.com.squareup.wire.ProtoReader) reader).j();
                    i4 = -1;
                    if (i3 == i4) { block = 10; continue; }
                case 2:
                    switch (i3) {
                        case 1: block = 9; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                    }
                case 3:
                    ((api.com.squareup.wire.ProtoReader) reader).s();
                    block = 1; continue;
                case 4:
                    o2 = api.com.squareup.wire.q.STRUCT_LIST;
                    o2 = ((api.com.squareup.wire.q) o2).decode(reader);
                    block = 1; continue;
                case 5:
                    o2 = api.com.squareup.wire.q.STRUCT_MAP;
                    o2 = ((api.com.squareup.wire.q) o2).decode(reader);
                    block = 1; continue;
                case 6:
                    o2 = api.com.squareup.wire.q.BOOL;
                    o2 = ((api.com.squareup.wire.q) o2).decode(reader);
                    block = 1; continue;
                case 7:
                    o2 = api.com.squareup.wire.q.STRING;
                    o2 = ((api.com.squareup.wire.q) o2).decode(reader);
                    block = 1; continue;
                case 8:
                    o2 = api.com.squareup.wire.q.DOUBLE;
                    o2 = ((api.com.squareup.wire.q) o2).decode(reader);
                    block = 1; continue;
                case 9:
                    o2 = api.com.squareup.wire.q.STRUCT_NULL;
                    o2 = ((api.com.squareup.wire.q) o2).decode(reader);
                    block = 1; continue;
                case 10:
                    ((api.com.squareup.wire.ProtoReader) reader).f(l0);
                    return o2;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object writer, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    i1 = 1;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, arg2);
                    block = 12; continue;
                case 2:
                    i0 = (arg2 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.squareup.wire.q.DOUBLE;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg2).doubleValue());
                    arg2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    i1 = 2;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, arg2);
                    block = 12; continue;
                case 4:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.squareup.wire.q.STRING;
                    i1 = 3;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, arg2);
                    block = 12; continue;
                case 6:
                    i0 = (arg2 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.squareup.wire.q.BOOL;
                    i1 = 4;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, arg2);
                    block = 12; continue;
                case 8:
                    i0 = (arg2 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    i1 = 5;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, arg2);
                    block = 12; continue;
                case 10:
                    i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    i1 = 6;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(writer, i1, arg2);
                case 12:
                    return;
                case 13:
                    writer = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "unexpected struct value: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) writer).$init(arg2);
                    throw (Throwable) writer;
            }
        }
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode2(Object self, Object writer, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    i1 = 1;
                    ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, arg2);
                    block = 12; continue;
                case 2:
                    i0 = (arg2 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.squareup.wire.q.DOUBLE;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg2).doubleValue());
                    arg2 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    i1 = 2;
                    ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, arg2);
                    block = 12; continue;
                case 4:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.squareup.wire.q.STRING;
                    i1 = 3;
                    ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, arg2);
                    block = 12; continue;
                case 6:
                    i0 = (arg2 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.squareup.wire.q.BOOL;
                    i1 = 4;
                    ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, arg2);
                    block = 12; continue;
                case 8:
                    i0 = (arg2 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    i1 = 5;
                    ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, arg2);
                    block = 12; continue;
                case 10:
                    i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    i1 = 6;
                    ((api.com.squareup.wire.q) o0).encodeWithTag2(writer, i1, arg2);
                case 12:
                    return;
                case 13:
                    writer = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "unexpected struct value: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) writer).$init(arg2);
                    throw (Throwable) writer;
            }
        }
    }

    /** encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V */
    public static void encodeWithTag(Object self, Object writer, int tag, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (value != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.q) self).getFieldEncoding();
                    ((api.com.squareup.wire.ProtoWriter) writer).f(tag, o0);
                    tag = ((api.com.squareup.wire.ProtoAdapter$p) self).encodedSize(value);
                    ((api.com.squareup.wire.ProtoWriter) writer).g(tag);
                    ((api.com.squareup.wire.ProtoAdapter$p) self).encode(writer, value);
                    block = 3; continue;
                case 2:
                    ((api.com.squareup.wire.q) self).encodeWithTag3(writer, tag, value);
                case 3:
                    return;
            }
        }
    }

    /** encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V */
    public static void encodeWithTag2(Object self, Object writer, int tag, Object value) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.g(writer, o0);
                    if (value != null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.squareup.wire.ReverseProtoWriter) writer).getByteCount();
                    ((api.com.squareup.wire.ProtoAdapter$p) self).encode2(writer, value);
                    iA3 = ((api.com.squareup.wire.ReverseProtoWriter) writer).getByteCount();
                    iA3 = iA3 - i0;
                    ((api.com.squareup.wire.ReverseProtoWriter) writer).o(iA3);
                    value = ((api.com.squareup.wire.q) self).getFieldEncoding();
                    ((api.com.squareup.wire.ReverseProtoWriter) writer).m(tag, value);
                    block = 3; continue;
                case 2:
                    ((api.com.squareup.wire.q) self).encodeWithTag4(writer, tag, value);
                case 3:
                    return;
            }
        }
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    i1 = 1;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.squareup.wire.q.DOUBLE;
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    i1 = 2;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.squareup.wire.q.STRING;
                    i1 = 3;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.squareup.wire.q.BOOL;
                    i1 = 4;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    i1 = 5;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                    block = 12; continue;
                case 10:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    i1 = 6;
                    iA1 = ((api.com.squareup.wire.q) o0).encodedSizeWithTag(i1, arg1);
                case 12:
                    return iA1;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unexpected struct value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** encodedSizeWithTag(ILjava/lang/Object;)I */
    public static int encodedSizeWithTag(Object self, int tag, Object value) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value != null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.com.squareup.wire.ProtoAdapter$p) self).encodedSize(value);
                    o0 = api.com.squareup.wire.ProtoWriter.b;
                    tag = ((api.com.squareup.wire.ProtoWriter$a) o0).g(tag);
                    i0 = ((api.com.squareup.wire.ProtoWriter$a) o0).h(iA2);
                    tag = tag + i0;
                    tag = tag + iA2;
                    return tag;
                case 2:
                    tag = ((api.com.squareup.wire.q) self).encodedSizeWithTag2(tag, value);
                    return tag;
            }
        }
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    arg1 = ((api.com.squareup.wire.q) o0).redact(arg1);
                    block = 12; continue;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Number ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 6:
                    i0 = (arg1 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    arg1 = ((api.com.squareup.wire.q) o0).redact(arg1);
                    block = 12; continue;
                case 10:
                    i0 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    arg1 = ((api.com.squareup.wire.q) o0).redact(arg1);
                case 12:
                    return arg1;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "unexpected struct value: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
