package lowered.androidx.activity.result;

/** androidx.activity.result.ActivityResultRegistry$LifecycleContainer */
public final class ActivityResultRegistry$LifecycleContainer {
    /** Landroidx/lifecycle/Lifecycle; */
    public Object mLifecycle;
    /** Ljava/util/ArrayList; */
    public Object mObservers;

    /** <init>(Landroidx/lifecycle/Lifecycle;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mLifecycle = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mObservers = arg1;
        return;
    }

    /** addObserver(Landroidx/lifecycle/LifecycleEventObserver;)V */
    public static void addObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mLifecycle;
        ((api.androidx.lifecycle.Lifecycle) o0).addObserver(arg1);
        o0 = ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mObservers;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** clearObservers()V */
    public static void clearObservers(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mObservers;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.LifecycleEventObserver.class);
                    o2 = ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mLifecycle;
                    ((api.androidx.lifecycle.Lifecycle) o2).removeObserver(o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) self).mObservers;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }
}
