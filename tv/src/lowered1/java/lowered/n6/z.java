package lowered.n6;

/** _CollectionsJvm.kt (n6.z) */
public final class z {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.ReversedViews$y) self).$init();
        return;
    }

    /** X(Ljava/util/List;)V */
    public static void X(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        api.java.util.Collections.reverse(arg1);
        return;
    }
}
