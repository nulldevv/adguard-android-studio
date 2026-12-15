package lowered.f7;

/** _CollectionsJvm.kt (f7.z) */
public final class z {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.f7.ReversedViews$y) self).$init();
        return;
    }

    /** X(Ljava/util/List;)V */
    public static void X(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.java.util.Collections.reverse(arg1);
        return;
    }
}
