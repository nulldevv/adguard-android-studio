package lowered.androidx.lifecycle;

/** androidx.lifecycle.Lifecycle */
public abstract class Lifecycle {
    /** Ljava/util/concurrent/atomic/AtomicReference; */
    public Object internalScopeRef;

    /** addObserver(Landroidx/lifecycle/LifecycleObserver;)V */
    public abstract void addObserver(Object arg1);

    /** getCurrentState()Landroidx/lifecycle/Lifecycle$State; */
    public abstract Object getCurrentState();

    /** removeObserver(Landroidx/lifecycle/LifecycleObserver;)V */
    public abstract void removeObserver(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
        ((api.java.util.concurrent.atomic.AtomicReference) o0).$init();
        ((api.androidx.lifecycle.Lifecycle) self).internalScopeRef = o0;
        return;
    }

    /** getInternalScopeRef()Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object getInternalScopeRef(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.Lifecycle) self).internalScopeRef;
        return o0;
    }

    /** setInternalScopeRef(Ljava/util/concurrent/atomic/AtomicReference;)V */
    public static void setInternalScopeRef(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.lifecycle.Lifecycle) self).internalScopeRef = arg1;
        return;
    }
}
