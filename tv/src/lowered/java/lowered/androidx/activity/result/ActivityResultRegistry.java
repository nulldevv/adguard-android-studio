package lowered.androidx.activity.result;

/** ActivityResultRegistry.java (androidx.activity.result.ActivityResultRegistry) */
public abstract class ActivityResultRegistry {
    public static final int INITIAL_REQUEST_CODE_VALUE = 65536;
    public static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    public static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    public static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    public static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    public static final String LOG_TAG = "ActivityResultRegistry";
    /** Ljava/util/Map; */
    public transient Object mKeyToCallback;
    /** Ljava/util/Map; */
    public Object mKeyToLifecycleContainers;
    /** Ljava/util/Map; */
    public Object mKeyToRc;
    /** Ljava/util/ArrayList; */
    public Object mLaunchedKeys;
    /** Ljava/util/Map; */
    public Object mParsedPendingResults;
    /** Landroid/os/Bundle; */
    public Object mPendingResults;
    /** Ljava/util/Map; */
    public Object mRcToKey;

    /** onLaunch(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V */
    public abstract void onLaunch(int arg1, Object arg2, Object arg3, Object arg4);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToLifecycleContainers = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToCallback = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults = o0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults = o0;
        return;
    }

    /** bindRcKey(ILjava/lang/String;)V */
    public static void bindRcKey(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey;
        o1 = api.java.lang.Integer.valueOf(arg1);
        ((api.java.util.Map) o0).put(o1, arg2);
        o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
        oA1 = api.java.lang.Integer.valueOf(arg1);
        ((api.java.util.Map) o0).put(arg2, oA1);
        return;
    }

    /** doDispatch(Ljava/lang/String;ILandroid/content/Intent;Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;)V */
    public static void doDispatch(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract) arg4).mCallback;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract) arg4).mCallback;
                    arg4 = ((api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract) arg4).mContract;
                    oA2 = ((api.androidx.activity.result.contract.ActivityResultContract) arg4).parseResult(arg2, arg3);
                    ((api.androidx.activity.result.ActivityResultCallback) o0).onActivityResult(oA2);
                    oA2 = ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys;
                    ((api.java.util.ArrayList) oA2).remove(arg1);
                    block = 5; continue;
                case 4:
                    arg4 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    ((api.java.util.Map) arg4).remove(arg1);
                    arg4 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    o0 = api.androidx.activity.result.ActivityResult.$allocate();
                    ((api.androidx.activity.result.ActivityResult) o0).$init(arg2, arg3);
                    ((api.android.os.Bundle) arg4).putParcelable(arg1, o0);
                case 5:
                    return;
            }
        }
    }

    /** generateRandomNumber()I */
    public static int generateRandomNumber(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.F6.Random$c.e;
                    i1 = 0x7fff0000;
                    i0 = ((api.F6.Random$a) o0).d(i1);
                    i2 = 0x10000;
                case 1:
                    i0 = i0 + i2;
                    o3 = ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey;
                    o4 = api.java.lang.Integer.valueOf(i0);
                    i3 = ((api.java.util.Map) o3).containsKey(o4);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.F6.Random$c.e;
                    i0 = ((api.F6.Random$a) o0).d(i1);
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** registerKey(Ljava/lang/String;)V */
    public static void registerKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.activity.result.ActivityResultRegistry) self).generateRandomNumber();
                    ((api.androidx.activity.result.ActivityResultRegistry) self).bindRcKey(i0, arg1);
                    return;
            }
        }
    }

    /** dispatchResult(IILandroid/content/Intent;)Z */
    public static int dispatchResult(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToCallback;
                    o0 = ((api.java.util.Map) o0).get(oA1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract.class);
                    ((api.androidx.activity.result.ActivityResultRegistry) self).doDispatch(oA1, arg2, arg3, o0);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** dispatchResult(ILjava/lang/Object;)Z */
    public static int dispatchResult$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey;
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToCallback;
                    o0 = ((api.java.util.Map) o0).get(oA1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract.class);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract) o0).mCallback;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys;
                    arg1 = ((api.java.util.ArrayList) o1).remove(oA1);
                    if (arg1 == 0) { block = 8; continue; }
                case 6:
                    ((api.androidx.activity.result.ActivityResultCallback) o0).onActivityResult(arg2);
                    block = 8; continue;
                case 7:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    ((api.android.os.Bundle) o0).remove(oA1);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    ((api.java.util.Map) o0).put(oA1, arg2);
                case 8:
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Bundle;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
                    o0 = ((api.android.os.Bundle) arg1).getIntegerArrayList(o0);
                    o1 = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
                    o1 = ((api.android.os.Bundle) arg1).getStringArrayList(o1);
                    if (o1 == null) { block = 11; continue; }
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    o2 = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
                    o2 = ((api.android.os.Bundle) arg1).getStringArrayList(o2);
                    ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys = o2;
                    o2 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    o3 = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
                    arg1 = ((api.android.os.Bundle) arg1).getBundle(o3);
                    ((api.android.os.Bundle) o2).putAll(arg1);
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    i2 = ((api.java.util.ArrayList) o1).size();
                    if (iA1 >= i2) { block = 11; continue; }
                case 7:
                    o2 = ((api.java.util.ArrayList) o1).get(iA1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
                    i3 = ((api.java.util.Map) o3).containsKey(o2);
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    o3 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
                    o3 = ((api.java.util.Map) o3).remove(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    o4 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    i2 = ((api.android.os.BaseBundle) o4).containsKey(o2);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey;
                    ((api.java.util.Map) o2).remove(o3);
                case 10:
                    o2 = ((api.java.util.ArrayList) o0).get(iA1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o3 = ((api.java.util.ArrayList) o1).get(iA1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.androidx.activity.result.ActivityResultRegistry) self).bindRcKey(i2, o3);
                    iA1 = iA1 + 1;
                    block = 6; continue;
                case 11:
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
        o1 = ((api.java.util.Map) o1).values();
        ((api.java.util.ArrayList) o0).$init(o1);
        o1 = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
        ((api.android.os.Bundle) arg1).putIntegerArrayList(o1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
        o1 = ((api.java.util.Map) o1).keySet();
        ((api.java.util.ArrayList) o0).$init(o1);
        o1 = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
        ((api.android.os.Bundle) arg1).putStringArrayList(o1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys;
        ((api.java.util.ArrayList) o0).$init(o1);
        o1 = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
        ((api.android.os.Bundle) arg1).putStringArrayList(o1, o0);
        o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
        o0 = ((api.android.os.Bundle) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.android.os.Bundle.class);
        o1 = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
        ((api.android.os.Bundle) arg1).putBundle(o1, o0);
        return;
    }

    /** register(Ljava/lang/String;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object register(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.activity.result.ActivityResultRegistry) self).registerKey(arg1);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToCallback;
                    o1 = api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract.$allocate();
                    ((api.androidx.activity.result.ActivityResultRegistry$CallbackAndContract) o1).$init(arg3, arg2);
                    ((api.java.util.Map) o0).put(arg1, o1);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    ((api.java.util.Map) o1).remove(arg1);
                    ((api.androidx.activity.result.ActivityResultCallback) arg3).onActivityResult(o0);
                case 2:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    o0 = ((api.android.os.Bundle) o0).getParcelable(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.result.ActivityResult.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    ((api.android.os.Bundle) o1).remove(arg1);
                    i1 = ((api.androidx.activity.result.ActivityResult) o0).getResultCode();
                    o0 = ((api.androidx.activity.result.ActivityResult) o0).getData();
                    o0 = ((api.androidx.activity.result.contract.ActivityResultContract) arg2).parseResult(i1, o0);
                    ((api.androidx.activity.result.ActivityResultCallback) arg3).onActivityResult(o0);
                case 4:
                    arg3 = api.androidx.activity.result.ActivityResultRegistry$3.$allocate();
                    ((api.androidx.activity.result.ActivityResultRegistry$3) arg3).$init(self, arg1, arg2);
                    return arg3;
            }
        }
    }

    /** register(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Landroidx/activity/result/contract/ActivityResultContract;Landroidx/activity/result/ActivityResultCallback;)Landroidx/activity/result/ActivityResultLauncher; */
    public static Object register$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg2).getLifecycle();
                    o1 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o2 = api.androidx.lifecycle.Lifecycle$State.STARTED;
                    i1 = ((api.androidx.lifecycle.Lifecycle$State) o1).isAtLeast(o2);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    ((api.androidx.activity.result.ActivityResultRegistry) self).registerKey(arg1);
                    arg2 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToLifecycleContainers;
                    arg2 = ((api.java.util.Map) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer.class);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer.$allocate();
                    ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) arg2).$init(o0);
                case 3:
                    o0 = api.androidx.activity.result.ActivityResultRegistry$1.$allocate();
                    ((api.androidx.activity.result.ActivityResultRegistry$1) o0).$init(self, arg1, arg4, arg3);
                    ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) arg2).addObserver(o0);
                    arg4 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToLifecycleContainers;
                    ((api.java.util.Map) arg4).put(arg1, arg2);
                    arg2 = api.androidx.activity.result.ActivityResultRegistry$2.$allocate();
                    ((api.androidx.activity.result.ActivityResultRegistry$2) arg2).$init(self, arg1, arg3);
                    return arg2;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    arg4 = "LifecycleOwner ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = " is attempting to register while current state is ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ". LifecycleOwners must call register before they are STARTED.";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregister(Ljava/lang/String;)V */
    public static void unregister(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mLaunchedKeys;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToRc;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mRcToKey;
                    ((api.java.util.Map) o1).remove(o0);
                case 3:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToCallback;
                    ((api.java.util.Map) o0).remove(arg1);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    o1 = ": ";
                    o2 = "Dropping pending result for request ";
                    o3 = "ActivityResultRegistry";
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o4 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    o4 = ((api.java.util.Map) o4).get(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(o4);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o3, o0);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mParsedPendingResults;
                    ((api.java.util.Map) o0).remove(arg1);
                case 5:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    i0 = ((api.android.os.BaseBundle) o0).containsKey(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    o1 = ((api.android.os.Bundle) o1).getParcelable(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o3, o0);
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mPendingResults;
                    ((api.android.os.Bundle) o0).remove(arg1);
                case 7:
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToLifecycleContainers;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer.class);
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.activity.result.ActivityResultRegistry$LifecycleContainer) o0).clearObservers();
                    o0 = ((api.androidx.activity.result.ActivityResultRegistry) self).mKeyToLifecycleContainers;
                    ((api.java.util.Map) o0).remove(arg1);
                case 9:
                    return;
            }
        }
    }
}
