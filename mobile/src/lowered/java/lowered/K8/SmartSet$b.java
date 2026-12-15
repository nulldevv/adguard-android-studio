package lowered.K8;

/** SmartSet.kt (K8.g$b) */
public final class SmartSet$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.K8.SmartSet$b) self).$init();
        return;
    }

    /** a()LK8/g; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K8.SmartSet.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K8.SmartSet) o0).$init(o1);
        return o0;
    }

    /** b(Ljava/util/Collection;)LK8/g; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "set";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.K8.SmartSet.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K8.SmartSet) o0).$init(o1);
        ((api.java.util.AbstractCollection) o0).addAll(arg1);
        return o0;
    }
}
