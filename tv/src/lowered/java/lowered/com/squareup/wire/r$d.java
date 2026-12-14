package lowered.com.squareup.wire;

/** com.squareup.wire.r$d */
public final class r$d {

    /** <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "type.googleapis.com/google.protobuf.Empty";
        ((api.com.squareup.wire.q) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** a(Lcom/squareup/wire/t;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "reader";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    l0 = ((api.com.squareup.wire.t) arg1).e();
                case 1:
                    i2 = ((api.com.squareup.wire.t) arg1).j();
                    i3 = -1;
                    if (i2 == i3) { block = 3; continue; }
                case 2:
                    ((api.com.squareup.wire.t) arg1).p(i2);
                    block = 1; continue;
                case 3:
                    ((api.com.squareup.wire.t) arg1).f(l0);
                    return;
            }
        }
    }

    /** b(Lcom/squareup/wire/u;Lm6/E;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "value";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        return;
    }

    /** c(Lcom/squareup/wire/w;Lm6/E;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = "value";
        api.kotlin.jvm.internal.p.f(arg2, arg1);
        return;
    }

    /** d(Lm6/E;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        ((api.com.squareup.wire.r$d) self).a(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** e(Lm6/E;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        return;
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.m6.E.class);
        ((api.com.squareup.wire.r$d) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.m6.E.class);
        ((api.com.squareup.wire.r$d) self).c(arg1, arg2);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.m6.E.class);
        iA1 = ((api.com.squareup.wire.r$d) self).d(arg1);
        return iA1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.m6.E.class);
        ((api.com.squareup.wire.r$d) self).e(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
