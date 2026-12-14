package lowered.com.squareup.wire;

/** com.squareup.wire.c */
public abstract class c {

    /** fromValue(I)Lcom/squareup/wire/z; */
    public abstract Object fromValue(int arg1);

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.A6.a.e(arg1);
        o1 = api.com.squareup.wire.y.PROTO_2;
        arg1 = api.M5.d.d(arg1);
        ((api.com.squareup.wire.c) self).$init(o0, o1, arg1);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/squareup/wire/y;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.A6.a.e(arg1);
        arg1 = api.M5.d.d(arg1);
        ((api.com.squareup.wire.c) self).$init(o0, arg2, arg1);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/squareup/wire/y;Lcom/squareup/wire/z;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg1 = api.A6.a.e(arg1);
        ((api.com.squareup.wire.c) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Lkotlin/reflect/KClass;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.com.squareup.wire.y.PROTO_2;
        o1 = api.A6.a.b(arg1);
        o1 = api.M5.d.d(o1);
        ((api.com.squareup.wire.c) self).$init(arg1, o0, o1);
        return;
    }

    /** <init>(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.A6.a.b(arg1);
        o0 = api.M5.d.d(o0);
        ((api.com.squareup.wire.c) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Lcom/squareup/wire/z;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o2 = api.com.squareup.wire.d.VARINT;
        i4 = 0;
        o4 = null;
        o1 = self;
        o3 = arg1;
        o5 = arg2;
        o6 = arg3;
        ((api.com.squareup.wire.q) o1).$init(o2, o3, o4, o5, o6);
        return;
    }

    /** decode(Lcom/squareup/wire/t;)Lcom/squareup/wire/z; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    iA1 = ((api.com.squareup.wire.t) arg1).q();
                    o0 = ((api.com.squareup.wire.c) self).fromValue(iA1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.com.squareup.wire.q$b.$allocate();
                    o1 = ((api.com.squareup.wire.q) self).getType();
                    ((api.com.squareup.wire.q$b) o0).$init(iA1, o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.c) self).decode(arg1);
        return arg1;
    }

    /** encode(Lcom/squareup/wire/u;Lcom/squareup/wire/z;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        iA2 = ((api.com.squareup.wire.z) arg2).getValue();
        ((api.com.squareup.wire.u) arg1).g(iA2);
        return;
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.squareup.wire.z.class);
        ((api.com.squareup.wire.c) self).encode(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Lcom/squareup/wire/z;)V */
    public static void encode$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        iA2 = ((api.com.squareup.wire.z) arg2).getValue();
        ((api.com.squareup.wire.w) arg1).o(iA2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$4(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.squareup.wire.z.class);
        ((api.com.squareup.wire.c) self).encode$2(arg1, arg2);
        return;
    }

    /** encodedSize(Lcom/squareup/wire/z;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.com.squareup.wire.u.b;
        iA1 = ((api.com.squareup.wire.z) arg1).getValue();
        iA1 = ((api.com.squareup.wire.u$a) o0).h(iA1);
        return iA1;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.z.class);
        iA1 = ((api.com.squareup.wire.c) self).encodedSize(arg1);
        return iA1;
    }

    /** redact(Lcom/squareup/wire/z;)Lcom/squareup/wire/z; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) arg1).$init();
        throw (Throwable) arg1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.z.class);
        arg1 = ((api.com.squareup.wire.c) self).redact(arg1);
        return arg1;
    }
}
