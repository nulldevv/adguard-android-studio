package lowered.b6;

/** b6.y */
public final class y {
    /** Lb6/y; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.b6.y.$allocate();
        ((api.b6.y) o0).$init();
        api.b6.y.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lb6/y; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.b6.y.a;
        return o0;
    }

    /** b(Lb6/y;)Lb6/y; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "SecretKeyAccess is required";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
