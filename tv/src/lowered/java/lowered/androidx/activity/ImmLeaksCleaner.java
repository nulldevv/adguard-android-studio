package lowered.androidx.activity;

/** ImmLeaksCleaner.java (androidx.activity.ImmLeaksCleaner) */
public final class ImmLeaksCleaner {
    public static final int INIT_FAILED = 2;
    public static final int INIT_SUCCESS = 1;
    public static int NOT_INITIALIAZED;
    /** Ljava/lang/reflect/Field; */
    public static Object sHField;
    /** Ljava/lang/reflect/Field; */
    public static Object sNextServedViewField;
    public static int sReflectedFieldsInitialized;
    /** Ljava/lang/reflect/Field; */
    public static Object sServedViewField;
    /** Landroid/app/Activity; */
    public Object mActivity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/app/Activity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.activity.ImmLeaksCleaner) self).mActivity = arg1;
        return;
    }

    /** initializeReflectiveFields()V */
    public static void initializeReflectiveFields() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.view.inputmethod.InputMethodManager.class;
                    i1 = 2;
                case 1:
                    try {
                        api.androidx.activity.ImmLeaksCleaner.sReflectedFieldsInitialized = i1;
                        o1 = "mServedView";
                        o1 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        api.androidx.activity.ImmLeaksCleaner.sServedViewField = o1;
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o1 = "mNextServedView";
                        o1 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        api.androidx.activity.ImmLeaksCleaner.sNextServedViewField = o1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o1 = "mH";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        api.androidx.activity.ImmLeaksCleaner.sHField = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                        api.androidx.activity.ImmLeaksCleaner.sReflectedFieldsInitialized = i2;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** onStateChanged(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void onStateChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
                    if (arg2 == arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = api.androidx.activity.ImmLeaksCleaner.sReflectedFieldsInitialized;
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    api.androidx.activity.ImmLeaksCleaner.initializeReflectiveFields();
                case 4:
                    iA1 = api.androidx.activity.ImmLeaksCleaner.sReflectedFieldsInitialized;
                    iA2 = 1;
                    if (iA1 != iA2) { block = 25; continue; }
                case 5:
                    arg1 = ((api.androidx.activity.ImmLeaksCleaner) self).mActivity;
                    arg2 = "input_method";
                    arg1 = ((api.android.app.Activity) arg1).getSystemService(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.inputmethod.InputMethodManager.class);
                case 6:
                    try {
                        arg2 = api.androidx.activity.ImmLeaksCleaner.sHField;
                        arg2 = ((api.java.lang.reflect.Field) arg2).get(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    bridge.Runtime.lock(arg2);
                case 10:
                    try {
                        o0 = api.androidx.activity.ImmLeaksCleaner.sServedViewField;
                        o0 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 22; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    if (o0 != null) { block = 14; continue; }
                case 12:
                    try {
                        bridge.Runtime.unlock(arg2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 14:
                    try {
                        i0 = ((api.android.view.View) o0).isAttachedToWindow();
                        if (i0 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 16:
                    return;
                case 17:
                    try {
                        o0 = api.androidx.activity.ImmLeaksCleaner.sNextServedViewField;
                        i1 = 0;
                        o1 = null;
                        ((api.java.lang.reflect.Field) o0).set(arg1, o1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 18:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 19:
                    ((api.android.view.inputmethod.InputMethodManager) arg1).isActive();
                    block = 25; continue;
                case 20:
                    try {
                        bridge.Runtime.unlock(arg2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 21:
                    try {
                        bridge.Runtime.unlock(arg2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 22:
                    try {
                        bridge.Runtime.unlock(arg2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 23:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 24:
                    throw (Throwable) arg1;
                case 25:
                    return;
            }
        }
    }
}
