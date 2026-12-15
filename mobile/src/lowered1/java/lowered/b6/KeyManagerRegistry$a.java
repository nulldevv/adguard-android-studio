package lowered.b6;

/** KeyManagerRegistry.java (b6.j$a) */
public final class KeyManagerRegistry$a {
    /** Lj6/d; */
    public Object a;

    /** <init>(Lj6/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.b6.KeyManagerRegistry$a) self).a = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Class;)Lb6/h; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.b6.KeyManagerImpl.$allocate();
                        o1 = ((api.b6.KeyManagerRegistry$a) self).a;
                        ((api.b6.KeyManagerImpl) o0).$init(o1, arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "Primitive type not supported";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Lb6/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.b6.KeyManagerImpl.$allocate();
        o1 = ((api.b6.KeyManagerRegistry$a) self).a;
        o2 = ((api.j6.KeyTypeManager) o1).b();
        ((api.b6.KeyManagerImpl) o0).$init(o1, o2);
        return o0;
    }

    /** c()Ljava/lang/Class; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeyManagerRegistry$a) self).a;
        o0 = ((api.java.lang.Object) o0).$getClass();
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b6.KeyManagerRegistry$a) self).a;
        o0 = ((api.j6.KeyTypeManager) o0).i();
        return o0;
    }
}
