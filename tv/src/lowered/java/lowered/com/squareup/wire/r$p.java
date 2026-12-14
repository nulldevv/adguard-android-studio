package lowered.com.squareup.wire;

/** com.squareup.wire.r$p */
public final class r$p {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.Value";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l0 = ((api.com.squareup.wire.t) arg1).e();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.com.squareup.wire.t) arg1).j();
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
                    ((api.com.squareup.wire.t) arg1).s();
                    block = 1; continue;
                case 4:
                    o2 = api.com.squareup.wire.q.STRUCT_LIST;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    block = 1; continue;
                case 5:
                    o2 = api.com.squareup.wire.q.STRUCT_MAP;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    block = 1; continue;
                case 6:
                    o2 = api.com.squareup.wire.q.BOOL;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    block = 1; continue;
                case 7:
                    o2 = api.com.squareup.wire.q.STRING;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    block = 1; continue;
                case 8:
                    o2 = api.com.squareup.wire.q.DOUBLE;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    block = 1; continue;
                case 9:
                    o2 = api.com.squareup.wire.q.STRUCT_NULL;
                    o2 = ((api.com.squareup.wire.q) o2).decode(arg1);
                    block = 1; continue;
                case 10:
                    ((api.com.squareup.wire.t) arg1).f(l0);
                    return o2;
            }
        }
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    i1 = 1;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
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
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                    block = 12; continue;
                case 4:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.squareup.wire.q.STRING;
                    i1 = 3;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                    block = 12; continue;
                case 6:
                    i0 = (arg2 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.squareup.wire.q.BOOL;
                    i1 = 4;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                    block = 12; continue;
                case 8:
                    i0 = (arg2 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>";
                    api.kotlin.jvm.internal.p.d(arg2, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    i1 = 5;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                    block = 12; continue;
                case 10:
                    i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    i1 = 6;
                    ((api.com.squareup.wire.q) o0).encodeWithTag(arg1, i1, arg2);
                case 12:
                    return;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "unexpected struct value: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    i1 = 1;
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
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
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
                    block = 12; continue;
                case 4:
                    i0 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.squareup.wire.q.STRING;
                    i1 = 3;
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
                    block = 12; continue;
                case 6:
                    i0 = (arg2 instanceof api.java.lang.Boolean ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.squareup.wire.q.BOOL;
                    i1 = 4;
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
                    block = 12; continue;
                case 8:
                    i0 = (arg2 instanceof api.java.util.Map ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>";
                    api.kotlin.jvm.internal.p.d(arg2, o1);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    i1 = 5;
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
                    block = 12; continue;
                case 10:
                    i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    i1 = 6;
                    ((api.com.squareup.wire.q) o0).encodeWithTag$2(arg1, i1, arg2);
                case 12:
                    return;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "unexpected struct value: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V */
    public static void encodeWithTag(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    ((api.com.squareup.wire.u) arg1).f(arg2, o0);
                    arg2 = ((api.com.squareup.wire.r$p) self).encodedSize(arg3);
                    ((api.com.squareup.wire.u) arg1).g(arg2);
                    ((api.com.squareup.wire.r$p) self).encode(arg1, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.squareup.wire.q) self).$parent$encodeWithTag(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V */
    public static void encodeWithTag$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.squareup.wire.w) arg1).c();
                    ((api.com.squareup.wire.r$p) self).encode$2(arg1, arg3);
                    iA3 = ((api.com.squareup.wire.w) arg1).c();
                    iA3 = iA3 - i0;
                    ((api.com.squareup.wire.w) arg1).o(iA3);
                    arg3 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    ((api.com.squareup.wire.w) arg1).m(arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.squareup.wire.q) self).$parent$encodeWithTag$2(arg1, arg2, arg3);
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
                    api.kotlin.jvm.internal.p.d(arg1, o1);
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
    public static int encodedSizeWithTag(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.com.squareup.wire.r$p) self).encodedSize(arg2);
                    o0 = api.com.squareup.wire.u.b;
                    arg1 = ((api.com.squareup.wire.u$a) o0).g(arg1);
                    i0 = ((api.com.squareup.wire.u$a) o0).h(iA2);
                    arg1 = arg1 + i0;
                    arg1 = arg1 + iA2;
                    return arg1;
                case 2:
                    arg1 = ((api.com.squareup.wire.q) self).$parent$encodedSizeWithTag(arg1, arg2);
                    return arg1;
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
                    api.kotlin.jvm.internal.p.d(arg1, o1);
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
