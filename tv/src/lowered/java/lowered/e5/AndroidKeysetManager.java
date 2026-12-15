package lowered.e5;

/** AndroidKeysetManager.java (e5.a) */
public final class AndroidKeysetManager {
    /** Ljava/lang/Object; */
    public static Object d;
    public static final String e = "a";
    /** LX4/q; */
    public Object a;
    /** LX4/a; */
    public Object b;
    /** LX4/o; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.e5.AndroidKeysetManager.d = o0;
        return;
    }

    /** <init>(Le5/a$b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.e5.SharedPrefKeysetWriter.$allocate();
        o1 = api.e5.AndroidKeysetManager$b.a(arg1);
        o2 = api.e5.AndroidKeysetManager$b.b(arg1);
        o3 = api.e5.AndroidKeysetManager$b.c(arg1);
        ((api.e5.SharedPrefKeysetWriter) o0).$init(o1, o2, o3);
        ((api.e5.AndroidKeysetManager) self).a = o0;
        o0 = api.e5.AndroidKeysetManager$b.d(arg1);
        ((api.e5.AndroidKeysetManager) self).b = o0;
        arg1 = api.e5.AndroidKeysetManager$b.e(arg1);
        ((api.e5.AndroidKeysetManager) self).c = arg1;
        return;
    }

    /** <init>(Le5/a$b;Le5/a$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.e5.AndroidKeysetManager) self).$init(arg1);
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.e5.AndroidKeysetManager.d;
        return o0;
    }

    /** b()Z */
    public static int b() throws Throwable {
        int i0 = 0;
        i0 = api.e5.AndroidKeysetManager.e();
        return i0;
    }

    /** c()Ljava/lang/String; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.e5.AndroidKeysetManager.e;
        return o0;
    }

    /** e()Z */
    public static int e() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** d()LX4/n; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.e5.AndroidKeysetManager) self).c;
                        o0 = ((api.X4.KeysetManager) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
