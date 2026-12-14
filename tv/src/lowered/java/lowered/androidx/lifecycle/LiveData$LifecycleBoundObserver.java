package lowered.androidx.lifecycle;

/** androidx.lifecycle.LiveData$LifecycleBoundObserver */
public final class LiveData$LifecycleBoundObserver {
    /** Landroidx/lifecycle/LifecycleOwner; */
    public Object mOwner;
    /** Landroidx/lifecycle/LiveData; */
    public Object this$0;

    /** <init>(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).this$0 = arg1;
        ((api.androidx.lifecycle.LiveData$ObserverWrapper) self).$init(arg1, arg3);
        ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).mOwner = arg2;
        return;
    }

    /** detachObserver()V */
    public static void detachObserver(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).mOwner;
        o0 = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
        ((api.androidx.lifecycle.Lifecycle) o0).removeObserver(self);
        return;
    }

    /** isAttachedTo(Landroidx/lifecycle/LifecycleOwner;)Z */
    public static int isAttachedTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).mOwner;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).mOwner;
                    arg1 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    arg1 = ((api.androidx.lifecycle.Lifecycle) arg1).getCurrentState();
                    arg2 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).this$0;
                    arg2 = ((api.androidx.lifecycle.LiveData$ObserverWrapper) self).mObserver;
                    ((api.androidx.lifecycle.LiveData) arg1).removeObserver(arg2);
                    return;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == arg1) { block = 5; continue; }
                case 4:
                    iA2 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).shouldBeActive();
                    ((api.androidx.lifecycle.LiveData$ObserverWrapper) self).activeStateChanged(iA2);
                    arg2 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).mOwner;
                    arg2 = ((api.androidx.lifecycle.LifecycleOwner) arg2).getLifecycle();
                    arg2 = ((api.androidx.lifecycle.Lifecycle) arg2).getCurrentState();
                    o0 = arg2;
                    arg2 = arg1;
                    arg1 = o0;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** shouldBeActive()Z */
    public static int shouldBeActive(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.lifecycle.LiveData$LifecycleBoundObserver) self).mOwner;
        o0 = ((api.androidx.lifecycle.LifecycleOwner) o0).getLifecycle();
        o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
        o1 = api.androidx.lifecycle.Lifecycle$State.STARTED;
        i0 = ((api.androidx.lifecycle.Lifecycle$State) o0).isAtLeast(o1);
        return i0;
    }
}
