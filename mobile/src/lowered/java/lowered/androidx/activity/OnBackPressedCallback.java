package lowered.androidx.activity;

/** OnBackPressedCallback.kt (androidx.activity.OnBackPressedCallback) */
public abstract class OnBackPressedCallback {
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object cancellables;
    /** Lt7/a; */
    public Object enabledChangedCallback;
    public boolean isEnabled;

    /** handleOnBackPressed()V */
    public abstract void handleOnBackPressed();

    /** <init>(Z)V */
    public static void initialize(Object self, int enabled) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.OnBackPressedCallback) self).isEnabled = enabled;
        oA1 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
        ((api.java.util.concurrent.CopyOnWriteArrayList) oA1).$init();
        ((api.androidx.activity.OnBackPressedCallback) self).cancellables = oA1;
        return;
    }

    /** addCancellable(Landroidx/activity/Cancellable;)V */
    public static void addCancellable(Object self, Object cancellable) throws Throwable {
        Object o0 = null;
        o0 = "cancellable";
        api.kotlin.jvm.internal.Intrinsics.g(cancellable, o0);
        o0 = ((api.androidx.activity.OnBackPressedCallback) self).cancellables;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(cancellable);
        return;
    }

    /** getEnabledChangedCallback$activity_release()Lt7/a; */
    public static Object getEnabledChangedCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.activity.OnBackPressedCallback) self).enabledChangedCallback;
        return o0;
    }

    /** handleOnBackCancelled()V */
    public static void handleOnBackCancelled(Object self) throws Throwable {
        return;
    }

    /** handleOnBackProgressed(Landroidx/activity/BackEventCompat;)V */
    public static void handleOnBackProgressed(Object self, Object backEvent) throws Throwable {
        Object o0 = null;
        o0 = "backEvent";
        api.kotlin.jvm.internal.Intrinsics.g(backEvent, o0);
        return;
    }

    /** handleOnBackStarted(Landroidx/activity/BackEventCompat;)V */
    public static void handleOnBackStarted(Object self, Object backEvent) throws Throwable {
        Object o0 = null;
        o0 = "backEvent";
        api.kotlin.jvm.internal.Intrinsics.g(backEvent, o0);
        return;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.OnBackPressedCallback) self).isEnabled;
        return i0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.OnBackPressedCallback) self).cancellables;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.activity.Cancellable.class);
                    ((api.androidx.activity.Cancellable) o1).cancel();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeCancellable(Landroidx/activity/Cancellable;)V */
    public static void removeCancellable(Object self, Object cancellable) throws Throwable {
        Object o0 = null;
        o0 = "cancellable";
        api.kotlin.jvm.internal.Intrinsics.g(cancellable, o0);
        o0 = ((api.androidx.activity.OnBackPressedCallback) self).cancellables;
        ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(cancellable);
        return;
    }

    /** setEnabled(Z)V */
    public static void setIsEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.OnBackPressedCallback) self).isEnabled = arg1;
                    oA1 = ((api.androidx.activity.OnBackPressedCallback) self).enabledChangedCallback;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) oA1).invoke();
                case 2:
                    return;
            }
        }
    }

    /** setEnabledChangedCallback$activity_release(Lt7/a;)V */
    public static void setEnabledChangedCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.activity.OnBackPressedCallback) self).enabledChangedCallback = arg1;
        return;
    }
}
