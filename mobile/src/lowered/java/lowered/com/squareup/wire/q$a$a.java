package lowered.com.squareup.wire;

/** com.squareup.wire.q$a$a */
public final class q$a$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.squareup.wire.d.LENGTH_DELIMITED;
        o1 = api.java.lang.Void.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        ((api.com.squareup.wire.q) self).$init(o0, o1);
        return;
    }

    /** a(Lcom/squareup/wire/t;)Ljava/lang/Void; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "reader";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = "Operation not supported.";
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** b(Lcom/squareup/wire/u;Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "value";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        arg2 = "Operation not supported.";
        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** c(Lcom/squareup/wire/w;Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "writer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = "value";
        api.kotlin.jvm.internal.p.g(arg2, arg1);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        arg2 = "Operation not supported.";
        ((api.java.lang.IllegalStateException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** d(Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = "Operation not supported.";
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** decode(Lcom/squareup/wire/t;)Ljava/lang/Object; */
    public static Object decode(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.squareup.wire.q$a$a) self).a(arg1);
        return arg1;
    }

    /** e(Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = "Operation not supported.";
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V */
    public static void encode(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        ((api.com.squareup.wire.q$a$a) self).b(arg1, arg2);
        return;
    }

    /** encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V */
    public static void encode$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Void.class);
        ((api.com.squareup.wire.q$a$a) self).c(arg1, arg2);
        return;
    }

    /** encodedSize(Ljava/lang/Object;)I */
    public static int encodedSize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        arg1 = ((api.com.squareup.wire.q$a$a) self).d(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        return iA1;
    }

    /** redact(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object redact(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        arg1 = ((api.com.squareup.wire.q$a$a) self).e(arg1);
        return arg1;
    }
}
