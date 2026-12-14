package lowered.androidx.core.os;

/** androidx.core.os.OperationCanceledException */
public final class OperationCanceledException {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.os.OperationCanceledException) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "The operation has been canceled.";
        arg1 = api.androidx.core.util.ObjectsCompat.$toString(arg1, o0);
        ((api.java.lang.RuntimeException) self).$init(arg1);
        return;
    }
}
