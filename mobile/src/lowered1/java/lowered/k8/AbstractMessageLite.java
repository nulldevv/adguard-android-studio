package lowered.k8;

/** AbstractMessageLite.java (k8.a) */
public final class AbstractMessageLite {
    public int e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.k8.AbstractMessageLite) self).e = i0;
        return;
    }

    /** g()Lk8/w; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k8.UninitializedMessageException.$allocate();
        ((api.k8.UninitializedMessageException) o0).$init(self);
        return o0;
    }

    /** h(Ljava/io/OutputStream;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.k8.MessageLite) self).c();
        i1 = api.k8.CodedOutputStream.v(i0);
        i1 = i1 + i0;
        i1 = api.k8.CodedOutputStream.u(i1);
        arg1 = api.k8.CodedOutputStream.J(arg1, i1);
        ((api.k8.CodedOutputStream) arg1).o0(i0);
        ((api.k8.MessageLite) self).f(arg1);
        ((api.k8.CodedOutputStream) arg1).I();
        return;
    }
}
