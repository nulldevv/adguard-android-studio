package lowered.androidx.lifecycle;

/** androidx.lifecycle.LifecycleRegistry$Companion */
public final class LifecycleRegistry$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.lifecycle.LifecycleRegistry$Companion) self).$init();
        return;
    }

    /** createUnsafe(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleRegistry; */
    public static Object createUnsafe(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = "owner";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.lifecycle.LifecycleRegistry.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.androidx.lifecycle.LifecycleRegistry) o0).$init(arg1, i1, o2);
        return o0;
    }

    /** min$lifecycle_runtime_release(Landroidx/lifecycle/Lifecycle$State;Landroidx/lifecycle/Lifecycle$State;)Landroidx/lifecycle/Lifecycle$State; */
    public static Object min$lifecycle_runtime_release(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state1";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Enum) arg2).compareTo(arg1);
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    arg1 = arg2;
                case 3:
                    return arg1;
            }
        }
    }
}
