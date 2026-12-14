package lowered.com.squareup.wire;

/** com.squareup.wire.r$o */
public final class r$o {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.NullValue";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/lang/Void; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    iA1 = ((api.com.squareup.wire.t) arg1).q();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.java.io.IOException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "expected 0 but was ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.IOException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Lcom/squareup/wire/u;Ljava/lang/Void;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg2 = "writer";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA2 = 0;
        arg2 = null;
        ((api.com.squareup.wire.u) arg1).g(iA2);
        return;
    }

    /** c(Lcom/squareup/wire/w;Ljava/lang/Void;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg2 = "writer";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        iA2 = 0;
        arg2 = null;
        ((api.com.squareup.wire.w) arg1).o(iA2);
        return;
    }

    /** d(Lcom/squareup/wire/u;ILjava/lang/Void;)V */
    public static void d(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
        ((api.com.squareup.wire.u) arg1).f(arg2, o0);
        ((api.com.squareup.wire.r$o) self).b(arg1, arg3);
        return;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.r$o) self).a(arg1);
        return arg1;
    }

    /** e(Lcom/squareup/wire/w;ILjava/lang/Void;)V */
    public static void e(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.com.squareup.wire.r$o) self).c(arg1, arg3);
        arg3 = ((api.com.squareup.wire.q) self).getFieldEncoding$wire_runtime();
        ((api.com.squareup.wire.w) arg1).m(arg2, arg3);
        return;
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        ((api.com.squareup.wire.r$o) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        ((api.com.squareup.wire.r$o) self).c(arg1, arg2);
        return;
    }

    /** encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V */
    public static void encodeWithTag(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Void.class);
        ((api.com.squareup.wire.r$o) self).d(arg1, arg2, arg3);
        return;
    }

    /** encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V */
    public static void encodeWithTag$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Void.class);
        ((api.com.squareup.wire.r$o) self).e(arg1, arg2, arg3);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        iA1 = ((api.com.squareup.wire.r$o) self).f(arg1);
        return iA1;
    }

    /** encodedSizeWithTag(ILjava/lang/Object;)I */
    public static int encodedSizeWithTag(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        arg1 = ((api.com.squareup.wire.r$o) self).g(arg1, arg2);
        return arg1;
    }

    /** f(Ljava/lang/Void;)I */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        arg1 = api.com.squareup.wire.u.b;
        i0 = 0;
        o0 = null;
        iA1 = ((api.com.squareup.wire.u$a) arg1).h(i0);
        return iA1;
    }

    /** g(ILjava/lang/Void;)I */
    public static int g(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        iA2 = ((api.com.squareup.wire.r$o) self).f(arg2);
        o0 = api.com.squareup.wire.u.b;
        arg1 = ((api.com.squareup.wire.u$a) o0).g(arg1);
        iA2 = ((api.com.squareup.wire.u$a) o0).h(iA2);
        arg1 = arg1 + iA2;
        return arg1;
    }

    /** h(Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object h(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        arg1 = ((api.com.squareup.wire.r$o) self).h(arg1);
        return arg1;
    }
}
