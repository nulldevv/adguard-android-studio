package lowered.com.fasterxml.jackson.datatype.jdk8;

/** com.fasterxml.jackson.datatype.jdk8.WrappedIOException */
public final class WrappedIOException {
    public static final long serialVersionUID = 1L;

    /** <init>(Ljava/io/IOException;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.RuntimeException) self).$init$2(arg1);
        return;
    }

    /** getCause()Ljava/io/IOException; */
    public static Object getCause(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Throwable) self).$parent$getCause();
        o0 = bridge.Runtime.cast(o0, api.java.io.IOException.class);
        return o0;
    }

    /** getCause()Ljava/lang/Throwable; */
    public static Object getCause$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.datatype.jdk8.WrappedIOException) self).getCause();
        return o0;
    }
}
