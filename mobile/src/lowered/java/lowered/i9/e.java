package lowered.i9;

/** i9.e */
public final class e {

    /** <init>(Ljava/io/IOException;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.RuntimeException) self).$init$2(arg1);
        return;
    }

    /** a()Ljava/io/IOException; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Throwable) self).getCause();
        o0 = bridge.Runtime.cast(o0, api.java.io.IOException.class);
        return o0;
    }
}
