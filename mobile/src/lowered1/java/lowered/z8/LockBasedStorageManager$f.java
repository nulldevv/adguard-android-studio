package lowered.z8;

/** LockBasedStorageManager.java (z8.f$f) */
public abstract class LockBasedStorageManager$f {
    /** Lz8/f$f; */
    public static Object a;

    /** a(Ljava/lang/Throwable;)Ljava/lang/RuntimeException; */
    public abstract Object a(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.z8.LockBasedStorageManager$f$a.$allocate();
        ((api.z8.LockBasedStorageManager$f$a) o0).$init();
        api.z8.LockBasedStorageManager$f.a = o0;
        return;
    }
}
