package lowered.androidx.activity;

/** OnBackPressedDispatcher.kt (androidx.activity.OnBackPressedDispatcher) */
public final class OnBackPressedDispatcher {
    public boolean backInvokedCallbackRegistered;
    /** Ljava/lang/Runnable; */
    public Object fallbackOnBackPressed;
    public boolean hasEnabledCallbacks;
    /** Landroidx/activity/OnBackPressedCallback; */
    public Object inProgressCallback;
    /** Landroid/window/OnBackInvokedDispatcher; */
    public Object invokedDispatcher;
    /** Landroid/window/OnBackInvokedCallback; */
    public Object onBackInvokedCallback;
    /** Ln6/h; */
    public Object onBackPressedCallbacks;
    /** Landroidx/core/util/Consumer; */
    public Object onHasEnabledCallbacksChanged;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.activity.OnBackPressedDispatcher) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Ljava/lang/Runnable;)V */
    public static void initialize$2(Object self, Object fallbackOnBackPressed) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.activity.OnBackPressedDispatcher) self).$init(fallbackOnBackPressed, o0);
        return;
    }

    /** <init>(Ljava/lang/Runnable;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    ((api.androidx.activity.OnBackPressedDispatcher) self).$init(arg1);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Runnable;Landroidx/core/util/Consumer;)V */
    public static void initialize$4(Object self, Object fallbackOnBackPressed, Object onHasEnabledCallbacksChanged) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.activity.OnBackPressedDispatcher) self).fallbackOnBackPressed = fallbackOnBackPressed;
                    ((api.androidx.activity.OnBackPressedDispatcher) self).onHasEnabledCallbacksChanged = onHasEnabledCallbacksChanged;
                    fallbackOnBackPressed = api.n6.ArrayDeque.$allocate();
                    ((api.n6.ArrayDeque) fallbackOnBackPressed).$init();
                    ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks = fallbackOnBackPressed;
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    iA2 = 33;
                    if (iA1 < iA2) { block = 5; continue; }
                case 1:
                    iA2 = 34;
                    if (iA1 < iA2) { block = 3; continue; }
                case 2:
                    fallbackOnBackPressed = api.androidx.activity.OnBackPressedDispatcher$Api34Impl.INSTANCE;
                    onHasEnabledCallbacksChanged = api.androidx.activity.OnBackPressedDispatcher$1.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$1) onHasEnabledCallbacksChanged).$init(self);
                    o0 = api.androidx.activity.OnBackPressedDispatcher$2.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$2) o0).$init(self);
                    o1 = api.androidx.activity.OnBackPressedDispatcher$3.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$3) o1).$init(self);
                    o2 = api.androidx.activity.OnBackPressedDispatcher$4.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$4) o2).$init(self);
                    fallbackOnBackPressed = ((api.androidx.activity.OnBackPressedDispatcher$Api34Impl) fallbackOnBackPressed).createOnBackAnimationCallback(onHasEnabledCallbacksChanged, o0, o1, o2);
                    block = 4; continue;
                case 3:
                    fallbackOnBackPressed = api.androidx.activity.OnBackPressedDispatcher$Api33Impl.INSTANCE;
                    onHasEnabledCallbacksChanged = api.androidx.activity.OnBackPressedDispatcher$5.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$5) onHasEnabledCallbacksChanged).$init(self);
                    fallbackOnBackPressed = ((api.androidx.activity.OnBackPressedDispatcher$Api33Impl) fallbackOnBackPressed).createOnBackInvokedCallback(onHasEnabledCallbacksChanged);
                case 4:
                    ((api.androidx.activity.OnBackPressedDispatcher) self).onBackInvokedCallback = fallbackOnBackPressed;
                case 5:
                    return;
            }
        }
    }

    /** access$getInProgressCallback$p(Landroidx/activity/OnBackPressedDispatcher;)Landroidx/activity/OnBackPressedCallback; */
    public static Object access$getInProgressCallback$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.activity.OnBackPressedDispatcher) arg1).inProgressCallback;
        return arg1;
    }

    /** access$getOnBackPressedCallbacks$p(Landroidx/activity/OnBackPressedDispatcher;)Ln6/h; */
    public static Object access$getOnBackPressedCallbacks$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackPressedCallbacks;
        return arg1;
    }

    /** access$onBackCancelled(Landroidx/activity/OnBackPressedDispatcher;)V */
    public static void access$onBackCancelled(Object arg1) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackCancelled();
        return;
    }

    /** access$onBackProgressed(Landroidx/activity/OnBackPressedDispatcher;Landroidx/activity/BackEventCompat;)V */
    public static void access$onBackProgressed(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackProgressed(arg2);
        return;
    }

    /** access$onBackStarted(Landroidx/activity/OnBackPressedDispatcher;Landroidx/activity/BackEventCompat;)V */
    public static void access$onBackStarted(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackStarted(arg2);
        return;
    }

    /** access$setInProgressCallback$p(Landroidx/activity/OnBackPressedDispatcher;Landroidx/activity/OnBackPressedCallback;)V */
    public static void access$setInProgressCallback$p(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcher) arg1).inProgressCallback = arg2;
        return;
    }

    /** access$updateEnabledCallbacks(Landroidx/activity/OnBackPressedDispatcher;)V */
    public static void access$updateEnabledCallbacks(Object arg1) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcher) arg1).updateEnabledCallbacks();
        return;
    }

    /** onBackCancelled()V */
    public static void onBackCancelled(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks;
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.activity.OnBackPressedCallback.class);
                    i3 = ((api.androidx.activity.OnBackPressedCallback) o3).isEnabled();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.activity.OnBackPressedCallback.class);
                    ((api.androidx.activity.OnBackPressedDispatcher) self).inProgressCallback = o2;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.activity.OnBackPressedCallback) o1).handleOnBackCancelled();
                case 7:
                    return;
            }
        }
    }

    /** onBackProgressed(Landroidx/activity/BackEventCompat;)V */
    public static void onBackProgressed(Object self, Object backEvent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks;
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.activity.OnBackPressedCallback.class);
                    i2 = ((api.androidx.activity.OnBackPressedCallback) o2).isEnabled();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.activity.OnBackPressedCallback.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.activity.OnBackPressedCallback) o1).handleOnBackProgressed(backEvent);
                case 7:
                    return;
            }
        }
    }

    /** onBackStarted(Landroidx/activity/BackEventCompat;)V */
    public static void onBackStarted(Object self, Object backEvent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks;
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.activity.OnBackPressedCallback.class);
                    i2 = ((api.androidx.activity.OnBackPressedCallback) o2).isEnabled();
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.activity.OnBackPressedCallback.class);
                    ((api.androidx.activity.OnBackPressedDispatcher) self).inProgressCallback = o1;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.activity.OnBackPressedCallback) o1).handleOnBackStarted(backEvent);
                case 7:
                    return;
            }
        }
    }

    /** updateBackInvokedCallbackState(Z)V */
    public static void updateBackInvokedCallbackState(Object self, int shouldBeRegistered) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).invokedDispatcher;
                    o1 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackInvokedCallback;
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    if (o1 == null) { block = 8; continue; }
                case 2:
                    i2 = 0;
                    o2 = null;
                    if (shouldBeRegistered == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.activity.OnBackPressedDispatcher) self).backInvokedCallbackRegistered;
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    oA1 = api.androidx.activity.OnBackPressedDispatcher$Api33Impl.INSTANCE;
                    ((api.androidx.activity.OnBackPressedDispatcher$Api33Impl) oA1).registerOnBackInvokedCallback(o0, i2, o1);
                    shouldBeRegistered = 1;
                    ((api.androidx.activity.OnBackPressedDispatcher) self).backInvokedCallbackRegistered = shouldBeRegistered;
                    block = 8; continue;
                case 5:
                    if (shouldBeRegistered != 0) { block = 8; continue; }
                case 6:
                    shouldBeRegistered = ((api.androidx.activity.OnBackPressedDispatcher) self).backInvokedCallbackRegistered;
                    if (shouldBeRegistered == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.androidx.activity.OnBackPressedDispatcher$Api33Impl.INSTANCE;
                    ((api.androidx.activity.OnBackPressedDispatcher$Api33Impl) oA1).unregisterOnBackInvokedCallback(o0, o1);
                    ((api.androidx.activity.OnBackPressedDispatcher) self).backInvokedCallbackRegistered = i2;
                case 8:
                    return;
            }
        }
    }

    /** updateEnabledCallbacks()V */
    public static void updateEnabledCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.activity.OnBackPressedDispatcher) self).hasEnabledCallbacks;
                    o1 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks;
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.activity.OnBackPressedCallback.class);
                    i2 = ((api.androidx.activity.OnBackPressedCallback) o2).isEnabled();
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    i3 = 1;
                case 7:
                    ((api.androidx.activity.OnBackPressedDispatcher) self).hasEnabledCallbacks = i3;
                    if (i3 == i0) { block = 12; continue; }
                case 8:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).onHasEnabledCallbacksChanged;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = api.java.lang.Boolean.valueOf(i3);
                    ((api.androidx.core.util.Consumer) o0).accept(o1);
                case 10:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 12; continue; }
                case 11:
                    ((api.androidx.activity.OnBackPressedDispatcher) self).updateBackInvokedCallbackState(i3);
                case 12:
                    return;
            }
        }
    }

    /** addCallback(Landroidx/activity/OnBackPressedCallback;)V */
    public static void addCallback(Object self, Object onBackPressedCallback) throws Throwable {
        Object o0 = null;
        o0 = "onBackPressedCallback";
        api.kotlin.jvm.internal.Intrinsics.f(onBackPressedCallback, o0);
        ((api.androidx.activity.OnBackPressedDispatcher) self).addCancellableCallback(onBackPressedCallback);
        return;
    }

    /** addCallback(Landroidx/lifecycle/LifecycleOwner;Landroidx/activity/OnBackPressedCallback;)V */
    public static void addCallback2(Object self, Object owner, Object onBackPressedCallback) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
                    o0 = "onBackPressedCallback";
                    api.kotlin.jvm.internal.Intrinsics.f(onBackPressedCallback, o0);
                    owner = ((api.androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) owner).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.activity.OnBackPressedDispatcher$LifecycleOnBackPressedCancellable.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$LifecycleOnBackPressedCancellable) o0).$init(self, owner, onBackPressedCallback);
                    ((api.androidx.activity.OnBackPressedCallback) onBackPressedCallback).addCancellable(o0);
                    ((api.androidx.activity.OnBackPressedDispatcher) self).updateEnabledCallbacks();
                    owner = api.androidx.activity.OnBackPressedDispatcher$addCallback$1.$allocate();
                    ((api.androidx.activity.OnBackPressedDispatcher$addCallback$1) owner).$init(self);
                    ((api.androidx.activity.OnBackPressedCallback) onBackPressedCallback).setEnabledChangedCallback(owner);
                    return;
            }
        }
    }

    /** addCancellableCallback$activity_release(Landroidx/activity/OnBackPressedCallback;)Landroidx/activity/Cancellable; */
    public static Object addCancellableCallback(Object self, Object onBackPressedCallback) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "onBackPressedCallback";
        api.kotlin.jvm.internal.Intrinsics.f(onBackPressedCallback, o0);
        o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks;
        ((api.n6.ArrayDeque) o0).add(onBackPressedCallback);
        o0 = api.androidx.activity.OnBackPressedDispatcher$OnBackPressedCancellable.$allocate();
        ((api.androidx.activity.OnBackPressedDispatcher$OnBackPressedCancellable) o0).$init(self, onBackPressedCallback);
        ((api.androidx.activity.OnBackPressedCallback) onBackPressedCallback).addCancellable(o0);
        ((api.androidx.activity.OnBackPressedDispatcher) self).updateEnabledCallbacks();
        o1 = api.androidx.activity.OnBackPressedDispatcher$addCancellableCallback$1.$allocate();
        ((api.androidx.activity.OnBackPressedDispatcher$addCancellableCallback$1) o1).$init(self);
        ((api.androidx.activity.OnBackPressedCallback) onBackPressedCallback).setEnabledChangedCallback(o1);
        return o0;
    }

    /** dispatchOnBackCancelled()V */
    public static void dispatchOnBackCancelled(Object self) throws Throwable {
        ((api.androidx.activity.OnBackPressedDispatcher) self).onBackCancelled();
        return;
    }

    /** dispatchOnBackProgressed(Landroidx/activity/BackEventCompat;)V */
    public static void dispatchOnBackProgressed(Object self, Object backEvent) throws Throwable {
        Object o0 = null;
        o0 = "backEvent";
        api.kotlin.jvm.internal.Intrinsics.f(backEvent, o0);
        ((api.androidx.activity.OnBackPressedDispatcher) self).onBackProgressed(backEvent);
        return;
    }

    /** dispatchOnBackStarted(Landroidx/activity/BackEventCompat;)V */
    public static void dispatchOnBackStarted(Object self, Object backEvent) throws Throwable {
        Object o0 = null;
        o0 = "backEvent";
        api.kotlin.jvm.internal.Intrinsics.f(backEvent, o0);
        ((api.androidx.activity.OnBackPressedDispatcher) self).onBackStarted(backEvent);
        return;
    }

    /** hasEnabledCallbacks()Z */
    public static int hasEnabledCallbacks(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.activity.OnBackPressedDispatcher) self).hasEnabledCallbacks;
        return i0;
    }

    /** onBackPressed()V */
    public static void onBackPressed(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).onBackPressedCallbacks;
                    i1 = ((api.java.util.List) o0).size();
                    o0 = ((api.java.util.List) o0).listIterator(i1);
                case 1:
                    i1 = ((api.java.util.ListIterator) o0).hasPrevious();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.ListIterator) o0).previous();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.activity.OnBackPressedCallback.class);
                    i3 = ((api.androidx.activity.OnBackPressedCallback) o3).isEnabled();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.androidx.activity.OnBackPressedCallback.class);
                    ((api.androidx.activity.OnBackPressedDispatcher) self).inProgressCallback = o2;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.activity.OnBackPressedCallback) o1).handleOnBackPressed();
                    return;
                case 7:
                    o0 = ((api.androidx.activity.OnBackPressedDispatcher) self).fallbackOnBackPressed;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.java.lang.Runnable) o0).run();
                case 9:
                    return;
            }
        }
    }

    /** setOnBackInvokedDispatcher(Landroid/window/OnBackInvokedDispatcher;)V */
    public static void setOnBackInvokedDispatcher(Object self, Object invoker) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "invoker";
        api.kotlin.jvm.internal.Intrinsics.f(invoker, o0);
        ((api.androidx.activity.OnBackPressedDispatcher) self).invokedDispatcher = invoker;
        iA1 = ((api.androidx.activity.OnBackPressedDispatcher) self).hasEnabledCallbacks;
        ((api.androidx.activity.OnBackPressedDispatcher) self).updateBackInvokedCallbackState(iA1);
        return;
    }
}
