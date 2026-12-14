package lowered.p6;

/** p6.e */
public final class e {
    /** Lb6/v; */
    public Object a;

    /** <init>(Lb6/v;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = ((api.b6.v) arg1).e();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p6.e) self).a = arg1;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Missing primary primitive.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.p6.e) self).a;
        o0 = ((api.b6.v) o0).e();
        o0 = ((api.b6.v$c) o0).g();
        o0 = bridge.Runtime.cast(o0, api.b6.z.class);
        arg1 = ((api.b6.z) o0).a(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/io/InputStream;[B)Ljava/io/InputStream; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.p6.c.$allocate();
        o1 = ((api.p6.e) self).a;
        ((api.p6.c) o0).$init(o1, arg1, arg2);
        return o0;
    }
}
