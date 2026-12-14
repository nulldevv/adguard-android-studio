package lowered.com.squareup.wire;

/** com.squareup.wire.q */
public abstract class q {
    /** Lcom/squareup/wire/q; */
    public static Object BOOL;
    /** Lcom/squareup/wire/q; */
    public static Object BOOL_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object BYTES;
    /** Lcom/squareup/wire/q; */
    public static Object BYTES_VALUE;
    /** Lcom/squareup/wire/q$a; */
    public static Object Companion;
    /** Lcom/squareup/wire/q; */
    public static Object DOUBLE;
    /** Lcom/squareup/wire/q; */
    public static Object DOUBLE_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object DOUBLE_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object DURATION;
    /** Lcom/squareup/wire/q; */
    public static Object EMPTY;
    /** Lcom/squareup/wire/q; */
    public static Object FIXED32;
    /** Lcom/squareup/wire/q; */
    public static Object FIXED32_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object FIXED64;
    /** Lcom/squareup/wire/q; */
    public static Object FIXED64_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object FLOAT;
    /** Lcom/squareup/wire/q; */
    public static Object FLOAT_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object FLOAT_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object INSTANT;
    /** Lcom/squareup/wire/q; */
    public static Object INT32;
    /** Lcom/squareup/wire/q; */
    public static Object INT32_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object INT32_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object INT64;
    /** Lcom/squareup/wire/q; */
    public static Object INT64_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object INT64_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object SFIXED32;
    /** Lcom/squareup/wire/q; */
    public static Object SFIXED32_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object SFIXED64;
    /** Lcom/squareup/wire/q; */
    public static Object SFIXED64_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object SINT32;
    /** Lcom/squareup/wire/q; */
    public static Object SINT32_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object SINT64;
    /** Lcom/squareup/wire/q; */
    public static Object SINT64_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object STRING;
    /** Lcom/squareup/wire/q; */
    public static Object STRING_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object STRUCT_LIST;
    /** Lcom/squareup/wire/q; */
    public static Object STRUCT_MAP;
    /** Lcom/squareup/wire/q; */
    public static Object STRUCT_NULL;
    /** Lcom/squareup/wire/q; */
    public static Object STRUCT_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object UINT32;
    /** Lcom/squareup/wire/q; */
    public static Object UINT32_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object UINT32_VALUE;
    /** Lcom/squareup/wire/q; */
    public static Object UINT64;
    /** Lcom/squareup/wire/q; */
    public static Object UINT64_ARRAY;
    /** Lcom/squareup/wire/q; */
    public static Object UINT64_VALUE;
    /** Lcom/squareup/wire/d; */
    public Object fieldEncoding;
    /** Ljava/lang/Object; */
    public Object identity;
    /** Lcom/squareup/wire/q; */
    public Object packedAdapter;
    /** Lcom/squareup/wire/q; */
    public Object repeatedAdapter;
    public String sourceFile;
    /** Lcom/squareup/wire/y; */
    public Object syntax;
    /** Lkotlin/reflect/KClass; */
    public Object type;
    public String typeUrl;

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public abstract Object decode$(Object arg1);

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public abstract void encode$(Object arg1, Object arg2);

    /** encodedSize(Ljava/lang/Object;)I */
    public abstract int encodedSize(Object arg1);

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object redact(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.q$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.squareup.wire.q$a) o0).$init(o1);
                    api.com.squareup.wire.q.Companion = o0;
                    o0 = api.com.squareup.wire.r.a();
                    api.com.squareup.wire.q.BOOL = o0;
                    o1 = api.com.squareup.wire.r.j();
                    api.com.squareup.wire.q.INT32 = o1;
                    o2 = api.com.squareup.wire.g.$allocate();
                    ((api.com.squareup.wire.g) o2).$init(o1);
                    api.com.squareup.wire.q.INT32_ARRAY = o2;
                    o2 = api.com.squareup.wire.r.u();
                    api.com.squareup.wire.q.UINT32 = o2;
                    o3 = api.com.squareup.wire.g.$allocate();
                    ((api.com.squareup.wire.g) o3).$init(o2);
                    api.com.squareup.wire.q.UINT32_ARRAY = o3;
                    o3 = api.com.squareup.wire.r.n();
                    api.com.squareup.wire.q.SINT32 = o3;
                    o4 = api.com.squareup.wire.g.$allocate();
                    ((api.com.squareup.wire.g) o4).$init(o3);
                    api.com.squareup.wire.q.SINT32_ARRAY = o4;
                    o3 = api.com.squareup.wire.r.f();
                    api.com.squareup.wire.q.FIXED32 = o3;
                    o4 = api.com.squareup.wire.g.$allocate();
                    ((api.com.squareup.wire.g) o4).$init(o3);
                    api.com.squareup.wire.q.FIXED32_ARRAY = o4;
                    o3 = api.com.squareup.wire.r.l();
                    api.com.squareup.wire.q.SFIXED32 = o3;
                    o4 = api.com.squareup.wire.g.$allocate();
                    ((api.com.squareup.wire.g) o4).$init(o3);
                    api.com.squareup.wire.q.SFIXED32_ARRAY = o4;
                    o3 = api.com.squareup.wire.r.k();
                    api.com.squareup.wire.q.INT64 = o3;
                    o4 = api.com.squareup.wire.j.$allocate();
                    ((api.com.squareup.wire.j) o4).$init(o3);
                    api.com.squareup.wire.q.INT64_ARRAY = o4;
                    o4 = api.com.squareup.wire.r.v();
                    api.com.squareup.wire.q.UINT64 = o4;
                    o5 = api.com.squareup.wire.j.$allocate();
                    ((api.com.squareup.wire.j) o5).$init(o4);
                    api.com.squareup.wire.q.UINT64_ARRAY = o5;
                    o5 = api.com.squareup.wire.r.o();
                    api.com.squareup.wire.q.SINT64 = o5;
                    o6 = api.com.squareup.wire.j.$allocate();
                    ((api.com.squareup.wire.j) o6).$init(o5);
                    api.com.squareup.wire.q.SINT64_ARRAY = o6;
                    o5 = api.com.squareup.wire.r.g();
                    api.com.squareup.wire.q.FIXED64 = o5;
                    o6 = api.com.squareup.wire.j.$allocate();
                    ((api.com.squareup.wire.j) o6).$init(o5);
                    api.com.squareup.wire.q.FIXED64_ARRAY = o6;
                    o5 = api.com.squareup.wire.r.m();
                    api.com.squareup.wire.q.SFIXED64 = o5;
                    o6 = api.com.squareup.wire.j.$allocate();
                    ((api.com.squareup.wire.j) o6).$init(o5);
                    api.com.squareup.wire.q.SFIXED64_ARRAY = o6;
                    o5 = api.com.squareup.wire.r.h();
                    api.com.squareup.wire.q.FLOAT = o5;
                    o6 = api.com.squareup.wire.e.$allocate();
                    ((api.com.squareup.wire.e) o6).$init(o5);
                    api.com.squareup.wire.q.FLOAT_ARRAY = o6;
                    o6 = api.com.squareup.wire.r.c();
                    api.com.squareup.wire.q.DOUBLE = o6;
                    o7 = api.com.squareup.wire.a.$allocate();
                    ((api.com.squareup.wire.a) o7).$init(o6);
                    api.com.squareup.wire.q.DOUBLE_ARRAY = o7;
                    o7 = api.com.squareup.wire.r.b();
                    api.com.squareup.wire.q.BYTES = o7;
                    o8 = api.com.squareup.wire.r.p();
                    api.com.squareup.wire.q.STRING = o8;
                    o9 = api.com.squareup.wire.r.e();
                    api.com.squareup.wire.q.EMPTY = o9;
                    o9 = api.com.squareup.wire.r.r();
                    api.com.squareup.wire.q.STRUCT_MAP = o9;
                    o9 = api.com.squareup.wire.r.q();
                    api.com.squareup.wire.q.STRUCT_LIST = o9;
                    o9 = api.com.squareup.wire.r.s();
                    api.com.squareup.wire.q.STRUCT_NULL = o9;
                    o9 = api.com.squareup.wire.r.t();
                    api.com.squareup.wire.q.STRUCT_VALUE = o9;
                    o9 = "type.googleapis.com/google.protobuf.DoubleValue";
                    o6 = api.com.squareup.wire.r.w(o6, o9);
                    api.com.squareup.wire.q.DOUBLE_VALUE = o6;
                    o6 = "type.googleapis.com/google.protobuf.FloatValue";
                    o5 = api.com.squareup.wire.r.w(o5, o6);
                    api.com.squareup.wire.q.FLOAT_VALUE = o5;
                    o5 = "type.googleapis.com/google.protobuf.Int64Value";
                    o3 = api.com.squareup.wire.r.w(o3, o5);
                    api.com.squareup.wire.q.INT64_VALUE = o3;
                    o3 = "type.googleapis.com/google.protobuf.UInt64Value";
                    o3 = api.com.squareup.wire.r.w(o4, o3);
                    api.com.squareup.wire.q.UINT64_VALUE = o3;
                    o3 = "type.googleapis.com/google.protobuf.Int32Value";
                    o1 = api.com.squareup.wire.r.w(o1, o3);
                    api.com.squareup.wire.q.INT32_VALUE = o1;
                    o1 = "type.googleapis.com/google.protobuf.UInt32Value";
                    o1 = api.com.squareup.wire.r.w(o2, o1);
                    api.com.squareup.wire.q.UINT32_VALUE = o1;
                    o1 = "type.googleapis.com/google.protobuf.BoolValue";
                    o0 = api.com.squareup.wire.r.w(o0, o1);
                    api.com.squareup.wire.q.BOOL_VALUE = o0;
                    o0 = "type.googleapis.com/google.protobuf.StringValue";
                    o0 = api.com.squareup.wire.r.w(o8, o0);
                    api.com.squareup.wire.q.STRING_VALUE = o0;
                    o0 = "type.googleapis.com/google.protobuf.BytesValue";
                    o0 = api.com.squareup.wire.r.w(o7, o0);
                    api.com.squareup.wire.q.BYTES_VALUE = o0;
                case 1:
                    try {
                        o0 = api.com.squareup.wire.r.d();
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.squareup.wire.q$a$a.$allocate();
                    ((api.com.squareup.wire.q$a$a) o0).$init();
                case 4:
                    api.com.squareup.wire.q.DURATION = o0;
                case 5:
                    try {
                        o0 = api.com.squareup.wire.r.i();
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = api.com.squareup.wire.q$a$a.$allocate();
                    ((api.com.squareup.wire.q$a$a) o0).$init();
                case 8:
                    api.com.squareup.wire.q.INSTANT = o0;
                    return;
            }
        }
    }

    /** <init>(Lcom/squareup/wire/d;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.A6.a.e(arg2);
        ((api.com.squareup.wire.q) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = api.A6.a.e(arg2);
        o0 = api.com.squareup.wire.y.PROTO_2;
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        arg2 = api.A6.a.e(arg2);
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o3 = api.A6.a.e(arg2);
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o3 = api.A6.a.e(arg2);
        o1 = self;
        o2 = arg1;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        o7 = arg6;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        o1 = api.com.squareup.wire.y.PROTO_2;
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, o1);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.com.squareup.wire.y.PROTO_2;
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        o0 = "fieldEncoding";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void initialize$10(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fieldEncoding";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "syntax";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.com.squareup.wire.q) self).fieldEncoding = arg1;
                    ((api.com.squareup.wire.q) self).type = arg2;
                    ((api.com.squareup.wire.q) self).typeUrl = arg3;
                    ((api.com.squareup.wire.q) self).syntax = arg4;
                    ((api.com.squareup.wire.q) self).identity = arg5;
                    ((api.com.squareup.wire.q) self).sourceFile = arg6;
                    iA2 = (self instanceof api.com.squareup.wire.p ? 1 : 0);
                    iA3 = 0;
                    arg3 = null;
                    if (iA2 != 0) { block = 4; continue; }
                case 1:
                    iA4 = (self instanceof api.com.squareup.wire.v ? 1 : 0);
                    if (iA4 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg4 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    if (arg1 != arg4) { block = 5; continue; }
                case 4:
                    arg1 = arg3;
                    block = 8; continue;
                case 5:
                    arg1 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    if (arg1 == arg4) { block = 7; continue; }
                case 6:
                    arg1 = api.com.squareup.wire.p.$allocate();
                    ((api.com.squareup.wire.p) arg1).$init(self);
                    block = 8; continue;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Unable to pack a length-delimited type.";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    ((api.com.squareup.wire.q) self).packedAdapter = arg1;
                    iA1 = (self instanceof api.com.squareup.wire.v ? 1 : 0);
                    if (iA1 != 0) { block = 12; continue; }
                case 9:
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg3 = api.com.squareup.wire.v.$allocate();
                    ((api.com.squareup.wire.v) arg3).$init(self);
                case 12:
                    ((api.com.squareup.wire.q) self).repeatedAdapter = arg3;
                    return;
            }
        }
    }

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$11(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 16;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o7 = o1;
                    block = 3; continue;
                case 2:
                    o7 = arg5;
                case 3:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o8 = o1;
                    block = 6; continue;
                case 5:
                    o8 = arg6;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.com.squareup.wire.q) o2).$init(o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** get(Lcom/squareup/wire/m;)Lcom/squareup/wire/q; */
    public static Object get(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).a(arg1);
        return arg1;
    }

    /** get(Ljava/lang/Class;)Lcom/squareup/wire/q; */
    public static Object get$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).b(arg1);
        return arg1;
    }

    /** get(Ljava/lang/String;)Lcom/squareup/wire/q; */
    public static Object get$3(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).c(arg1);
        return arg1;
    }

    /** get(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q; */
    public static Object get$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).d(arg1, arg2);
        return arg1;
    }

    /** newEnumAdapter(Ljava/lang/Class;)Lcom/squareup/wire/c; */
    public static Object newEnumAdapter(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).e(arg1);
        return arg1;
    }

    /** newMapAdapter(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q; */
    public static Object newMapAdapter(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).f(arg1, arg2);
        return arg1;
    }

    /** newMessageAdapter(Ljava/lang/Class;)Lcom/squareup/wire/q; */
    public static Object newMessageAdapter(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).g(arg1);
        return arg1;
    }

    /** newMessageAdapter(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q; */
    public static Object newMessageAdapter$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).h(arg1, arg2);
        return arg1;
    }

    /** newMessageAdapter(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q; */
    public static Object newMessageAdapter$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).i(arg1, arg2, arg3);
        return arg1;
    }

    /** newMessageAdapter(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q; */
    public static Object newMessageAdapter$4(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.squareup.wire.q.Companion;
        arg1 = ((api.com.squareup.wire.q$a) o0).j(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** asPacked()Lcom/squareup/wire/q; */
    public static Object asPacked(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.q) self).fieldEncoding;
                    o1 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    if (o0 == o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.q) self).packedAdapter;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "Can\'t create a packed adapter from a packed or repeated adapter.";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Unable to pack a length-delimited type.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** asRepeated()Lcom/squareup/wire/q; */
    public static Object asRepeated(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.q) self).repeatedAdapter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = "Can\'t create a repeated adapter from a repeated or packed adapter.";
                    ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** decode(Lh8/d;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "source";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.com.squareup.wire.t.$allocate();
        ((api.com.squareup.wire.t) o0).$init(arg1);
        arg1 = ((api.com.squareup.wire.q) self).decode(o0);
        return arg1;
    }

    /** decode(Lh8/e;)Ljava/lang/Object; */
    public static Object decode$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "bytes";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.h8.b.$allocate();
        ((api.h8.b) o0).$init();
        arg1 = ((api.h8.b) o0).U0(arg1);
        arg1 = ((api.com.squareup.wire.q) self).decode$2(arg1);
        return arg1;
    }

    /** decode(Ljava/io/InputStream;)Ljava/lang/Object; */
    public static Object decode$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "stream";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.h8.g.e(arg1);
        arg1 = api.h8.g.b(arg1);
        arg1 = ((api.com.squareup.wire.q) self).decode$2(arg1);
        return arg1;
    }

    /** decode([B)Ljava/lang/Object; */
    public static Object decode$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "bytes";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.h8.b.$allocate();
        ((api.h8.b) o0).$init();
        arg1 = ((api.h8.b) o0).V0(arg1);
        arg1 = ((api.com.squareup.wire.q) self).decode$2(arg1);
        return arg1;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.com.squareup.wire.s.$allocate();
        ((api.com.squareup.wire.s) o0).$init(self, arg2);
        ((api.com.squareup.wire.w) arg1).j(o0);
        return;
    }

    /** encode(Lh8/c;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "sink";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.com.squareup.wire.w.$allocate();
        ((api.com.squareup.wire.w) o0).$init();
        ((api.com.squareup.wire.q) self).encode$2(o0, arg2);
        ((api.com.squareup.wire.w) o0).n(arg1);
        return;
    }

    /** encode(Ljava/io/OutputStream;Ljava/lang/Object;)V */
    public static void encode$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "stream";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.h8.g.d(arg1);
        arg1 = api.h8.g.a(arg1);
        ((api.com.squareup.wire.q) self).encode$3(arg1, arg2);
        ((api.h8.c) arg1).v();
        return;
    }

    /** encode(Ljava/lang/Object;)[B */
    public static Object encode$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.h8.b.$allocate();
        ((api.h8.b) o0).$init();
        ((api.com.squareup.wire.q) self).encode$3(o0, arg1);
        arg1 = ((api.h8.b) o0).v0();
        return arg1;
    }

    /** encodeByteString(Ljava/lang/Object;)Lh8/e; */
    public static Object encodeByteString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.h8.b.$allocate();
        ((api.h8.b) o0).$init();
        ((api.com.squareup.wire.q) self).encode$3(o0, arg1);
        arg1 = ((api.h8.b) o0).D0();
        return arg1;
    }

    /** encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V */
    public static void encodeWithTag(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    ((api.com.squareup.wire.u) arg1).f(arg2, o0);
                    oA2 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    o0 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    if (oA2 != o0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.squareup.wire.q) self).encodedSize(arg3);
                    ((api.com.squareup.wire.u) arg1).g(arg2);
                case 3:
                    ((api.com.squareup.wire.q) self).encode(arg1, arg3);
                case 4:
                    return;
            }
        }
    }

    /** encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V */
    public static void encodeWithTag$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "writer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    if (arg3 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    o1 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.squareup.wire.w) arg1).c();
                    ((api.com.squareup.wire.q) self).encode$2(arg1, arg3);
                    iA3 = ((api.com.squareup.wire.w) arg1).c();
                    iA3 = iA3 - i0;
                    ((api.com.squareup.wire.w) arg1).o(iA3);
                    block = 4; continue;
                case 3:
                    ((api.com.squareup.wire.q) self).encode$2(arg1, arg3);
                case 4:
                    arg3 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    ((api.com.squareup.wire.w) arg1).m(arg2, arg3);
                case 5:
                    return;
            }
        }
    }

    /** encodedSizeWithTag(ILjava/lang/Object;)I */
    public static int encodedSizeWithTag(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 2:
                    iA2 = ((api.com.squareup.wire.q) self).encodedSize(arg2);
                    o0 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
                    o1 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.com.squareup.wire.u.b;
                    i0 = ((api.com.squareup.wire.u$a) o0).h(iA2);
                    iA2 = iA2 + i0;
                case 4:
                    o0 = api.com.squareup.wire.u.b;
                    arg1 = ((api.com.squareup.wire.u$a) o0).g(arg1);
                    arg1 = arg1 + iA2;
                case 5:
                    return arg1;
            }
        }
    }

    /** getFieldEncoding$wire_runtime()Lcom/squareup/wire/d; */
    public static Object getFieldEncoding$wire_runtime(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).fieldEncoding;
        return o0;
    }

    /** getIdentity()Ljava/lang/Object; */
    public static Object getIdentity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).identity;
        return o0;
    }

    /** getPackedAdapter$wire_runtime()Lcom/squareup/wire/q; */
    public static Object getPackedAdapter$wire_runtime(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).packedAdapter;
        return o0;
    }

    /** getRepeatedAdapter$wire_runtime()Lcom/squareup/wire/q; */
    public static Object getRepeatedAdapter$wire_runtime(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).repeatedAdapter;
        return o0;
    }

    /** getSourceFile()Ljava/lang/String; */
    public static Object getSourceFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).sourceFile;
        return o0;
    }

    /** getSyntax()Lcom/squareup/wire/y; */
    public static Object getSyntax(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).syntax;
        return o0;
    }

    /** getType()Lkotlin/reflect/KClass; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).type;
        return o0;
    }

    /** getTypeUrl()Ljava/lang/String; */
    public static Object getTypeUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.squareup.wire.q) self).typeUrl;
        return o0;
    }

    /** isStruct$wire_runtime()Z */
    public static int isStruct$wire_runtime(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.squareup.wire.q.STRUCT_MAP;
                    i0 = api.kotlin.jvm.internal.p.a(self, o0);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = api.com.squareup.wire.q.STRUCT_LIST;
                    i0 = api.kotlin.jvm.internal.p.a(self, o0);
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = api.com.squareup.wire.q.STRUCT_VALUE;
                    i0 = api.kotlin.jvm.internal.p.a(self, o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.com.squareup.wire.q.STRUCT_NULL;
                    i0 = api.kotlin.jvm.internal.p.a(self, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** toString(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object $toString(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.String.valueOf(arg1);
        return arg1;
    }

    /** tryDecode(Lcom/squareup/wire/t;Ljava/util/List;)V */
    public static void tryDecode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "destination";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = ((api.com.squareup.wire.t) arg1).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.squareup.wire.q) self).decode(arg1);
                    ((api.java.util.List) arg2).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** withLabel$wire_runtime(Lcom/squareup/wire/A$a;)Lcom/squareup/wire/q; */
    public static Object withLabel$wire_runtime(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "label";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.com.squareup.wire.A$a) arg1).isRepeated();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.com.squareup.wire.A$a) arg1).isPacked();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.squareup.wire.q) self).asPacked();
                    block = 5; continue;
                case 3:
                    arg1 = ((api.com.squareup.wire.q) self).asRepeated();
                    block = 5; continue;
                case 4:
                    arg1 = self;
                case 5:
                    return arg1;
            }
        }
    }
}
