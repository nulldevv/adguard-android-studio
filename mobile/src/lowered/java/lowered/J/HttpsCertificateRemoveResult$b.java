package lowered.J;

/** HttpsCertificateRemoveResult.kt (J.g$b) */
public final class HttpsCertificateRemoveResult$b {
    public String systemStoragePath;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object systemStoragePath) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "systemStoragePath";
        api.kotlin.jvm.internal.Intrinsics.g(systemStoragePath, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Failed to find CA in system store by path: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(systemStoragePath);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        i1 = 0;
        o1 = null;
        ((api.J.HttpsCertificateRemoveResult) self).$init(o0, o1);
        ((api.J.HttpsCertificateRemoveResult$b) self).systemStoragePath = systemStoragePath;
        return;
    }
}
