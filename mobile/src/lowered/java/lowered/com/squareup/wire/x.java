package lowered.com.squareup.wire;

/** com.squareup.wire.x */
public final class x {
    /** Lcom/squareup/wire/x$a; */
    public static Object c;
    /** Ljava/lang/Class; */
    public Object a;
    /** Ljava/lang/reflect/Method; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.squareup.wire.x$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.squareup.wire.x$a) o0).$init(o1);
        api.com.squareup.wire.x.c = o0;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "javaType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.com.squareup.wire.y.PROTO_2;
        ((api.com.squareup.wire.x) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/squareup/wire/y;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "javaType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "syntax";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.s7.a.e(arg1);
        o1 = api.E6.d.d(arg1);
        ((api.com.squareup.wire.c) self).$init(o0, arg2, o1);
        ((api.com.squareup.wire.x) self).a = arg1;
        return;
    }

    /** a()Ljava/lang/reflect/Method; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.x) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.squareup.wire.x) self).a;
                    o1 = api.java.lang.Integer.TYPE;
                    o1 = new api.java.lang.Class[] {(api.java.lang.Class) o1};
                    o2 = "fromValue";
                    o0 = ((api.java.lang.Class) o0).getMethod(o2, o1);
                    ((api.com.squareup.wire.x) self).b = o0;
                    o1 = "also(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                case 2:
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.squareup.wire.x ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.squareup.wire.x.class);
                    arg1 = ((api.com.squareup.wire.q) arg1).getType();
                    o0 = ((api.com.squareup.wire.q) self).getType();
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** fromValue(I)Lcom/squareup/wire/z; */
    public static Object fromValue(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.com.squareup.wire.x) self).a();
        oA1 = api.java.lang.Integer.valueOf(arg1);
        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1};
        i1 = 0;
        o1 = null;
        oA1 = ((api.java.lang.reflect.Method) o0).invoke(o1, oA1);
        o0 = "null cannot be cast to non-null type E of com.squareup.wire.RuntimeEnumAdapter";
        api.kotlin.jvm.internal.p.e(oA1, o0);
        oA1 = bridge.Runtime.cast(oA1, api.com.squareup.wire.z.class);
        return oA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.squareup.wire.q) self).getType();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
