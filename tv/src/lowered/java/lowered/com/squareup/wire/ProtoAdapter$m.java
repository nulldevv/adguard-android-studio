package lowered.com.squareup.wire;

/** ProtoAdapter.kt (com.squareup.wire.r$m) */
public final class ProtoAdapter$m {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.ListValue";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/util/List; */
    public static Object a(Object self, Object reader) throws Throwable {
        Object o0 = null, o3 = null;
        int i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.Intrinsics.f(reader, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    l1 = ((api.com.squareup.wire.ProtoReader) reader).e();
                case 1:
                    i3 = ((api.com.squareup.wire.ProtoReader) reader).j();
                    i4 = -1;
                    if (i3 == i4) { block = 5; continue; }
                case 2:
                    i4 = 1;
                    if (i3 == i4) { block = 4; continue; }
                case 3:
                    ((api.com.squareup.wire.ProtoReader) reader).s();
                    block = 1; continue;
                case 4:
                    o3 = api.com.squareup.wire.q.STRUCT_VALUE;
                    o3 = ((api.com.squareup.wire.q) o3).decode(reader);
                    ((api.java.util.List) o0).add(o3);
                    block = 1; continue;
                case 5:
                    ((api.com.squareup.wire.ProtoReader) reader).f(l1);
                    return o0;
            }
        }
    }

    /** b(Lcom/squareup/wire/u;Ljava/util/List;)V */
    public static void b(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.f(writer, o0);
                    if (value != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    value = ((api.java.util.List) value).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) value).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) value).next();
                    o1 = api.com.squareup.wire.q.STRUCT_VALUE;
                    i2 = 1;
                    ((api.com.squareup.wire.q) o1).encodeWithTag(writer, i2, o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** c(Lcom/squareup/wire/w;Ljava/util/List;)V */
    public static void c(Object self, Object writer, Object value) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.Intrinsics.f(writer, o0);
                    if (value != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.List) value).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 3:
                    i2 = -1;
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o2 = api.com.squareup.wire.q.STRUCT_VALUE;
                    o3 = ((api.java.util.List) value).get(i0);
                    ((api.com.squareup.wire.q) o2).encodeWithTag2(writer, i1, o3);
                    i0 = i0 + -1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** d(Ljava/util/List;)I */
    public static int d(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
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
                    value = ((api.java.util.List) value).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) value).next();
                    o2 = api.com.squareup.wire.q.STRUCT_VALUE;
                    i3 = 1;
                    i1 = ((api.com.squareup.wire.q) o2).encodedSizeWithTag(i3, o1);
                    i0 = i0 + i1;
                    block = 3; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.ProtoAdapter$m) self).a(arg1);
        return arg1;
    }

    /** e(Ljava/util/List;)Ljava/util/List; */
    public static Object e(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(value, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    value = ((api.java.lang.Iterable) value).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) value).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) value).next();
                    o2 = api.com.squareup.wire.q.STRUCT_VALUE;
                    o1 = ((api.com.squareup.wire.q) o2).redact(o1);
                    ((api.java.util.Collection) o0).add(o1);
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
        arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
        ((api.com.squareup.wire.ProtoAdapter$m) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
        ((api.com.squareup.wire.ProtoAdapter$m) self).c(arg1, arg2);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        iA1 = ((api.com.squareup.wire.ProtoAdapter$m) self).d(arg1);
        return iA1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        arg1 = ((api.com.squareup.wire.ProtoAdapter$m) self).e(arg1);
        return arg1;
    }
}
